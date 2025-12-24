package main;




/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args){
        Student s1= new Student();
        s1.collegeID="np01cp4s";
        s1.name="Sandesh";
        s1.age=22;
        
        System.out.println(s1.collegeID);
        System.out.println(s1.name);
        System.out.println(s1.age);
        
        Student s2=new Student();
        s2.collegeID="np01cp3a";
        s2.name="Supriya";
        s2.age=19;
        
        Student s3=new Student();
        s3.collegeID="np0188cp8b";
        s3.name="Aryan";
        s3.age=22;
        
        house h1=new house();
        h1.houseID="2998";
        h1.location="sanischare";
        h1.name="simran";
        h1.colour="blue";
        
        System.out.println(h1.houseID);
        System.out.println(h1.location);
        System.out.println(h1.name);
        System.out.println(h1.colour);
        
        house h2=new house();
        h2.houseID="1424";
        h2.location="kathmandu";
        h2.name="seminar";
        h2.colour="yellow";
        
        System.out.println(h2.houseID);
        System.out.println(h2.location);
        System.out.println(h2.name);
        System.out.println(h2.colour);
        
        //book
        book b1=new book();
        b1.title="harrypotter";
        b1.author="jkrowling";
        b1.price=5550;
        
        System.out.println(b1.title);
        System.out.println(b1.author);
        System.out.println(b1.price);
        
        book b2=new book();
        b2.title="1984";
        b2.author="georgeorwell";
        b2.price=4500;
        
        System.out.println(b2.title);
        System.out.println(b2.author);
        System.out.println(b2.price);
        
    //rectangle
    rectangle r1=new rectangle();
    r1.length=60;
    r1.breadth=40;
    
    
    System.out.println(r1.length);
    System.out.println(r1.breadth);
    r1.area();
    
    rectangle r2=new rectangle();
    r2.length=80;
    r2.breadth=60;
    
    
    System.out.println(r2.length);
    System.out.println(r2.breadth);
    r2.area();
    
    //laptop
    laptop l1= new laptop("acer",8,90000);
        laptop l2= new laptop("Dell",16,60000);
        laptop l3= new laptop("Lenovo",16,400000);
        l1.check();
        l2.check();
        l2.check();
    
    //employee
    employee e1=new employee();
        e1.employeeID="np01";
        e1.name="Aryan";
        e1.salary=50000;
        System.out.println(e1.employeeID);
        System.out.println(e1.name);
        System.out.println(e1.salary);
       
        employee e2=new employee();
        e2.employeeID="np01";
        e2.name="Aryan";
        e2.salary=50000;
        System.out.println(e2.employeeID);
        System.out.println(e2.name);
        System.out.println(e2.salary);
       
        employee e3=new employee();
        e3.employeeID="np01";
        e3.name="Aryan";
        e3.salary=50000;
        System.out.println(e3.employeeID);
        System.out.println(e3.name);
        System.out.println(e3.salary);
        System.out.println("\n");
        System.out.println("The details of employee with highest salay :");
        if(e1.salary>e2.salary && e1.salary>e3.salary)
        {
           e1.detail();
        }
        else if(e2.salary>e3.salary && e2.salary>e3.salary)
        {
           e2.detail();
        }
        else
        {
            e3.detail();
        }
        

         
    //mobile
    mobile m1=new mobile("iphone11",80000);
    System.out.println(m1.brand);
    System.out.println(m1.price);
    m1.isaffortable();
    
    mobile m2=new mobile("Nokia",30000);
    System.out.println(m2.brand);
    System.out.println(m2.price);
    m2.isaffortable();
    
    mobile m3=new mobile("samsung",60000);
    System.out.println(m3.brand);
    System.out.println(m3.price);
    m3.isaffortable();
    
    //result
    result sub1=new result(90,40,50);
        result sub2=new result(70,30,40);
        result sub3=new result(50,40,90);
        sub1.subject();
        sub2.subject();
        sub3.subject();
        
      // BankAccount
    bankacc acc1= new bankacc(202,"Aryan",8000);
    bankacc acc2= new bankacc(203,"Sanjeev",8000);
        acc1.deposit();
        acc1.withdraw();
        acc2.deposit();
        acc2.withdraw();
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    
        
        
        
        
        
    }
    
}
