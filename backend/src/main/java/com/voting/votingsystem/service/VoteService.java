package com.voting.votingsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;

import com.voting.votingsystem.model.VoteItem;
import com.voting.votingsystem.repository.VoteRepository;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    private void validateItemName(String itemName) {
        if (!itemName.matches("^[\\p{L}\\p{N}\\s\\-]{1,50}$")) {
            throw new IllegalArgumentException("項目名稱不合法");
        }
    }

    private void validateVoterName(String voterName) {
        if (!voterName.matches("^[\\p{L}\\p{N}\\s\\-]{1,50}$")) {
            throw new IllegalArgumentException("投票人名稱不合法");
        }
    }

    private String sanitize(String s) {
        return HtmlUtils.htmlEscape(s, "UTF-8");
    }

    // 新增投票項目，並驗證名稱格式是否合法
    public void addVoteItem(String itemName) {
        validateItemName(itemName);
        String safe = sanitize(itemName);
        voteRepository.addVoteItem(safe);
    }

    // 單筆投票
    public void castVote(String voterName, int itemId) {
        validateVoterName(voterName);
        String safeVoter = sanitize(voterName);
        voteRepository.castVote(safeVoter, itemId);
    }

    // 多選投票
    public void castVotes(String voterName, List<Integer> itemIds) {
        validateVoterName(voterName);
        String safeVoter = sanitize(voterName);
        voteRepository.castVotesBatch(safeVoter, itemIds);
    }

    // 取得所有投票項目
    public List<VoteItem> getAllVoteItems() {
        return voteRepository.getAllVoteItems();
    }

    // 取得目前可投票項目（available = 1）與票數
    public List<VoteItem> getVoteResultsAvailable() {
        return voteRepository.getVoteResultsAvailable();
    }

    
    // 更新指定項目的名稱，並驗證格式是否合法
    public void updateVoteItem(int itemId, String itemName) {
        validateItemName(itemName);
        String safe = sanitize(itemName);
        voteRepository.updateVoteItem(itemId, safe);
    }

    // 更新項目的可用狀態（0 = 停用，1 = 啟用）
    public void updateVoteItemStatus(int itemId, int available) {
        if (available != 0 && available != 1) {
            throw new IllegalArgumentException("available 必須是 0 或 1");
        }
        voteRepository.updateVoteItemStatus(itemId, available);
    }

    // 刪除指定項目（會一併刪除該項目的所有投票紀錄）
    public void deleteVoteItem(int itemId) {
        voteRepository.deleteVoteItem(itemId);
    }
}
