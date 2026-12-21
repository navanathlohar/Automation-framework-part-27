package Test;

public class NumberGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int abc[][]= {{12,34,23},{11,3,28},{11,55,46}};
		int min= abc[0][0];
		
		for(int i=0; i<3;i++){
			
			for(int j=0; j<3; j++) {
				
				if(abc[i][j]<min) {
					min= abc[i][j];
				}
			}
			
		}
		System.out.println(min);
	}

}
