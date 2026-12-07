package GUI;

public class Student {
    static String name;
    String phNum;
    String address;
    int age; 


    Student(String name, int age, String add){
        this.name = name;
        this.age = age;
        this.address =add;

    }


     study(){
        System.out.println("The student studies");
    }
}
