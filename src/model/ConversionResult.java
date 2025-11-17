package model;

    public class ConversionResult {
        private final double amount;
        private final String currency;
        private final double converted;

        public ConversionResult(double amount, String currency, double converted) {
            this.amount = amount;
            this.currency = currency;
            this.converted = converted;
        }

        @Override
        public String toString() {
            return amount + " USD = " + converted + " " + currency;
        }
    }

