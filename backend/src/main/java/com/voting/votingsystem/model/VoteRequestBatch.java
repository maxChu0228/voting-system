package com.voting.votingsystem.model;

import java.util.List;

public class VoteRequestBatch {
    private String voterName;
    private List<Integer> itemIds;

    public String getVoterName() {
        return voterName;
    }

    public void setVoterName(String voterName) {
        this.voterName = voterName;
    }

    public List<Integer> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<Integer> itemIds) {
        this.itemIds = itemIds;
    }
}
