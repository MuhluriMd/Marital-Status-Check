import java.util.Scanner;
public class MaritalStatus
{
	public static void main(String[] args)
	{
		Scanner kb=new Scanner(System.in);
		
		char maritalStatusCode;
		String description="";
		
		System.out.print("Enter your marital status:");
		maritalStatusCode=kb.next().charAt(0);
		
		switch(maritalStatusCode){
		
         case 's': case 'S':
		 description="Single";
		 break;
			
		case 'm':case 'M':
		  description="Married";
		break;

        case 'd':case 'D':
          description="Divorced";
         break;

        case 'c':case 'C':
          description="Civil Partnership";
        break; default: 
			  description="Invalid Marital status";
			
		}
		System.out.println("Your marital status is "+description);
	}
	
}