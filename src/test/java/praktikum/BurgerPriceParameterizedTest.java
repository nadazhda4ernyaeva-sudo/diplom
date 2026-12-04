package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerPriceParameterizedTest {

    private final float bunPrice;
    private final float saucePrice;
    private final float fillingPrice;
    private final float expectedTotal;

    private Bun bunMock;
    private Ingredient sauceMock;
    private Ingredient fillingMock;

    public BurgerPriceParameterizedTest(float bunPrice, float saucePrice, float fillingPrice, float expectedTotal) {
        this.bunPrice = bunPrice;
        this.saucePrice = saucePrice;
        this.fillingPrice = fillingPrice;
        this.expectedTotal = expectedTotal;
    }

    @Parameterized.Parameters(name = "Тест {index}: булка={0}, соус={1}, начинка={2} -> итог={3}")
    public static Object[][] testPriceCombinations() {
        return new Object[][]{
                {120.0f, 45.0f, 180.0f, 465.0f},
                {0.0f, 0.0f, 0.0f, 0.0f},
                {99.5f, 30.25f, 140.75f, 370.0f},
                {250.0f, 0.0f, 150.0f, 650.0f}
        };
    }

    @Before
    public void createMocks() {
        bunMock = Mockito.mock(Bun.class);
        sauceMock = Mockito.mock(Ingredient.class);
        fillingMock = Mockito.mock(Ingredient.class);
    }

    @Test
    public void shouldCalculateTotalBurgerPrice() {
        Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);
        Mockito.when(sauceMock.getPrice()).thenReturn(saucePrice);
        Mockito.when(fillingMock.getPrice()).thenReturn(fillingPrice);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);

        assertEquals(expectedTotal, burger.getPrice(), 0.001f);
    }
}
