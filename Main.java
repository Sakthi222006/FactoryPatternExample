// You are using Java
import java.util.*;
interface Animal{
    void speak();
}
class Dog implements Animal{
    public void speak(){
        System.out.println("woff");
    }
}
class Cat implements Animal{
    public void speak(){
        System.out.println("Meow");
    }
}
class Lion implements Animal{
    public void speak(){
        System.out.println("Roar");
    }
}
class AnimalFactory{
    public static Animal create(String type){
        switch(type.toLowerCase()){
            case "dog":
                return new Dog();
            case "cat":
                return new Cat();
            case "lion":
                return new Lion();
            default:
                throw new IllegalArgumentException("invalid" + type);
        }
    }
}
class Main{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        String type=in.nextLine();
        Animal a1=AnimalFactory.create(type);
     
        
        a1.speak();
       
    }
} 
