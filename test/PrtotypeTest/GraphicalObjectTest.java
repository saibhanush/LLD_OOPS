package PrtotypeTest;

import Protype_DP.BackgroundObject;
import Protype_DP.BackgroundObjectType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotSame;

public class GraphicalObjectTest {
    @Test
    public void testCLone()
    {
        BackgroundObject prototype = new BackgroundObject(0,0,15,20, BackgroundObjectType.TREE);
        //step 3 - create clone
        BackgroundObject clone = prototype.clone();
        clone.setX(1);
        clone.setY(1);
        assertNotSame(prototype,clone);

    }

    @Test
    public void TestObjectRegistry(){

    }
}
