import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class Test2 {

    @Test
    public void test1(){
        assertTrue(new DNAStrand("ATCG").isValidDNA());

    }
    @Test
    public void test2(){
        assertFalse(new DNAStrand("").isValidDNA());
    }
    @Test
    public void test3(){
        assertFalse(new DNAStrand("ATCGM").isValidDNA());
    }
    @Test
    public void test4(){
        assertFalse(new DNAStrand("atcg").isValidDNA());
    }
    @Test
    public void test5(){
        assertEquals("TAGC", new DNAStrand("ATCG").complementWC());

    }
    @Test
    public void test6(){
        assertEquals("CGAT", new DNAStrand("ATCG").palindromeWC());
    }
    @Test
    public void test7(){
        assertTrue(new DNAStrand("ATCG").containsSequence("AT"));
    }
    @Test
    public void test8(){
        assertFalse(new DNAStrand("ATCG").containsSequence("TG"));
    }
    @Test
    public void test9(){
        assertEquals("ATCG", new DNAStrand("ATCG").toString());
    }
}
