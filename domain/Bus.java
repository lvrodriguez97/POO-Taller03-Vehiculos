public class Bus extends Vehicle {
    
    private float pricePerUnit;
    private float units;

    public Bus(float u){
        setPricePerUnit(3450);
        setUnits(u);
    }

    protected void setPricePerUnit(float p){
        pricePerUnit = p;
    }
    public float getPricePerUnit(){
        return pricePerUnit;
    }

    protected void setUnits(float n){
        if(n<=0){
            throw new IllegalArgumentException("Ingrese una cantidad valida");
        }
        units = n;
    }

    public float getUnits(){
        return units;
    }


    @Override 
    public float fareCalculus(){
        return getPricePerUnit()*getUnits();
    }
}
