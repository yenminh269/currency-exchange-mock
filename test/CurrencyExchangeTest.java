import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class CurrencyExchangeTest {
    CurrencyExchange currencyExchange;
    private final String NOK_CURRENCY = "NOK";

    @BeforeEach
    public void initialize() {
        this.currencyExchange = new CurrencyExchange();
    }

    @Test
    public void canary() {
        Assertions.assertTrue(true);
    }

    @Test
    public void markdownForProfitForRateOf100() {
        Assertions.assertEquals(9800, this.currencyExchange.markDown(10000));
    }

    @Test
    public void markdownForProfitForRateOf50() {
        Assertions.assertEquals(4900, this.currencyExchange.markDown(5000));
    }

    @Test
    public void markdownForProfitForRateOf97() {
        Assertions.assertEquals(9506, this.currencyExchange.markDown(9700));
    }

    @Test
    public void markdownForProfitForRateOf0() {
        Assertions.assertEquals(0, this.currencyExchange.markDown(0));
    }

    @Test
    public void getRateWhenThereIsNoVendor() {
        Assertions.assertEquals(0, this.currencyExchange.getRate("NOK"));
    }

    @Test
    public void getRateWhenThereIsOneVendor() {
        RateService rateService = (RateService)Mockito.mock(RateService.class);
        Mockito.when(rateService.rateForCurrency("NOK")).thenReturn(10000);
        this.currencyExchange.setRateService(rateService);
        Assertions.assertEquals(9800, this.currencyExchange.getRate("NOK"));
    }

    @Test
    public void getRateWhenThereIsOneVendorAndTheVendorHasError() {
        CurrencyExchange spy = createSpyWithWriteToLog();
        RateService rateServiceWithError = this.mockServiceThatThrowsErrorProcessing();
        spy.setRateService(rateServiceWithError);
        Assertions.assertEquals(0, spy.getRate("NOK"));
    }

    private RateService mockServiceThatThrowsErrorProcessing() {
        RateService rateServiceWithError = (RateService)Mockito.mock(RateService.class);
        Mockito.when(rateServiceWithError.rateForCurrency("NOK")).thenThrow(new Throwable[]{new RuntimeException("Error processing")});
        return rateServiceWithError;
    }

    @Test
    public void getRateShouldLogErrorWhenAVendorFails() {
        CurrencyExchange spy = createSpyWithWriteToLog();
        RateService rateServiceWithError = this.mockServiceThatThrowsErrorProcessing();
        spy.setRateService(rateServiceWithError);
        spy.getRate("NOK");
    }

    private static CurrencyExchange createSpyWithWriteToLog() {
        String msg = "Error talking to vendor: Error processing";
        CurrencyExchange spy = (CurrencyExchange)Mockito.spy(new CurrencyExchange());
        ((CurrencyExchange)Mockito.doNothing().when(spy)).writeToLog(msg);
        return spy;
    }
}