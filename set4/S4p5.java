class Box<T>{
    T value;
    Box(T v){
        value=v;
    }
    void setValue(T v){
        value=v;
    }
    T getValue(){
      return value;
    }
}
public class S4p5{
    public static void main(String[] args){
        Box<Integer> b1= new Box<>(5);
        Box<String> b2= new Box<>("DrishtiRainaTheGreat");
        Box<Double> b3= new Box<>(46.9);
        System.out.println("Integer object"+b1.getValue());
        System.out.println("sTRING object"+b2.getValue());
        System.out.println("Double object"+b3.getValue());
        
    }
}
