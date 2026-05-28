import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class HW9_JUMethods {


    public static int parseAndSum(String s1,String s2){
        s1 = s1.replaceAll("[^0-9,-]", "");
        s2 = s2.replaceAll("[^0-9,-]", "");

        if (s1 == null || s2 == null
                || s1.isEmpty() ||s2.isEmpty()
                || s1.isBlank() || s2.isBlank())
        return 0;


    int num1 = Integer.parseInt(s1);
    int num2 = Integer.parseInt(s2);

            return num1 + num2;

    }
    @Test
    public void parseAndSum (){
        // positive
        int sum = HW9_JUMethods.parseAndSum("5","3");
        assertEquals(8, sum);
        sum = HW9_JUMethods.parseAndSum("-5","0");
        assertEquals(-5, sum);

        // negativ
//        sum = HW9_JUMethods.parseAndSum("","3");
//        assertNull(sum);
//        sum = HW9_JUMethods.parseAndSum("6"," ");
//        assertNull(sum);
//        sum = HW9_JUMethods.parseAndSum("6","a");
//        assertNull(sum);
//        sum = HW9_JUMethods.parseAndSum("#"," ");
//        assertNull(sum);
//        sum = HW9_JUMethods.parseAndSum(null,"a");
//        assertNull(sum);
//        sum = HW9_JUMethods.parseAndSum("0,9","0,1");
//        assertNull(sum);
//        sum = HW9_JUMethods.parseAndSum("6","a7");
//        assertNull(sum);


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
