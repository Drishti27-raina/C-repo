public class S4p6{
    public static <T extends Comparable <T>>T findMax(T a, T b,T c ){
        T max=a;
        if(b.compareTo(max)>0 ){
            max=b;
        }
        if  (c.compareTo(max)>0){
            max=c;
        }
        return max;
        
    }
    public static void main(String[] args){
        
        System.out.println("Maximum among integers:"+findMax(10,20,30));
        System.out.println("Maximum among strings:"+findMax("Dr","Rs","cHA"));
        System.out.println("Maximum among DOUBLE:"+findMax(10.7,20.6,30.9));
    }
    }
