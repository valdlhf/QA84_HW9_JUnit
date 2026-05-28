import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MethodsJunitTest {

    public static String insertFrom(String s, int index, String ins){
        StringBuilder sb = new StringBuilder(s);
        sb.insert(index,ins);
        return sb.toString();

    }

   public static boolean isPalindrome(String s){
        if (s == null || s.isBlank() || s.isEmpty()){
            return false;
        }
        s = s.replace(" ","");
        s = s.replace("!","");
        s = s.replace("?","");
        if (s.length() == 1)
       return false;
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        String rev = sb.toString();
        return s.equalsIgnoreCase(rev);
    }
    @Test
    public void testIsPalindrom(){
        // positive tests -> true
        boolean res = MethodsJunitTest.isPalindrome("level");
        assertTrue(res);
        res = MethodsJunitTest.isPalindrome(" level  ");
        assertTrue(res);
        res = MethodsJunitTest.isPalindrome(" leVeL  ");
        assertTrue(res);
        res = MethodsJunitTest.isPalindrome(" 5leVeL5  ");
        assertTrue(res);
        res = MethodsJunitTest.isPalindrome(" #7kk7#  ");
        assertTrue(res);
        res = MethodsJunitTest.isPalindrome("242");
        assertTrue(res);
        res = MethodsJunitTest.isPalindrome("\"Name now one man!?\""); // обратные слеши похволяют выводить кавычки
        assertTrue(res);
        // negative teste -> false
        res = MethodsJunitTest.isPalindrome(null);
        assertFalse(res);
        res = MethodsJunitTest.isPalindrome("");
        assertFalse(res);
        res = MethodsJunitTest.isPalindrome("    ");
        assertFalse(res);
        res = MethodsJunitTest.isPalindrome("HellO");
        assertFalse(res);
        res = MethodsJunitTest.isPalindrome("123421");
        assertFalse(res);



    }
    @Test
   public void testInserForm(){
        String res = MethodsJunitTest.insertFrom("Hello", 5, " world");
        assertEquals("Hello world",res);

        res = MethodsJunitTest.insertFrom("world", 0, "Hello ");
        assertEquals("Hello world",res);
    }

}

/*
tdd test driven deelopment то есть сначала пишем тесты и потом метод
HOME WORK 9

1. class MethodsForTest
      public static int parseAndSum(String s1,String s2){
      return 0;
}

s1->   "12"                s2->"3"
Integer.parseInt(s1);
Integer.parseInt(s2);
12+3 = 15
return 15

in case any error if s1 or s2 null or "" or " " or "abc" -> return 0

Create tests!

 */
