package array.ex;

public class ArrayEx1 {

    public static void main(String[] args) {
        int[] students = {90, 80, 70, 60, 50};

        int total = 0;
        double average = 0;

        for (int student : students) {
            total += student;
        }
        average = total / 5;

        System.out.println(total);
        System.out.println(average);
    }
}
