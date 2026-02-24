import java.util.*;

public class OOPS {
    public static void main(String args[]) {
        System.out.println("Hello Oops");
        // Pen p1 = new Pen();
        // p1.setcolor("green");
        // System.out.println(p1.color);
        // p1.color = "blue";
        // System.out.println(p1.color);


        // BankAccount myAcc = new BankAccount();     //use of access modifiers
        // myAcc.username = "monu";
        // myAcc.password = "syn";
        // myAcc.setpassword("xyz");   //gives error as password has private access
        // System.out.println(myAcc.password); //error
        // System.out.println(myAcc.username);


        // Student s1 = new Student();
        // s1.name = "monu";
        // s1.roll = 15;
        // s1.password = "abc";
        // s1.marks[0] = 90;
        // s1.marks[1] = 80;
        // s1.marks[2] = 70;

        // Student s2 = new Student(s1);
        // s2.password = "xyz";
        // s1.marks[0] = 100;
        // System.out.println(s2.marks[0]);     //here changes in s2 marks will depend on copy constructor (swallow and deep copy concept)



        // Fish shark = new Fish();    //inheritance concept
        // shark.eat();

        // Deer d = new Deer();
        // d.eat();                  //method overriding concept  ( Run time Polymorphism)

        // Calculator calc = new Calculator();   //method overloading concept  (Compile time Polymorphism)
        // System.out.println(calc.sum(1, 2));
        // System.out.println(calc.sum(1.5f, 2.5f));
        // System.out.println(calc.sum(1, 2, 3));




        // Horse h = new Horse();  //abstraction concept
        // h.eat();
        // h.walk();
        // System.out.println(h.color); //output-brown  (parent class constructor called first)

        // Chicken c = new Chicken();
        // c.eat();
        // c.walk();

        //Animal2 a = new Animal2();  //error because Animal2 class is abstract(can't create object of abstract class) 
        //a.eat();




        // Queen q = new Queen();  //interface concept
        // q.moves();




        //have knowledge about static keyword   and    super keyword. 








        



    }
}

interface Chessplayer {  //interface concept  (100 percent abstraction)
    void moves();
}
class Queen implements Chessplayer {
    public void moves() {
        System.out.println("up, down, right, left, diagonal-in all directions");
    }
}
class Rook implements Chessplayer {
    public void moves() {
        System.out.println("up, down, right, left");
    }
}
class King implements Chessplayer {
    public void moves() {
        System.out.println("up, down, right, left, diagonal-by 1 step");
    }
}


abstract class Animal2 { //abstract class and constructor of abstract class
    String color;
    Animal2() {     //constructor of abstract class
        color = "brown";
    }

    void eat() {
        System.out.println("animal eats");
    }

    abstract void walk();
}
class Horse extends Animal2 {
    void changecolor() {
        color = "dark brown"; 
    }

    void walk() {
        System.out.println("walk on 4 legs");
    }
}
class Chicken extends Animal2 {
    void changecolor() {
        color = "yellow";
    }
    void walk() {
        System.out.println("walks on 2 legs");
    }
}


class Animal {    //parent class
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breathes");
    }
}
class Fish extends Animal {   //derived class  (Inheritance concept)
    int fins;

    void swim() {
        System.out.println("swims in water");
    }
}
class Deer extends Animal {   //method overriding concept  (Run time Polymorphism)
    void eat() {
        System.out.println("eats grass");
    }
}


class Calculator {      //method overloading concept   (Compile time Polymorphism)
    int sum(int a, int b) {
        return a+b;
    }
    float sum(float a, float b) {
        return a+b;
    }
    int sum(int a, int b, int c) {
        return a+b+c;
    }
}

class Student {     //use of copy constructor
    String name;
    int roll;
    String password;
    int marks[];

    static int percentage(int math, int phy, int chem) {    //static keyword (used to share same method of a given class)
        return (a+b+c)/3;
    }

    // Student(Student s1) {   //copy constructor   (Swallow copy concept comes in action in marks array)
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;
    // }

    Student(Student s1) {   //copy constructor  (Deep copy concept)
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0; i<s1.marks.length; i++) {
            this.marks[i] = s1.marks[i];
        }
    }

    Student() {
        marks = new int[3];
        System.out.println("student constructor called");
    }
}

class Pen {     // Encapsulation
    String color;
    int tip;

    void setcolor(String newcolor) {   //setters (is used when we do not have direct access to the properties of class )
        color = newcolor;
    }

    String getcolor() {      //getters
        return this.color;
    }

    void setTip(int newtip) {
        tip = newtip;
    }

    int getTip() {
        return this.tip;
    }
}

class BankAccount {
    public String username;  //using Access Modifiers
    private String password;

    public void setpassword(String pwd) {
        password = pwd;
    }
}