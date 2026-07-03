public class Mainclass {

    public static void main(String[] args) {

        SmartMeter meter = new SmartMeter("SM001",10000);

        meter.recordConsumption(50);

        System.out.println("Balance = "
                + meter.getCreditBalance());

        meter.loadToken(5000);

        System.out.println("Balance = "
                + meter.getCreditBalance());

        System.out.println("Valve Open = "
                + meter.isValveOpen());
    }

}