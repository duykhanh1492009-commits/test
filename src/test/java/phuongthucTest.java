import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class phuongthucTest {
    phuongthuc pt = new phuongthuc();

    @BeforeEach
    void setup() {
        pt.them(new sinhvien("th08636", "khánh", 7, 7, 2, "công nghệ thông tin"));
    }

    @Test
    public void hople() {
        assertEquals(1, pt.getSv().size());
    }

    @Test
    public void diembehon0() {
        sinhvien sualoi = new sinhvien("th08636", "khánh", 7, -1, 2, "công nghệ thông tin");
        assertFalse(pt.sua(sualoi, "th08636"));

    }
    @Test
    public void diemlonhon10() {
        sinhvien sualoi2 = new sinhvien("th08636", "khánh", 7, 11, 2, "công nghệ thông tin");
        assertFalse(pt.sua(sualoi2,"th08636"));
    }
    @Test
    public void suathanhcong(){
        sinhvien suathanhcong = new sinhvien("th08636", "khánh", 7, 8, 2, "công nghệ thông tin");
        assertTrue(pt.sua(suathanhcong,"th08636"));
    }
}
