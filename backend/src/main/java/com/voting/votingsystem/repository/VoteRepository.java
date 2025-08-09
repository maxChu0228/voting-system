package com.voting.votingsystem.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.voting.votingsystem.model.VoteItem;

@Repository
public class VoteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //新增投票項目
    public void addVoteItem(String itemName) {
        jdbcTemplate.update("CALL add_vote_item(?)", itemName);
    }

    //單一項目投票
    public void castVote(String voterName, int itemId) {
        jdbcTemplate.update("CALL cast_vote(?, ?)", voterName, itemId);
    }

    //取得所有投票項目
    public List<VoteItem> getAllVoteItems() {
        return jdbcTemplate.query("CALL get_all_vote_items()", this::mapRowToItem);
    }

    //取得所有可用投票項目（available = 1）與其票數
    public List<VoteItem> getVoteResultsAvailable() {
        return jdbcTemplate.query("CALL get_vote_results_available()", (rs, rowNum) -> {
            VoteItem item = new VoteItem();
            item.setItemId(rs.getInt("item_id"));
            item.setItemName(rs.getString("item_name"));
            item.setVoteCount(rs.getInt("vote_count"));
            return item;
        });
    }

    //更新指定投票項目的名稱
    public void updateVoteItem(int itemId, String itemName) {
        jdbcTemplate.update("CALL update_vote_item(? , ?)", itemId, itemName);
    }

    //更新投票項目的狀態（啟用 / 停用）
    public void updateVoteItemStatus(int itemId, int available) {
        jdbcTemplate.update("CALL update_vote_item_status(?, ?)", itemId, available);
    }

    //刪除指定投票項目（包含對應投票紀錄）
    public void deleteVoteItem(int itemId) {
        jdbcTemplate.update("CALL delete_vote_item(?)", itemId);
    }

    //多選投票
    public void castVotesBatch(String voterName, List<Integer> itemIds) {
        try {
            String jsonArray = new ObjectMapper().writeValueAsString(itemIds); // 例如 [1,2,3]
            jdbcTemplate.update("CALL cast_vote_batch(?, ?)", voterName, jsonArray);
        } catch (Exception e) {
            throw new RuntimeException("JSON 轉換失敗", e);
        }
    }

    //將查詢結果映射為 VoteItem 物件（給 getAllVoteItems 使用）
    private VoteItem mapRowToItem(ResultSet rs, int rowNum) throws SQLException {
        VoteItem item = new VoteItem();
        item.setItemId(rs.getInt("item_id"));
        item.setItemName(rs.getString("item_name"));
        item.setAvailable(rs.getInt("available"));
        return item;
    }
}
