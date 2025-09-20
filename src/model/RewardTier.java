package model;

public class RewardTier {
    public String projectId;
    public String tierName;
    public double minAmount;
    public int quota;

    public RewardTier(String projectId, String tierName, double minAmount, int quota) {
        this.projectId = projectId;
        this.tierName = tierName;
        this.minAmount = minAmount;
        this.quota = quota;
    }
}
