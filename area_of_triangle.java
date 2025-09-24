import java.util.Scanner;  
public class area_of_triangle {  
    public static void main(String[] args){  
        Scanner sc = new Scanner(System.in);  
        System.out.print("Enter a first side of equilateral triangle ");  
        int s1 = sc.nextInt();  
        System.out.print("Enter a second side of equilateral triangle");  
        int s2 = sc.nextInt();  
        double area = Math.sqrt(3)/4*s1*s2;  
        System.out.println ("Area of equilateral triangle "+area);  
        sc.close();
    }  
}  

