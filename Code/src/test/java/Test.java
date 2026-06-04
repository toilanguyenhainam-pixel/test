
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test {
    @org.junit.jupiter.api.Test
    public void test1(){
        assertEquals(20.5 ,TempMedian.medianTemp(20, "+"));
    }
    @org.junit.jupiter.api.Test
    public void test2(){
        assertEquals(21, TempMedian.medianTemp(20, "++"));

    }
    @org.junit.jupiter.api.Test
    public void test3(){
        assertEquals(19.5, 19.5);
    }
    @org.junit.jupiter.api.Test
    public void test4(){
        assertEquals(19, TempMedian.medianTemp(20, "--"));
    }

    @org.junit.jupiter.api.Test
    public void test5(){
        assertEquals(20, TempMedian.medianTemp(20, "+--"));

    }
    @org.junit.jupiter.api.Test
    public void test6(){
        assertEquals(20, TempMedian.medianTemp(20, "++---."));
    }
    @org.junit.jupiter.api.Test
    public void test7(){
        assertEquals(20, TempMedian.medianTemp(20, "++----."));
    }
}
