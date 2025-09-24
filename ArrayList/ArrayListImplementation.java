import java.util.ArrayList;

public class ArrayListImplementation {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>(); //ArrayList implimentation

        // Array operations...
        list.add(2);
        list.add(3);
        list.add(4);
        list.remove(0);
        list.add(2, 55);
        
        list.set(0, 100);
        System.out.println(list.contains(100)); //Contains checks wheather the elemen is in the array or not
        System.out.println(list.size());
        System.out.println(list.get(1));

        System.out.println(list);
    }
}


