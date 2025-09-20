package repository;

import model.*;
import java.time.LocalDate;
import java.util.*;

public class ProjectRepository {
    private final String path = "data/projects.csv";

    public List<Project> findAll() {
        List<Project> list = new ArrayList<>();
        for (String[] r : CsvUtil.readAll(path)) {
            String id = r[0];
            String name = r[1];
            Category cat = Category.valueOf(r[2]);
            double target = Double.parseDouble(r[3]);
            LocalDate deadline = LocalDate.parse(r[4]);
            double current = Double.parseDouble(r[5]);
            list.add(new Project(id, name, cat, target, deadline, current));
        }
        return list;
    }

    public void saveAll(List<Project> projects) {
        List<String[]> rows = new ArrayList<>();
        for (Project p : projects) {
            rows.add(new String[]{
                    p.id, p.name, p.category.name(),
                    Double.toString(p.targetAmount),
                    p.deadline.toString(),
                    Double.toString(p.currentRaised)
            });
        }
        CsvUtil.writeAll(path, rows);
    }
}
