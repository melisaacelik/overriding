public class Fruit {
    String name;
    double calories;
    public Fruit(String name,double calories){
        this.name=name;
        this.calories=calories;

    }
    public String getInfo(){
        return "fruit's name :"+name+"fruit's calories:"+calories;
    }
    public void describe(){
        System.out.println("Fruit:" +getInfo());
    }
}
