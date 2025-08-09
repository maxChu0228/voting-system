-- 插入初始投票項目
INSERT INTO vote_item (item_name) VALUES
('電腦'),
('滑鼠');

-- 插入初始投票紀錄
INSERT INTO vote_record (voter_name, item_id) VALUES
('Leo', 1),
('Sandy', 1),
('Sandy', 2),
('Randy', 2),
('RSY', 2);
