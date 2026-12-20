import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
class authenticator{
public boolean isValidemail(Set<String> s,String e){
        if(e!=null && e.endsWith("@kongu.edu") && !s.contains(e))
            return true;
        return false;
    }
    public  boolean isValidname(String e){
        if(e!=null && e.matches("[a-zA-Z]+"))
        return true;
        return false;
    }
    public boolean isValidrno(Set<String> s,String e){
        if(e!=null &&e.length()==8 && !s.contains(e)){
            if(e.substring(0,2).matches("[0-9]+") && e.substring(2,5).matches("[A-Z]+") && e.substring(5,8).matches("[0-9]+")){
                return true;
            }
            return false;
        }
        return false;
    }
    public boolean isValidpass(Set<String> s,String e){
        if(e!=null && e.length()>=8 && e.matches(".*[a-zA-Z].*") && e.matches(".*[0-9].*") && e.matches(".*[$#@!&_].*") && !s.contains(e))
        return true;
        return false;
    }
    public boolean isValiddob(String e){
        if(e==null || !e.matches("[0-9]{2}-[0-9]{2}-[0-9]{4}"))
            return false;
        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate date = LocalDate.parse(e, formatter);
            return date.isBefore(LocalDate.now());
        }catch(DateTimeParseException ex){
            return false;
        }
    }
}