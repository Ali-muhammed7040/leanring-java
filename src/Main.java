import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello world");
// primitive
        byte age = 12;
        int phone = 92309092;
        long phone2 = 92309092546456456L;
        float pi = 3.14F;
        char letter = '@';
        boolean isAdult = false;
// non primitive
//        String name  = new String("Ali");
        String name1 = "Ali";
        String name2 = "M";
        String name3 = name1 + " " + name2;
//        String name3 = name1.replace('A','G');
        System.out.println(name3.substring(0,3));
    }
}

