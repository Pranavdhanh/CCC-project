//import Student.java;
import java.util.*;
public class Main{
    public static void main(String[] args){
        List<Student> s=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        Set<String> rnum=new HashSet<>();
        Set<String> emid=new HashSet<>();
        Set<String> pw=new HashSet<>();
        authenticator auth=new authenticator();
        while(true){
            System.out.println("Enter the operation to be performed: Register/Login/Exit");
            String ch=sc.nextLine().trim(); 

            switch(ch.toLowerCase()){
                case "register":
                    System.out.println("Enter the Name:");
                    String na=sc.nextLine();
                    System.out.println("Enter the Roll Number:");
                    String roll=sc.nextLine();
                    System.out.println("Enter the Email:");
                    String em=sc.nextLine();
                    System.out.println("Enter the Password:");
                    String pa=sc.nextLine();
                    System.out.println("Re-enter the Password:");
                    String pa1=sc.nextLine();
                    if(!pa.equals(pa1)){
                        System.out.println("Password Mismatched....");
                        break;
                    } 
                    System.out.println("Enter the Date of Birth(DD-MM-YYYY):");
                    String dob=sc.nextLine();
                    if(!auth.isValidname(na)){
                        System.out.println("Name is not valid");
                        break;
                    }
                    if(!auth.isValidrno(rnum,roll)){
                        System.out.println("Roll Number is not valid");
                        break;
                    }
                    if(!auth.isValidemail(emid,em)){
                        System.out.println("Email is not valid");
                        break;
                    }
                    if(!auth.isValiddob(dob)){
                        System.out.println("Date of Birth is not valid");
                        break;
                    }
                    if(!auth.isValidpass(pw,pa)){
                        System.out.println("Password is not valid");
                        break;
                    }
                    Student ns=new Student(na,roll,em,pa,dob);
                    System.out.println("Registered Successfully");
                    s.add(ns);
                    rnum.add(roll);
                    emid.add(em);
                    pw.add(pa);
                    break;
                case "login":
                    System.out.println("Enter the email and password");
                    String loginEm=sc.nextLine();
                    System.out.println("Did you forget your password?? (╥﹏╥)");
                    String c=sc.nextLine();
                    if(c.equalsIgnoreCase("Yes")){
                        System.out.println("Enter your registered email:");
                        String femail=sc.nextLine();
                        boolean found=false;
                        for(Student st:s){
                            if(st.getemail().equals(femail)){
                                System.out.println("Your password is: "+st.getpass()+" ʕ•́ᴥ•̀ʔっ♡");
                                found=true;
                                break;
                            }
                        }
                        if(!found){
                            System.out.println("Email not found");
                            break;
                        }
                    }
                    String loginPa=sc.nextLine();
                    boolean found=false;
                    for(Student st:s){
                        if(st.getemail().equals(loginEm) && st.getpass().equals(loginPa)){
                            System.out.println("Login Successful");
                            found=true;
                            break;
                        }
                    }

                    if(!found){
                        System.out.println("Login Failed.....Invalid Credentials");
                    }
                    break;
                case "exit":
                    System.out.println("Exiting program.....................................");
                    sc.close();
                    return ;
                default:
                    System.out.println("Invalid Operation....Please enter a valid operation");
                    return ;
            }
        }
    }
}