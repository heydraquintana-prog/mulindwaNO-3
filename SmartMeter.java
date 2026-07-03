public class SmartMeter {

    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // Constructor
    public SmartMeter(String meterId, double openingCredit) {
        this.meterId = meterId;
        this.creditBalance = openingCredit;
        this.valveOpen = true;
    }

    // Load token
    public double loadToken(double amount) {

        if(amount > 0) {
            creditBalance += amount;
            valveOpen = true;
        }

        return creditBalance;
    }

    // Record water consumption
    public boolean recordConsumption(double litres) {

        if(!valveOpen)
            return false;

        double cost = litres * 50;

        if(cost > creditBalance) {

            creditBalance = 0;
            valveOpen = false;
            return false;
        }

        creditBalance -= cost;

        if(creditBalance <= 0) {
            creditBalance = 0;
            valveOpen = false;
        }

        return true;
    }

    public String getMeterId() {
        return meterId;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }
}