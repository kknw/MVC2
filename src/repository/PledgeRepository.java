package repository;

import model.Pledge;
import model.PledgeStatus;

import java.time.LocalDateTime;
import java.util.*;

public class PledgeRepository {
    private final String path = "data/pledges.csv";

    public void append(Pledge p) {
        CsvUtil.append(path, new String[]{
                p.username, p.projectId, p.time.toString(),
                Double.toString(p.amount),
                p.rewardTierName == null ? "" : p.rewardTierName,
                p.status.name()
        });
    }

    public List<Pledge> findAll() {
        List<Pledge> list = new ArrayList<>();
        for (String[] r : CsvUtil.readAll(path)) {
            list.add(new Pledge(
                    r[0], r[1], LocalDateTime.parse(r[2]),
                    Double.parseDouble(r[3]), r[4],
                    PledgeStatus.valueOf(r[5])
            ));
        }
        return list;
    }
}
