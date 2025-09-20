package repository;

import model.RewardTier;
import java.util.*;

public class RewardTierRepository {
    private final String path = "data/reward_tiers.csv";

    public List<RewardTier> findByProject(String projectId) {
        List<RewardTier> list = new ArrayList<>();
        for (String[] r : CsvUtil.readAll(path)) {
            if (r[0].equals(projectId)) {
                list.add(new RewardTier(r[0], r[1],
                        Double.parseDouble(r[2]),
                        Integer.parseInt(r[3])));
            }
        }
        return list;
    }

    public List<RewardTier> findAll() {
        List<RewardTier> list = new ArrayList<>();
        for (String[] r : CsvUtil.readAll(path)) {
            list.add(new RewardTier(r[0], r[1],
                    Double.parseDouble(r[2]),
                    Integer.parseInt(r[3])));
        }
        return list;
    }

    public void saveAll(List<RewardTier> tiers) {
        List<String[]> rows = new ArrayList<>();
        for (RewardTier t : tiers) {
            rows.add(new String[]{ t.projectId, t.tierName,
                    Double.toString(t.minAmount), Integer.toString(t.quota) });
        }
        CsvUtil.writeAll(path, rows);
    }
}
