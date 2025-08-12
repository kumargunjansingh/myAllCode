package Regular_Expression;
import java.util.regex.*;

public class Reg_Exp1 {
     public static void main(String[] main) 
     {
    	 String reg = "A.*";  
    	 String s = "Aapple";  
//    	 System.out.println(Pattern.matches(reg, s));  
    	 
    	 
//    	 String reg = "404";  
//    	 String s = "404";
    	 
    	 Pattern p1 = Pattern.compile(reg);  
    	 Matcher m1 = p1.matcher(s);  
    	 System.out.println(m1.matches());    
     
     }
}                          