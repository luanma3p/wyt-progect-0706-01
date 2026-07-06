/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:47:08
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:47:10
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\vo\DashboardVO.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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