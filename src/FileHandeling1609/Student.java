package FileHandeling1609;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student ID");
		int id = sc.nextInt();
		System.out.println("Enter Student First Name");
		String Firstname = sc.next();
		System.out.println("Enter Student Last Name");
		String LastName = sc.next();
		System.out.println("Enter Student PhoneNumber");
		long PH = sc.nextLong();
		System.out.println("Enter Student City");
		String City = sc.next();
		
		String details = id +":" + Firstname +":" + LastName +":" + PH +":" + City;
		System.out.println(details);
		
		String path = "E:\\FileJava";
		
		String file = "StudentDetails.txt";
		
		File f = new File(path+"\\"+file);
		
		try {
			
			if(f.createNewFile()) {
				System.out.println("File created");
			}
			else {
				System.out.println("File already exists");
			}
			FileWriter writer =  new FileWriter(f , true);
			writer.write(details+System.lineSeparator());
			writer.close();
			System.out.println("details written in file"+ details);
		}catch(IOException e){
			e.printStackTrace();
		}finally {
			sc.close();
		}
	}
}
