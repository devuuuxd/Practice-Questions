public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double sucessrate;
        if (speed<=4){
            sucessrate=1.0;
        }
        else if (speed >4 && speed <=8){
            sucessrate=0.90;
        }
        else if(speed == 9){
            sucessrate=0.80;
        }
        else{
            sucessrate=0.77;
        }
        
        return speed*221*sucessrate;
        }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed)/60);
    }
}
