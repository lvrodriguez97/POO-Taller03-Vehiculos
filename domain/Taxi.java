public  class Taxi extends Vehicle {
    
    private float fixedCharge;
    private  float farePerKm;
    private float tripDistanceInKm;

    public Taxi( float km ){
        setFixedCharge(4000);
        setFarePerKm(2500);
        setTripDistanceInKm(km);
    }

    public void setTripDistanceInKm(float d){
        if(d <= 0){
            throw new IllegalArgumentException("Ingrese una distancia valida");
        }
        tripDistanceInKm = d;
    }

    protected void setFixedCharge(float c){
        fixedCharge = c;
    }

    protected void setFarePerKm(float f){
        farePerKm = f;
    }

    public float getTripDistance(){
        return tripDistanceInKm;
    }

    public float getFarePerKm(){
        return farePerKm;
    }

    public float getFixedCharge(){
        return fixedCharge;
    }

    @Override 
    public float fareCalculus(){
        return getFixedCharge()+ (getFarePerKm()*getTripDistance());
    }
}
