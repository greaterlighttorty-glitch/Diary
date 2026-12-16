import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class DiaryTest {

        Diary diary;

        @Test
        public void testThatDiaryHasBeenCreated(){
            Diary diary = new Diary();
            assertNotNull(diary);
        }

        @Test
        public void testThatDiaryHaveUsernameAndPassword(){
            Diary diary = new Diary("Gle", "1234");

            diary.getUserName();
            diary.getPassword();

            assertEquals("Gle", diary.getUserName());
            assertEquals("1234", diary.getPassword());
        }

        @Test
        public void testThatDiaryThrowsExceptionWhenUsernameIsNull(){
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Diary(null, "1234")
            );
        }

        @Test
        public void testThatDiaryThrowsExceptionWhenPasswordIsNull(){
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Diary("Gle", null)
            );
        }

        @Test
        public void testThatDiaryCanBeLocked(){
            Diary diary = new Diary("Gle", "1234");

            diary.lock();
            assertTrue(diary.isLocked());
        }

        @Test
        public void testThatDiaryCanBeUnlocked(){
            Diary diary = new Diary("Gle", "1234");

            diary.lock();
            diary.unlock();
            assertFalse(diary.isLocked());
        }

        @Test
        void createEntryAndReadGetters() {
            Diary diary = new Diary("Gle", "1234");

            diary.createEntry("My name", "Gle");
            assertEquals(1, diary.getEntry());

        }

    }

