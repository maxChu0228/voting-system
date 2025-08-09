DROP TABLE IF EXISTS vote_record;
DROP TABLE IF EXISTS vote_item;

-- 建立投票項目表
CREATE TABLE vote_item (
    item_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '投票項目編號',
    item_name VARCHAR(100) NOT NULL COMMENT '投票項目名稱',
    available TINYINT(1) NOT NULL DEFAULT 1 COMMENT '是否可用（1=可用, 0=停用）'
);

-- 建立投票紀錄表
CREATE TABLE vote_record (
    id INT PRIMARY KEY AUTO_INCREMENT,
    voter_name VARCHAR(100) NOT NULL COMMENT '投票人',
    item_id INT NOT NULL COMMENT '投票項目編號',
    voted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '投票時間',
    FOREIGN KEY (item_id) REFERENCES vote_item(item_id)
);

-- SP：新增投票項目
DELIMITER $$
CREATE PROCEDURE add_vote_item(IN p_item_name VARCHAR(100))
BEGIN
    INSERT INTO vote_item (item_name) VALUES (p_item_name);
END$$
DELIMITER ;

-- SP：單筆投票（含 Transaction）
DELIMITER $$
CREATE PROCEDURE cast_vote(IN p_voter_name VARCHAR(100), IN p_item_id INT)
BEGIN
    START TRANSACTION;
    INSERT INTO vote_record (voter_name, item_id)
    VALUES (p_voter_name, p_item_id);
    COMMIT;
END$$
DELIMITER ;

-- SP：批次投票（含 Transaction + JSON 陣列）
DELIMITER $$
CREATE PROCEDURE cast_vote_batch(IN p_voter_name VARCHAR(100), IN p_item_ids JSON)
BEGIN
    DECLARE i INT DEFAULT 0;
    DECLARE total INT;
    DECLARE item_id INT;

    START TRANSACTION;
    SET total = JSON_LENGTH(p_item_ids);

    WHILE i < total DO
        SET item_id = JSON_EXTRACT(p_item_ids, CONCAT('$[', i, ']'));
        INSERT INTO vote_record (voter_name, item_id)
        VALUES (p_voter_name, item_id);
        SET i = i + 1;
    END WHILE;

    COMMIT;
END$$
DELIMITER ;

-- SP：刪除投票項目（含關聯紀錄 含 Transaction）
DELIMITER $$
DROP PROCEDURE IF EXISTS delete_vote_item $$
CREATE PROCEDURE delete_vote_item(IN p_item_id INT)
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION 
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    DELETE FROM vote_record WHERE item_id = p_item_id;
    DELETE FROM vote_item  WHERE item_id = p_item_id;

    COMMIT;
END $$
DELIMITER ;

-- SP：更新投票項目名稱
DELIMITER $$
CREATE PROCEDURE update_vote_item(IN p_id INT, IN p_name VARCHAR(100))
BEGIN
    UPDATE vote_item
    SET item_name = p_name
    WHERE item_id = p_id;
END$$
DELIMITER ;

-- SP：更新 available 狀態
DELIMITER $$
CREATE PROCEDURE update_vote_item_status(IN p_id INT, IN p_available TINYINT)
BEGIN
    UPDATE vote_item
    SET available = p_available
    WHERE item_id = p_id;
END$$
DELIMITER ;

-- SP：查詢「available = 1 的項目」及其票數
DELIMITER $$
CREATE PROCEDURE get_vote_results_available()
BEGIN
    SELECT 
        vi.item_id, 
        vi.item_name, 
        vi.available,
        COUNT(vr.id) AS vote_count
    FROM vote_item vi
    LEFT JOIN vote_record vr ON vi.item_id = vr.item_id
    WHERE vi.available = 1
    GROUP BY vi.item_id, vi.item_name, vi.available;
END$$
DELIMITER ;

-- SP：查詢所有投票項目
DELIMITER $$
CREATE PROCEDURE get_all_vote_items()
BEGIN
    SELECT * FROM vote_item;
END$$
DELIMITER ;
