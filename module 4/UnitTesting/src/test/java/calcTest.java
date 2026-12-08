import in.coderarmy.calc;
import org.junit.jupiter.api.Test;

// to import static methods directly
import static org.junit.jupiter.api.Assertions.*;

public class calcTest {
    @Test
    public void sumTest(){
    calc obj = new calc();
        int result = obj.sum(12, 12);
    assertEquals(24, result);
    }
    @Test
    public void subtactTest(){
        calc obj = new calc();
        int results= obj.subtract(90,37);
    assertEquals(53,results );
    }
}
