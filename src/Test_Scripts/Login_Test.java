package Test_Scripts;

public class Login_Test {

	   int rollno;//instance variable  
	   String name;  
	   static String college ="ITS";//static variable  
	   //constructor  
	   Login_Test(int r, String n){  
	   rollno = r;  
	   name = n;  
	   }  
	   //method to display the values  
	   void display ()
	   {
		   System.out.println(rollno+" "+name+" "+college);
	   }  

	//Test class to show the values of objects  
	 public static void main(String args[]){  
		 
		 Login_Test s1 = new Login_Test(111,"Karan");  
		 Login_Test s2 = new Login_Test(222,"Aryan");  
		 
	 //we can change the college of all objects by the single line of code  
	 //Student.college="BBDIT";  
		 
	 s1.display();  
	 s2.display();  
	 }  
}
	  
