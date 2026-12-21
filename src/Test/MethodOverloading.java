package Test;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name= "India";
		String id="Revoke";
		
	/*	MethodOverloading obj=new MethodOverloading();*/
		display(name);
		display(name, id);
		
	}
	
		
		public static void display(String name) {
			System.out.println(name);
			
		}
public static void display (String name, String id) {
			System.out.println(id);
		}


	}

	


