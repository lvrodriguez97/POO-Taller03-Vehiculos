public class Airplane extends Bus {
    
    private float baseFare;

    public Airplane(float u){
        super(u);
        setBaseFare(150000);
        setPricePerUnit(10000);
    }

    protected void setBaseFare(float b){
        baseFare = b;
    }

    public float getBaseFare(){
        return baseFare;
    }

    @Override 
    public float fareCalculus(){
        return getBaseFare()+(getUnits()*getPricePerUnit());
    }
}   
