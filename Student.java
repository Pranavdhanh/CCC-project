import java.time.format.DateTimeFormatter; 
import java.time.*;
class Student{
    private String name,rno;
    private String email,pass;
    private LocalDate dob;
     Student(String a,String b,String c,String d,String e){
        name=a;
        rno=b;
        email=c;
        pass=d;
        dob=LocalDate.parse(e, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
     }
     String getName(){
        return name;
     }
     String getrollno(){
        return rno;
     }
     String getemail(){
        return email;
     }
     String getpass(){
        return pass;
     }
     LocalDate getdob(){
        return dob;
     }
}