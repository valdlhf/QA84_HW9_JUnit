import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class HW_10_Main {
    @Test
    public void concatWithSym(){
        //positive
        String s1 = "hello";
        String s2 = "money";
        char sym = '#';
        assertEquals("hello#money", HW_10.concatWithSym(s1, s2, sym));

        //negative
        assertNull(HW_10.concatWithSym("   ", "money", '#'));
        assertNull(HW_10.concatWithSym(null, "money", '#'));
        assertNull(HW_10.concatWithSym("", "money", '#'));
    }
        @Test
        public void concatStrs(){
            //positive
            String[] ar1 = {"hello", "bye", "money", "happy"};
            String[] ar2 = {"yes", "no", "maybe"};
            String res12 = HW_10.concatStrs(ar1, ar2, 2, 1);
            assertEquals("moneyno", res12);

            //negative
            String[] ar3 = null;
            String[] ar4 = {"yes", "no", "maybe"};
            String res34 = HW_10.concatStrs(ar3, ar4, 2, 1);
            assertNull(res34);


            String[] ar7 = {"hello", "bye", "money", "happy"};
            String[] ar8 = {"yes", "no", "maybe"};
            String res78 = HW_10.concatStrs(ar7, ar8, 8, 1);
            assertNull(res78);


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
