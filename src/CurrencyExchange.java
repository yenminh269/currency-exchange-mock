public class CurrencyExchange {
    RateService theService;

    public int markDown(int value) {
        return value - value * 2 / 100;
    }

    public int getRate(String currency) {
        if (this.theService != null) {
            try {
                int theRate = this.theService.rateForCurrency(currency);
                return this.markDown(theRate);
            } catch (Exception ex) {
                String message = String.format("Error talking to vendor: %s", ex.getMessage());
                this.writeToLog(message);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void setRateService(RateService rateService) {
        this.theService = rateService;
    }

    public void writeToLog(String message) {
        throw new RuntimeException("Not implemented yet");
    }
}