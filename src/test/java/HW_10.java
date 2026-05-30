public class HW_10 {

    public static String concatWithSym(String s1, String s2, char sym){
        if (s1 == null || s2 == null ||
        s1.isBlank() || s2.isBlank() ||
    s1.isEmpty() || s2.isEmpty())
            return null;
        return s1 + sym + s2;
    }

    public static String concatStrs (String[] ar1, String [] ar2, int index1,int index2){
        if (ar1 == null || ar2 == null) {
            return null;
        }

        if (index1 < 0 || index1 >= ar1.length ||
                index2 < 0 || index2 >= ar2.length) {
            return null;
        }
        return ar1[index1] + ar2[index2];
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
