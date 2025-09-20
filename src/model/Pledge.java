package model;

import java.time.LocalDateTime;

public class Pledge {
    public String username;
    public String projectId;
    public LocalDateTime time;
    public double amount;
    public String rewardTierName; // "" if none
    public PledgeStatus status;

    public Pledge(String username, String projectId, LocalDateTime time,
                  double amount, String rewardTierName, PledgeStatus status) {
        this.username = username;
        this.projectId = projectId;
        this.time = time;
        this.amount = amount;
        this.rewardTierName = rewardTierName;
        this.status = status;
    }
}
