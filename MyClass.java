import java.util.ArrayList;

public class MyClass {
  public static void main(String args[]) {
    ArrayList<Car> transportList = new ArrayList<>();
    
    Car teslaModelS = new Car("Tesla model S", 301, 10);
    Car teslaModelX = new Car("Tesla model X", 300, 10);
    Car teslaRodstar = new Car("Tesla Rodstar", 300, 10);
    Car lada2101 = new Car("Lada 2101", 80, 10);
    Race race = new Race(1000);
    
    transportList.add(teslaModelS);
    transportList.add(teslaModelX);
    transportList.add(teslaRodstar);
    transportList.add(lada2101);
    
    ArrayList<Car> finalRaceList = new ArrayList<>();
    
    for(int i = 0; i < transportList.size(); i++){
        if(transportList.get(i).isCharged()){
            finalRaceList.add(transportList.get(i));
        }
    }
     race.printList(finalRaceList);
     race.race(finalRaceList);
    
  }
}

class Car implements Electrocar{
    
    String model;
    int speed;
    int batteryLvl;
    int coordinateX;
    
    Car(String model, int speed, int batteryLvl){
        this.model = model;
        this.speed = speed;
        this.batteryLvl = batteryLvl;
    }

    public void move(){
        this.coordinateX = coordinateX + speed;
    }
    
    @Override
    public boolean isCharged(){
        return this.batteryLvl > 0;
    }
    @Override
    public String toString(){
        return "Модель: " + this.model + ", скорость: " + this.speed + ", уровень аккумулятора: " + this.batteryLvl;
    }
}

class Race{
    int distanceRace;
    boolean isWinner;
    
    public void printList(ArrayList<Car> arrayList){
        for(int i = 0; i < arrayList.size(); i++){
            System.out.println(arrayList.get(i));
        }
    }
    
    Race(int distanceRace){
        this.distanceRace = distanceRace;
    }
    
    public void race(ArrayList<Car> finalRaceList){
        
      while(!isWinner){
        for(int i = 0; i < finalRaceList.size(); i++){
            finalRaceList.get(i).move();
            if(finalRaceList.get(i).coordinateX >= distanceRace){
                System.out.println(finalRaceList.get(i).model + " Победил в гонке!");
                this.isWinner = true;
                break;
            }
        }
      }    
        
    }
}

interface Electrocar{
    
    boolean isCharged();
    
}