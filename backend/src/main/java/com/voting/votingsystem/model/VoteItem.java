package com.voting.votingsystem.model;

public class VoteItem {
    private int itemId;
    private String itemName;
    private int voteCount;
    private int available;


    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getVoteCount() {
    return voteCount;
    }

    public void setVoteCount(int voteCount) {
    this.voteCount = voteCount;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getAvailable() {
    return available;
}

    public void setAvailable(int available) {
    this.available = available;
    }
}