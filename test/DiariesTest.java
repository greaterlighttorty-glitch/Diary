import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {

    @Test
    public void testThatDiaryCanBeAdded() {
        Diaries diaries = new Diaries();

        diaries.add("Gle", "1234");

        assertNotNull(diaries.findByUsername("Gle"));
    }

    @Test
    public void testThatDuplicateUsernameThrowsException() {
        Diaries diaries = new Diaries();
        diaries.add("Gle", "1234");

        assertThrows(IllegalArgumentException.class, () -> diaries.add("Gle", "9999"));
    }

    @Test
    public void testThatBlankCredentialsThrowException() {
        Diaries diaries = new Diaries();

        assertThrows(IllegalArgumentException.class, () -> diaries.add(" ", "1234"));
        assertThrows(IllegalArgumentException.class, () -> diaries.add("Gle", ""));
        assertThrows(IllegalArgumentException.class, () -> diaries.add(null, "1234"));
        assertThrows(IllegalArgumentException.class, () -> diaries.add("Gle", null));
    }

    @Test
    public void testThatDiaryCanBeFoundUsingUsername() {
        Diaries diaries = new Diaries();
        diaries.add("Gle", "1234");
        diaries.add("Deo", "1556");

        Diary diary = diaries.findByUsername("Deo");

        assertNotNull(diary);
        assertEquals("Deo", diary.getUserName());
    }

    @Test
    public void testThatDiaryCannotFindANonExistingDiary() {
        Diaries diaries = new Diaries();

        assertNull(diaries.findByUsername("ghost"));
    }

    @Test
    public void testThatDiaryCanBeDeletedWithCorrectUsernameAndPassword() {
        Diaries diaries = new Diaries();
        diaries.add("Gle", "1234");

        diaries.delete("Gle", "1234");

        assertNull(diaries.findByUsername("Gle"));
    }

    @Test
    public void testThatDiaryCannotBeDeletedWhenPasswordIsWrong() {
        Diaries diaries = new Diaries();
        diaries.add("Gle", "1234");

        assertThrows(IllegalArgumentException.class, () -> diaries.delete("Gle", "1246"));
        assertNotNull(diaries.findByUsername("Gle"));
    }

    @Test
    public void testThatDeletingNonExistingDiaryThrowsException() {
        Diaries diaries = new Diaries();

        assertThrows(IllegalArgumentException.class, () -> diaries.delete("ghost", "1234"));
    }
}
