package com.campus.lostfound.util;

import com.campus.lostfound.entity.FoundItem;
import com.campus.lostfound.entity.LostItem;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MatchUtil {

    /**
     * 计算失物与招领的匹配分数
     * 分类匹配(30%) + 名称匹配(25%) + 关键词匹配(25%) + 时间匹配(10%) + 地点匹配(10%)
     */
    public static double calculateMatchScore(LostItem lostItem, FoundItem foundItem) {
        double score = 0.0;

        // 1. 分类匹配（权重 30%）
        if (lostItem.getCategoryId().equals(foundItem.getCategoryId())) {
            score += 30;
        }

        // 2. 名称匹配（权重 25%）
        String lostName = lostItem.getItemName() != null ? lostItem.getItemName().toLowerCase() : "";
        String foundName = foundItem.getItemName() != null ? foundItem.getItemName().toLowerCase() : "";
        double nameSimilarity = calculateStringSimilarity(lostName, foundName);
        if (nameSimilarity > 0.8) {
            score += 25;
        } else if (nameSimilarity > 0.5) {
            score += 15;
        } else if (nameSimilarity > 0.3) {
            score += 8;
        }

        // 3. 关键词匹配（权重 25%）
        String lostDesc = lostItem.getDescription() != null ? lostItem.getDescription().toLowerCase() : "";
        String foundDesc = foundItem.getDescription() != null ? foundItem.getDescription().toLowerCase() : "";
        double keywordScore = calculateKeywordMatch(lostName + " " + lostDesc, foundName + " " + foundDesc);
        score += keywordScore * 25;

        // 4. 时间匹配（权重 10%）
        if (lostItem.getLostDate() != null && foundItem.getFoundDate() != null) {
            long diffDays = Math.abs(lostItem.getLostDate().getTime() - foundItem.getFoundDate().getTime())
                    / (1000 * 60 * 60 * 24);
            if (diffDays <= 3) {
                score += 10;
            } else if (diffDays <= 7) {
                score += 5;
            } else if (diffDays <= 14) {
                score += 2;
            }
        }

        // 5. 地点匹配（权重 10%）
        String lostLoc = lostItem.getLostLocation() != null ? lostItem.getLostLocation().toLowerCase() : "";
        String foundLoc = foundItem.getFoundLocation() != null ? foundItem.getFoundLocation().toLowerCase() : "";
        if (!lostLoc.isEmpty() && lostLoc.equals(foundLoc)) {
            score += 10;
        } else if (!lostLoc.isEmpty() && (lostLoc.contains(foundLoc) || foundLoc.contains(lostLoc))) {
            score += 5;
        }

        return Math.min(score, 100.0);
    }

    /**
     * 计算两个字符串的相似度（基于 Levenshtein 编辑距离）
     */
    private static double calculateStringSimilarity(String s1, String s2) {
        if (s1.isEmpty() || s2.isEmpty()) return 0;
        int distance = levenshteinDistance(s1, s2);
        int maxLen = Math.max(s1.length(), s2.length());
        return 1.0 - (double) distance / maxLen;
    }

    private static int levenshteinDistance(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];
        for (int i = 0; i <= s1.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= s2.length(); j++) dp[0][j] = j;

        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                int cost = s1.charAt(i - 1) == s2.charAt(j - 1) ? 0 : 1;
                dp[i][j] = Math.min(Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + cost);
            }
        }
        return dp[s1.length()][s2.length()];
    }

    /**
     * 计算关键词匹配度
     */
    private static double calculateKeywordMatch(String text1, String text2) {
        if (text1.isEmpty() || text2.isEmpty()) return 0;

        Set<String> words1 = tokenize(text1);
        Set<String> words2 = tokenize(text2);

        if (words1.isEmpty() || words2.isEmpty()) return 0;

        Set<String> intersection = new HashSet<>(words1);
        intersection.retainAll(words2);

        Set<String> union = new HashSet<>(words1);
        union.addAll(words2);

        return (double) intersection.size() / union.size();
    }

    /**
     * 简单分词
     */
    private static Set<String> tokenize(String text) {
        Set<String> tokens = new HashSet<>();
        String[] words = text.split("[\\s,，。.、；;：:！!？?()（）\\[\\]【】]+");
        for (String word : words) {
            if (word.length() >= 2) {
                tokens.add(word);
            }
        }
        return tokens;
    }

    /**
     * 生成匹配原因描述
     */
    public static String generateMatchReason(LostItem lostItem, FoundItem foundItem) {
        StringBuilder reason = new StringBuilder();
        if (lostItem.getCategoryId().equals(foundItem.getCategoryId())) {
            reason.append("分类相同；");
        }
        String lostName = lostItem.getItemName() != null ? lostItem.getItemName() : "";
        String foundName = foundItem.getItemName() != null ? foundItem.getItemName() : "";
        if (lostName.equals(foundName)) {
            reason.append("物品名称完全匹配；");
        } else if (calculateStringSimilarity(lostName.toLowerCase(), foundName.toLowerCase()) > 0.5) {
            reason.append("物品名称相似；");
        }
        if (lostItem.getLostDate() != null && foundItem.getFoundDate() != null) {
            long diffDays = Math.abs(lostItem.getLostDate().getTime() - foundItem.getFoundDate().getTime())
                    / (1000 * 60 * 60 * 24);
            if (diffDays <= 7) {
                reason.append("时间相近（相差").append(diffDays).append("天）；");
            }
        }
        if (reason.length() == 0) {
            reason.append("综合特征匹配");
        }
        return reason.toString();
    }
}