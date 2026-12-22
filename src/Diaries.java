import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private final List<Diary> diaries = new ArrayList<>();

    public void add(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or blank");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be null or blank");
        }
        if (findByUsername(username) != null) {
            throw new IllegalArgumentException("Diary with username already exists: " + username);
        }

        diaries.add(new Diary(username, password));
    }

    public Diary findByUsername(String username) {
        if (username == null) {
            return null;
        }
        for (Diary diary : diaries) {
            if (username.equals(diary.getUserName())) {
                return diary;
            }
        }
        return null;
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);
        if (diary == null) {
            throw new IllegalArgumentException("Diary not found");
        }
        if (!diary.matchesPassword(password)) {
            throw new IllegalArgumentException("Invalid password");
        }

        diaries.remove(diary);
    }
}
