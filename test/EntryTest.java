import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EntryTest {


    @Test

    public void testThatEntryCanBeCreated(){
        Entry entry = new Entry(1, "its my first day", "today was awesome");

        assertEquals(1, entry.getId());
    }

    @Test
    public void testThatEntryCanReturnItsTitle() {
        Entry entry = new Entry(1, "its my first day", "today was awesome");

        assertEquals("its my first day", entry.getTitle());
    }

    @Test
    public void testThatEntryCanReturnItsBody() {
        Entry entry = new Entry(1, "its my first day", "today was awesome");

        assertEquals("today was awesome", entry.getBody());
    }

    @Test
    public void testThatEntryTitleCanBeUpdated() {
        Entry entry = new Entry(1, "My First Day", "Today was awesome");

        entry.setTitle("My Second Day");

        assertEquals("My Second Day", entry.getTitle());
    }

    @Test
    public void testThatEntryBodyCanBeUpdated() {
        Entry entry = new Entry(1, "My First Day", "Today was awesome");

        entry.setBody("Today was challenging");

        assertEquals("Today was challenging", entry.getBody());
    }

    @Test
    public void testThatUpdatingEntryDoesNotChangeItsId() {
        Entry entry = new Entry(1, "My First Day", "Today was awesome");

        entry.setTitle("My Second Day");
        entry.setBody("Today was challenging");

        assertEquals(1, entry.getId());
    }


    @Test
    public void testThatEntryRecordsDateCreated() {
        Entry entry = new Entry(1, "My First Day", "Today was awesome");

        assertEquals(true, entry.getDateCreated() != null);
    }





}