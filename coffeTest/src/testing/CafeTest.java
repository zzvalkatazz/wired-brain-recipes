package testing;

import org.junit.Assert;
import org.junit.Test;

import static testing.CoffeeType.ESPRESSO;
import static testing.CoffeeType.LATTE;

public class CafeTest
{
    public static final int  ESPRESSO_BEANS =ESPRESSO.getRequiredBeans();
    public static final int NO_MILK = 0;
    @Test
    public void canBrewEspresso()
    {
        // Given
        Cafe cafe = new Cafe();
        cafe.restockBeans(ESPRESSO.getRequiredBeans());

        // When
        Coffee coffee = cafe.brew(ESPRESSO);

        // Then
        Assert.assertEquals(ESPRESSO, coffee.getType());
        Assert.assertEquals(NO_MILK, coffee.getMilk());
        Assert.assertEquals(ESPRESSO_BEANS, coffee.getBeans());
    }
    @Test
    public void brewingEspressoConsumesBeans(){
        // Given
        Cafe cafe = new Cafe();
        cafe.restockBeans(7);

        // When
        Coffee coffee = cafe.brew(ESPRESSO);

        //Then
        Assert.assertEquals(1,cafe.getBeansInStock());
    }
    @Test
    public void canBrewLatte(){
        //given
        Cafe cafe = new Cafe();
        cafe.restockBeans(LATTE.getRequiredBeans());
        cafe.restockMilk(227);

        Coffee coffee = cafe.brew(LATTE);
        Assert.assertEquals("Wrong coffee type",LATTE,coffee.getType());

    }
    //then
    @Test(expected = IllegalStateException.class)
    //@Test
    public void lattesRequiresMilk(){
        Cafe cafe = new Cafe();
        cafe.restockBeans(7);

        cafe.brew(LATTE);
    }


}