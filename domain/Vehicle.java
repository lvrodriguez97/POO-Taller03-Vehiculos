public abstract class Vehicle {

    private int id = 0;

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public abstract float fareCalculus();
    

}
