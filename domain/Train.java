public class Train extends Taxi {
    
    public Train(float km ){
        super(km);
        setFarePerKm(1000);
        setFixedCharge(25000);
    }
}
