public class VehicleList {
    
    private static final int MAX_VEHICLES = 200;
    private Vehicle [] vehicles;
    private int count;

    public VehicleList(){
        vehicles = new Vehicle[MAX_VEHICLES];
        count = 0;
    }

    public void addVehicle(Vehicle v){
        if(isArrayFull()){
            throw new IllegalStateException("Coleccion llena, operación no válida");
        }
        vehicles[count] = v;
        v.setId(count + 1);
        count++;
        
    }

    private boolean isArrayFull(){
        return count == MAX_VEHICLES;
    }

    public Vehicle getVehicles(int i){
        return vehicles[i];
    }

    public Vehicle getVehicleById(int id){
        Vehicle v;
        for(int i = 0; i < count; i++){
            if(vehicles[i].getId() == id){
                v = vehicles[i];
                return v;
            }
        }
        throw new IllegalArgumentException("No existe un Vehiculo con ID: "+id);

    }

    public float getTotalFare(){
        float total= 0;
        for(int i = 0; i < count;i++){
            total += vehicles[i].fareCalculus();
        }
        return total;
    }

    public int getCount(){
        return count;
    }
    
}
