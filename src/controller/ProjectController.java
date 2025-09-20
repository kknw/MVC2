package controller;

import model.*;
import repository.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ProjectController {
    private final ProjectRepository projectRepo = new ProjectRepository();
    private final RewardTierRepository tierRepo = new RewardTierRepository();

    public List<Project> listAll() { return projectRepo.findAll(); }

    public List<Project> searchFilterSort(String keyword, Category filter, String sortKey) {
        List<Project> base = listAll();

        if (keyword != null && !keyword.isEmpty()) {
            String kw = keyword.toLowerCase();
            base = base.stream().filter(p -> p.name.toLowerCase().contains(kw)).collect(Collectors.toList());
        }
        if (filter != null) base = base.stream().filter(p -> p.category == filter).collect(Collectors.toList());

        if ("NEWEST".equalsIgnoreCase(sortKey)) {
            base.sort((a,b) -> b.id.compareTo(a.id));
        } else if ("ENDING_SOON".equalsIgnoreCase(sortKey)) {
            base.sort(Comparator.comparing(p -> p.deadline));
        } else if ("TOP_FUNDED".equalsIgnoreCase(sortKey)) {
            base.sort((a,b) -> Double.compare(b.currentRaised, a.currentRaised));
        }
        return base;
    }

    public Project findById(String id) {
        return listAll().stream().filter(p -> p.id.equals(id)).findFirst().orElse(null);
    }

    public List<RewardTier> tiersOf(String projectId) { return tierRepo.findByProject(projectId); }

    public boolean isDeadlineInFuture(Project p) { return p.deadline.isAfter(LocalDate.now()); }

    public void updateProject(Project updated) {
        List<Project> all = listAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).id.equals(updated.id)) { all.set(i, updated); break; }
        }
        projectRepo.saveAll(all);
    }

    public void updateTier(RewardTier t) {
        List<RewardTier> all = tierRepo.findAll();
        for (int i = 0; i < all.size(); i++) {
            RewardTier x = all.get(i);
            if (x.projectId.equals(t.projectId) && x.tierName.equals(t.tierName)) { all.set(i, t); break; }
        }
        tierRepo.saveAll(all);
    }
}
