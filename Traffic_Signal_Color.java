public class Traffic_Signal_Color{
  
    public String trafficSignal(int timer) {
        if(timer == 0){
            return "Green";
        }else if(timer == 30){
            return "Orange";
        }else if(timer >=30 && timer <=90){
            return "Red";
        }
        return "Invalid";
    }
}
