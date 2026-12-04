package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bunMock;

    @Mock
    private Ingredient sauceMock;

    @Mock
    private Ingredient fillingMock;

    @Before
    public void initBurger() {
        burger = new Burger();
    }

    @Test
    public void shouldSetBunToBurger() {
        burger.setBuns(bunMock);
        assertEquals(bunMock, burger.bun);
    }

    @Test
    public void shouldAddIngredientToBurger() {
        burger.addIngredient(sauceMock);
        assertEquals(1, burger.ingredients.size());
        assertEquals(sauceMock, burger.ingredients.get(0));
    }

    @Test
    public void shouldRemoveIngredientByIndex() {
        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(fillingMock, burger.ingredients.get(0));
    }

    @Test
    public void shouldMoveIngredientToNewPosition() {
        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);

        burger.moveIngredient(0, 1);

        assertEquals(fillingMock, burger.ingredients.get(0));
        assertEquals(sauceMock, burger.ingredients.get(1));
    }

    @Test
    public void shouldReturnOnlyDoubleBunPriceWhenNoIngredients() {
        Mockito.when(bunMock.getPrice()).thenReturn(125.0f);
        burger.setBuns(bunMock);

        float actualPrice = burger.getPrice();

        assertEquals(250.0f, actualPrice, 0.001f);
    }

    @Test
    public void shouldBuildReceiptWithoutIngredients() {
        Mockito.when(bunMock.getName()).thenReturn("crater bun");
        Mockito.when(bunMock.getPrice()).thenReturn(350.0f);

        burger.setBuns(bunMock);

        String expectedReceipt = String.format(
                "(==== crater bun ====)%n" +
                        "(==== crater bun ====)%n" +
                        "%nPrice: %f%n", 700.0f
        );

        assertEquals(expectedReceipt, burger.getReceipt());
    }

    @Test
    public void shouldBuildReceiptWithMultipleIngredients() {
        Mockito.when(bunMock.getName()).thenReturn("fluorescent bun");
        Mockito.when(bunMock.getPrice()).thenReturn(240.0f);

        Mockito.when(sauceMock.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(sauceMock.getName()).thenReturn("spicy galaxy");
        Mockito.when(sauceMock.getPrice()).thenReturn(90.0f);

        Mockito.when(fillingMock.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(fillingMock.getName()).thenReturn("meteorite beef");
        Mockito.when(fillingMock.getPrice()).thenReturn(420.0f);

        burger.setBuns(bunMock);
        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);

        String expectedReceipt = String.format(
                "(==== fluorescent bun ====)%n" +
                        "= sauce spicy galaxy =%n" +
                        "= filling meteorite beef =%n" +
                        "(==== fluorescent bun ====)%n" +
                        "%nPrice: %f%n", 990.0f
        );

        assertEquals(expectedReceipt, burger.getReceipt());
    }
}
