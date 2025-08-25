import java.util.*;
class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maths = sc.nextInt();
        int science = sc.nextInt();
        int history = sc.nextInt();
        int avg = (maths + science + history) / 3;
        System.out.println("Average Marks: " + avg);
        if(avg >= 90) System.out.println("Grade: A");
        else if(avg >= 70) System.out.println("Grade: B");
        else if(avg >= 50) System.out.println("Grade: C");
        else if(avg >= 30) System.out.println("Grade: D");
        else System.out.println("Fail");
    }
}
