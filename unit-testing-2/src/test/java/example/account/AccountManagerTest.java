package example.account;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountManagerTest {

    @Test
    void givenCustomerWithSufficientBalance_whenWithdraw_thenSucceed() {
        //Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);
         //Act
        String result = am.withdraw(c, 500);
          //Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(500, c.getBalance());
    }

    @Test
    void givenCustomerWithInsufficientBalanceAndCreditNotAllowed_whenWithdraw_thenFail() {
        //Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(300);
        c.setCreditAllowed(false);
         //Act
        String result = am.withdraw(c, 500);
         //Assert
        Assertions.assertEquals("insufficient account balance", result);
        Assertions.assertEquals(300, c.getBalance());
    }

    @Test
    void givenCustomerWithInsufficientBalanceAndCreditAllowedAndLessThanMaxCredit_whenWithdraw_thenSucceed() {
        //Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(300);
        c.setCreditAllowed(true);
         //Act
        String result = am.withdraw(c, 500);
         //Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(-200, c.getBalance());
    }

    @Test
    void givenCustomerWithCreditAllowedButExceedsMaxCreditAndNotVip_whenWithdraw_thenFail() {
        //Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(300);
        c.setCreditAllowed(true);
        c.setVip(false);
         //Act
        String result = am.withdraw(c, 1500);
          //Assert
        Assertions.assertEquals("maximum credit exceeded", result);
        Assertions.assertEquals(300, c.getBalance());
    }

    @Test
    void givenCustomerWithCreditAllowedAndExceedsMaxCreditButVip_whenWithdraw_thenSucceed() {
        //Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(300);
        c.setCreditAllowed(true);
        c.setVip(true);
       //Act
        String result = am.withdraw(c, 1500);
       //Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(-1200, c.getBalance());
    }

    @Test
    void givenPositiveDepositAmount_whenDeposit_thenBalanceIncreases() {
        //Arrange 
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(500);
         //Act
        am.deposit(c, 200);
       //Assert
        Assertions.assertEquals(700, c.getBalance());
    }

    @Test
    void givenInvalidDepositAmount_whenDeposit_thenBalanceDoesNotChange() {
            //Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(500);
        //Act
        am.deposit(c, -100);
        am.deposit(c, 0);
        //Assert
        Assertions.assertEquals(500, c.getBalance());
    }
}
