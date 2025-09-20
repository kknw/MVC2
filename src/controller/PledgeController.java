package controller;

import model.*;
import repository.PledgeRepository;

import java.time.LocalDateTime;
import java.util.List;

public class PledgeController {
    private final ProjectController projectCtrl = new ProjectController();
    private final PledgeRepository pledgeRepo = new PledgeRepository();

    public PledgeStatus createPledge(User user, String projectId, double amount, String rewardTierName) {
        Project p = projectCtrl.findById(projectId);
        if (p == null) return PledgeStatus.REJECTED;

        if (amount <= 0) {
            pledgeRepo.append(new Pledge(user.username, projectId, LocalDateTime.now(), amount, rewardTierName, PledgeStatus.REJECTED));
            return PledgeStatus.REJECTED;
        }

        if (!projectCtrl.isDeadlineInFuture(p)) {
            pledgeRepo.append(new Pledge(user.username, projectId, LocalDateTime.now(), amount, rewardTierName, PledgeStatus.REJECTED));
            return PledgeStatus.REJECTED;
        }

        if (rewardTierName != null && !rewardTierName.isEmpty()) {
            List<RewardTier> tiers = projectCtrl.tiersOf(projectId);
            RewardTier chosen = tiers.stream().filter(t -> t.tierName.equals(rewardTierName)).findFirst().orElse(null);
            if (chosen == null || amount < chosen.minAmount || chosen.quota <= 0) {
                pledgeRepo.append(new Pledge(user.username, projectId, LocalDateTime.now(), amount, rewardTierName, PledgeStatus.REJECTED));
                return PledgeStatus.REJECTED;
            }
            chosen.quota -= 1;
            projectCtrl.updateTier(chosen);
        }

        p.currentRaised += amount;
        projectCtrl.updateProject(p);

        pledgeRepo.append(new Pledge(user.username, projectId, LocalDateTime.now(), amount, rewardTierName, PledgeStatus.SUCCESS));
        return PledgeStatus.SUCCESS;
    }
}
