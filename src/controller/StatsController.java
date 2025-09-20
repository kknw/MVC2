package controller;

import model.PledgeStatus;
import repository.PledgeRepository;

public class StatsController {
    private final PledgeRepository pledgeRepo = new PledgeRepository();

    public long countSuccess() {
        return pledgeRepo.findAll().stream().filter(p -> p.status == PledgeStatus.SUCCESS).count();
    }

    public long countRejected() {
        return pledgeRepo.findAll().stream().filter(p -> p.status == PledgeStatus.REJECTED).count();
    }
}
