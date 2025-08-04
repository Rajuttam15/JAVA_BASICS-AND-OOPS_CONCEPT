public class oops1 {
    public static void main(String arga[]) {
        //creating a pen object
        Pen p1 = new Pen();
        p1.SetColor("Blue");
        p1.SetTip("Fine");
        System.out.println("Pen color: " + p1.color);
        System.out.println("Pen tip: " + p1.tip);

        //creating a student object
        Student s1 = new Student();
        s1.name = "John";
        s1.age = 20;
        s1.calpercentage(85, 90, 80);
        System.out.println("Student name: " + s1.name);
        System.out.println("Student age: " + s1.age);
        System.out.println("Student percentage: " + s1.percentage + "%");

        //creating a bank account object
        BankAccount account1 = new BankAccount();
        account1.accountnumber = "123456789";
        // Note: The password field is private and cannot be accessed directly


    }
}
class Pen {
    String color;
    String tip;

void SetColor(String newColor) {
    color = newColor;
}
void SetTip(String newTip) {
    tip = newTip;
}
}

class Student {
    String name;
    int age;
    int percentage;
    void calpercentage(int maths, int physics, int chemistry) {
        percentage = ((maths + physics + chemistry) / 3);
    }
}

class BankAccount {
    default String accountnumber;
    private String password;
    void SetPassword(String newPassword) {
        password = newPassword;
    }
    


}