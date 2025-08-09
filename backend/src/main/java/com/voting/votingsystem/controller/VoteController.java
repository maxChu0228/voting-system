package com.voting.votingsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voting.votingsystem.model.VoteItem;
import com.voting.votingsystem.model.VoteRequest;
import com.voting.votingsystem.model.VoteRequestBatch;
import com.voting.votingsystem.service.VoteService;

@RestController
@RequestMapping("/api")
public class VoteController {

    @Autowired
    private VoteService voteService;

    //新增投票項目
    @PostMapping("/vote-items")
    public void addVoteItem(@RequestBody VoteItem item) {
        voteService.addVoteItem(item.getItemName());
    }

    //更新投票項目名稱
    @PutMapping("/vote-items/{id}")
    public ResponseEntity<String> updateVoteItem(@PathVariable int id, @RequestBody VoteItem item) {
        voteService.updateVoteItem(id, item.getItemName());
        return ResponseEntity.ok("項目已更新");
    }

    //更新投票項目狀態
    @PutMapping("/vote-items/{id}/status")
    public ResponseEntity<String> updateVoteItemStatus(@PathVariable int id, @RequestBody VoteItem item) {
        voteService.updateVoteItemStatus(id, item.getAvailable());
        return ResponseEntity.ok("狀態已更新");
    }

    //刪除項目
    @DeleteMapping("/vote-items/{id}")
    public ResponseEntity<String> deleteVoteItem(@PathVariable int id) {
        voteService.deleteVoteItem(id);
        return ResponseEntity.ok("項目已刪除");
    }

    //單筆投票
    @PostMapping("/vote-records")
    public void castVote(@RequestBody VoteRequest request) {
        voteService.castVote(request.getVoterName(), request.getItemId());
    }

    //多選投票
    @PostMapping("/vote-records/batch")
    public ResponseEntity<String> castVotes(@RequestBody VoteRequestBatch request) {
        voteService.castVotes(request.getVoterName(), request.getItemIds());
        return ResponseEntity.ok("多項目投票成功");
    }

    //取得所有投票項目
    @GetMapping("/vote-items")
    public List<VoteItem> getAllVoteItems() {
        return voteService.getAllVoteItems();
    }

    //取得所有可用投票項目（含票數）
    @GetMapping("/vote-results")
    public List<VoteItem> getVoteResultsAvailable() {
        return voteService.getVoteResultsAvailable();
    }
}
