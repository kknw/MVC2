package repository;

import model.User;
import java.util.*;

public class UserRepository {
    private final String path = "data/users.csv";

    private static String clean(String s) {
        if (s == null) return null;
        s = s.trim();
        if (!s.isEmpty() && s.charAt(0) == '\uFEFF') s = s.substring(1); // BOM
        return s;
    }

    public User findByUsername(String username) {
        String want = clean(username);
        if (want != null) want = want.toLowerCase();

        for (String[] r : CsvUtil.readAll(path)) {
            if (r.length < 2) continue;
            String u = clean(r[0]);
            String p = clean(r[1]);
            if (u != null && u.toLowerCase().equals(want)) return new User(u, p);
        }
        return null;
    }

    public int countUsers() {
        int c = 0;
        for (String[] r : CsvUtil.readAll(path)) if (r.length >= 2) c++;
        return c;
    }

    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        for (String[] r : CsvUtil.readAll(path)) {
            if (r.length >= 2) list.add(new User(clean(r[0]), clean(r[1])));
        }
        return list;
    }
}
