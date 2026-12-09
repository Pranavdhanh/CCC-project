//import Student.java;
import java.util.*;
public class Main{
    public static boolean isValidemail(Set<String> s,String e){
        if(e.endsWith(".kongu.edu") && !s.contains(e))
        return true;
        return false;
    }
    public static boolean isValidname(String e){
        if(e!=null && e.matches("[a-zA-Z]+"))
        return true;
        return false;
    }
    public static boolean isValidrno(Set<String> s,String e){
        if(e.length()>=8 && !s.contains(e)){
            if(e.substring(0,2).matches("[0-9]+") && e.substring(2,5).matches("[A-Z]+") && e.substring(5,8).matches("[0-9]+")){
                return true;
            }
            return false;
        }
        return false;
    }
    public static boolean isValidpass(Set<String> s,String e){
        if(e!=null && e.length()>8 && e.contains("[a-zA-Z]+") && e.contains("[0-9]+") && e.matches(".*[$#@!&_].*") && !s.contains(e))
        return true;
        return false;
    }
    public static void main(String[] args){
        List<Student> s=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        Set<String> rnum=new HashSet<>();
        Set<String> emid=new HashSet<>();
        Set<String> pw=new HashSet<>();
        while(true){
            System.out.println("Enter the operation to be performed: Register/Login/Exit");
            String ch=sc.nextLine();

            switch(ch){
                case "Register":
                    System.out.println("Enter the Name:");
                    String na=sc.nextLine();
                    System.out.println("Enter the Roll Number:");
                    String roll=sc.nextLine();
                    System.out.println("Enter the Email:");
                    String em=sc.nextLine();
                    System.out.println("Enter the Password:");
                    String pa=sc.nextLine();
                    System.out.println("Renter the Password:");
                    String pa1=sc.nextLine();
                    if(!pa.equals(pa1)){
                        System.out.println("Password Mismatched");
                        break;
                    } 
                    System.out.println("Enter the Date of Birth:");
                    String dob=sc.nextLine();
                    Student ns=new Student(na,roll,em,pa,dob);
                    if(isValidpass(pw,pa)&& isValidname(na) && isValidemail(emid,em) && isValidrno(rnum,roll)){
                    s.add(ns);
                    }
                    else{
                        System.out.println("Error in credential format given..Try Again");
                    }
                    break;
                case "Login":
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
                        System.out.println("Login Failed");
                    }
                    break;
                case "Exit":
                    break;
                default:
                    break;
            }
        }
    }
}