class Student{
    private String name,rno;
    private String email,pass;
    private String dob;
     Student(String a,String b,String c,String d,String e){
        name=a;
        rno=b;
        email=c;
        pass=d;
        dob=e;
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
     String getdob(){
        return dob;
     }
}