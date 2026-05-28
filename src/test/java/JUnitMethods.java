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

        }
    }


