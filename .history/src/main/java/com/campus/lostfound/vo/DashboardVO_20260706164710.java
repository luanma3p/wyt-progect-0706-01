package com.campus.lostfound.vo;

public class DashboardVO {
    private long userCount;
    private long lostCount;
    private long foundCount;
    private long matchedCount;
    private long pendingLost;
    private long pendingFound;

    public long getUserCount() { return userCount; }
    public void setUserCount(long userCount) { this.userCount = userCount; }
    public long getLostCount() { return lostCount; }
    public void setLostCount(long lostCount) { this.lostCount = lostCount; }
    public long getFoundCount() { return foundCount; }
    public void setFoundCount(long foundCount) { this.foundCount = foundCount; }
    public long getMatchedCount() { return matchedCount; }
    public void setMatchedCount(long matchedCount) { this.matchedCount = matchedCount; }
    public long getPendingLost() { return pendingLost; }
    public void setPendingLost(long pendingLost) { this.pendingLost = pendingLost; }
    public long getPendingFound() { return pendingFound; }
    public void setPendingFound(long pendingFound) { this.pendingFound = pendingFound; }
}