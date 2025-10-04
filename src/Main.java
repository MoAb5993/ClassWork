import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//        task1();
//        task2();
//        task3();
//        task4();
        task5();

    }

    public static void task1(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Привет, как тебя зовут? ");
        String answ = sc.nextLine();

        System.out.println("Привет, " + answ + ". Сколько тебе лет?");
        int answ1 = sc.nextInt();

        System.out.println(answ1 + "значит? Какая у тебя специальность?");
        String spec = sc.next();

        System.out.println("Славно. Рад знакомству, " + spec);

        sc.close();
    }

    public static void task2(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int first = sc.nextInt();

        System.out.print("Введите оператор: ");
        String oper = sc.next();

        System.out.print("Введите второе число: ");
        int second = sc.nextInt();


        if (oper.equals("+")){
            System.out.print(first + second);
        } else if (oper.equals("-")){
            System.out.print(first - second);
        } else if (oper.equals("*")){
            System.out.print(first * second);
        } else if (oper.equals("/")) {
            System.out.print(first / second);
        }
        sc.close();
    }
    public static void task3(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите число: ");
        int n = sc.nextInt();
        sc.close();

        if(n % 2 == 0){
            System.out.print("Число четное");
        } else {
            System.out.print("Число нечетное");
        }
    }

    public static void task4(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");

        int n = sc.nextInt();
        sc.close();

        for(int i = 1; i <= n; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }
        }
    }

    public static void task5(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите число: ");
        int n = sc.nextInt();
        int result = 1;

        sc.close();

        for(int i = 1; i <= n; i++){
            result *= i;
        }

        System.out.print(result);
        sc.close();
    }
}