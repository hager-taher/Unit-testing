package example.store;

import example.account.AccountManager;
import example.account.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class StoreV2Test {

    @Test
    void givenEnoughQuantityAndSuccessfulWithdraw_WhenBuy_ThenQuantityDecrease() {
        AccountManager accountManager = mock(AccountManager.class);
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setPrice(100);
        product.setQuantity(4);
        Customer customer = new Customer();

        when(accountManager.withdraw(any(), anyInt())).thenReturn("success");

        store.buy(product, customer);

        assertEquals(3, product.getQuantity());
        verify(accountManager, times(1)).withdraw(eq(customer), eq(100));
    }

    @Test
    void givenProductOutOfStock_WhenBuy_ThenThrowException() {
        AccountManager accountManager = mock(AccountManager.class);
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(0);
        Customer customer = new Customer();

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
        store.buy(product, customer);
    });
    assertEquals("Product out of stock", exception.getMessage());
    }

  @Test
void givenEnoughQuantityAndFailedWithdraw_WhenBuy_ThenThrowException() {
    AccountManager accountManager = mock(AccountManager.class);
    Store store = new StoreImpl(accountManager);
    Product product = new Product();
    product.setPrice(100);
    product.setQuantity(4);
    Customer customer = new Customer();

    when(accountManager.withdraw(any(), anyInt()))
            .thenReturn("insufficient account balance");

    RuntimeException ex = assertThrows(RuntimeException.class,
            () -> store.buy(product, customer));

    assertEquals("Payment failure: insufficient account balance", ex.getMessage());
    verify(accountManager, times(1)).withdraw(eq(customer), eq(100));
}

}
