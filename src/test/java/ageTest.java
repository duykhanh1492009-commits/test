import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ageTest {
    age tuoi = new age();
    @Test
    public void testtuoicanbientru1(){
        assertFalse(tuoi.tuoi(17));
    }
    @Test
    public void testtuoicanbiencong1(){
        assertFalse(tuoi.tuoi(61));
    }
    @Test
    public void testtuoimin(){
        assertTrue(tuoi.tuoi(18));
    }
    @Test
    public void testtuoimax(){
        assertTrue(tuoi.tuoi(60));
    }
    @Test
    public void testtuoigiu(){
        assertTrue(tuoi.tuoi(36));
    }
}