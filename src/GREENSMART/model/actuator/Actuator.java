package GREENSMART.model.actuator;

public class Actuator {
  double temp;
    double not;
    double lightRatio;

public Actuator(double t, double n, double l){
    temp = t;
    not = n;
    lightRatio = l;
}
public Actuator(){

}

public voiid readValue(){
    System.out.println("temp: "+temp);
}

public static void main(String[] args){
    Actuator a1 = new Actuator();
    Actuator a2 = new Actuator(25,42.5,25);

}

}
