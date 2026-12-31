import java.beans.Transient;
import org.junit.*;
public class addTest{

    @Test
    public void vtest1foradd()
    {
        add add_var=new add();
        Assert.assertEquals(7,add_var.add_num(3, 4));
        Assert.assertEquals(5,add_var.add_num(1,4));
        Assert.assertEquals(4,add_var.add_num(2,2));
    }
}