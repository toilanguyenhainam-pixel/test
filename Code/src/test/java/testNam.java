import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class testNam {
    @Test
    public void test1(){
        Nguoi nam = new Nguoi(20,5);
        assertEquals(25, nam.tinhNamLamViec());

    }
    @Test
    public void test2(){
        Nguoi nam = new Nguoi(22, 0);
        assertFalse(nam.daDiLamChua());
    }

}
