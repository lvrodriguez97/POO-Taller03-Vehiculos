public class Boat extends Train {
    
    private float baseFare;

    public Boat(float km){
        super(km);
        setFarePerKm(10000);
        setFixedCharge(20000);
        setBaseFare(5000);
    }

    private void setBaseFare(float c){
        baseFare = c;
    }

    public float getBaseFare(){
        return baseFare;
    }
    @Override 
    public float fareCalculus(){
        return getBaseFare()+(getTripDistance()*getFarePerKm())+getFixedCharge();
    }

}
