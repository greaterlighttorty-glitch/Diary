import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Diary {
    private String userName;
    private String password;
    private boolean isLocked = false;
    private int nextId = 1;
    private List<Entry> list = new ArrayList<>();

    public Diary(String userName, String password) {
        if (userName == null) {
            throw new IllegalArgumentException("invalid username");
        }
        if (password == null) {
            throw new IllegalArgumentException("invalid password");
        }
        this.userName = userName;
        this.password = password;
    }

    public Diary() {
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public boolean lock() {
        isLocked = true;
        return isLocked;
    }

    public boolean unlock() {
        isLocked = false;
        return isLocked;
    }

    private void ensureUnlocked() {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }
    }


    public void createEntry(String tittle, String body) {
        int id = list.size() + 1;
        Entry entry = new Entry(id, tittle, body );
        list.add(entry);
    }

    public int getEntry() {
        return list.size();
    }

    public boolean matchesPassword(String password) {
        return this.password != null && this.password.equals(password);
    }
}