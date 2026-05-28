import static org.junit.jupiter.api.Assertions.*;
public class MainJUnit {
    public static void main(String[] args){
        int a = 5, b = 5;
        assertTrue(a==b);
        assertFalse(a!=b);

        String s1 = "Hello", s2 = "Hello";
        assertEquals(s2,s1);
        //assertNotEquals(s2,s1);

        String s3 = null;
        assertNull(s3);
        //assertNotEquals(s3);


        fail("failed");// обваливает тест сам

        System.out.println("the end");
    }
}
//assertFalse(a == b);
//assertTrue (a == b);