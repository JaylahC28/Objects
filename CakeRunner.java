// Student Name: Jaylah Carter
// LSU ID: 898260352
// Assignment: Lab 2

package CakeShop;


import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class CakeRunner {
	public static void main(String[] args){
		ArrayList<Cake> cakes = new ArrayList<Cake>();
		
		try {
			File file = new File("cakes.csv");
			Scanner in = new Scanner(file);
			
			if (in.hasNextLine()) {
				in.nextLine();
			}
			
			while(in.hasNextLine()) {
				String line = in.nextLine();
				String[] parts = line.split(",");
				
				Cake cake = new Cake();
				cake.setTiers (Integer.parseInt(parts[0]));
				cake.setFlavor (parts[1]);
				cake.setPrice(Double.parseDouble(parts[2]));
				
				cakes.add(cake);
			}
			in.close();
		} catch (FileNotFoundException e) {
	
		
		// Print Cakes
		for(Cake cake : cakes){
			cake.printCard();
		}
	}
	}
}	

