import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JUnitMethods {

    @Test
    public void concatStringArray(){
        // positive
        String[] ar = {"hello", "", "money","happy"," ", null};
        String res = MethodsForTest.concatStringArray(ar,0,2);
        assertEquals("hellomoney",res);
        res = MethodsForTest.concatStringArray(ar,0,0);
        assertEquals("hellohello",res);
        res = MethodsForTest.concatStringArray(ar,1,2);
        assertEquals("money",res);
        res = MethodsForTest.concatStringArray(ar,3,4);
        assertEquals("happy ",res);

        String[]ar3 = {"hi", "hello","life","\n"};
        res = MethodsForTest.concatStringArray(ar3,1,2); //вместо массива дали null
        assertEquals("hellolife",res);

        String[]ar2 = {"hi", "hello","life"};
        res = MethodsForTest.concatStringArray(ar2,1,2); //вместо массива дали null
        assertEquals("hellolife", res);

        //negative
        res = MethodsForTest.concatStringArray(null,1,4); //вместо массива дали null
        assertNull(res);
        res = MethodsForTest.concatStringArray(ar,0,6); //вместо массива дали null
        assertNull(res);

        String[]ar1 = {};// {} это значит пустой массив мы создали
        res = MethodsForTest.concatStringArray(ar1,1,4); //вместо массива дали null
        assertNull(res);

        res = MethodsForTest.concatStringArray(ar,-1,2); //вместо массива дали null
        assertNull(res);
        res = MethodsForTest.concatStringArray(ar,1,5); //вместо массива дали null
        assertNull(res);
        res = MethodsForTest.concatStringArray(ar,2,-2); //вместо массива дали null
        assertNull(res);

    }

    @Test
    public void sumElementsArray(){
        int[] ar = {-1, 9, 0, 24, -56, 0, Integer.MAX_VALUE};
        //positive
        Integer res = MethodsForTest.sumElementsArray(ar, 0, 4);
        assertTrue(-57 == res);
        res = MethodsForTest.sumElementsArray(ar, 0, 3);
        assertTrue(23 == res);
        res = MethodsForTest.sumElementsArray(ar, 1, 3);
        assertTrue(33 == res);
        res = MethodsForTest.sumElementsArray(ar, 5, 2);
        assertTrue(0 == res);
        res = MethodsForTest.sumElementsArray(ar, 3, 1);
        assertTrue(33 == res);
        res = MethodsForTest.sumElementsArray(ar, 1, 1);
        assertTrue(18 == res);
        res = MethodsForTest.sumElementsArray(ar, 4, 4);
        assertTrue(-112 == res);
        res = MethodsForTest.sumElementsArray(ar, 2, 3);
        assertTrue(24 == res);
        res = MethodsForTest.sumElementsArray(ar, 5, 4);
        assertTrue(-56 == res);
        //negative
        res = MethodsForTest.sumElementsArray(null, 5, 4);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar, 0, 9);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar, -1, 5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar, 4, -1);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar, 9, 5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,ar.length, 5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,3, ar.length);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,6, 1);
        assertNull(res);

        int[] ar1 = {};
        res = MethodsForTest.sumElementsArray(ar1, 5, 4);
        assertNull(res);

        }
    }

/*
HW 10
 1.
public static String concatWithSym(String s1,
                                        String s2,
                                        char sym)
      s1-> "hello"
      s2-> "money"
      sym-> '#'

      concat and return "hello#money"
      in case any problem return null

      2.
      public static String concatStrs (String[] ar1, String [] ar2,
                    0     1     2        3              int index1,int index2)
         ar1->["hello"]["bye"]["money"]["happy"]
         index1 = 2
                0      1       2
         ar2->["yes"]["no"]["maybe"]
         index2 = 1

        concat and return "moneyno"
        in case any problem return null

 */
