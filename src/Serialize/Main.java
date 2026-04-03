package Serialize;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Emp implements Serializable{
	String name;
	int id;
	double salary;
	String address;
	public Emp(String name, int id, double salary, String address) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", salary=" + salary + ", address=" + address + "]";
	}
	
}


public class Main {
public static void main(String[] args) {
	Emp emp=new Emp("Jon", 1, 13000, "Mumbai");
	
	try {
		ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("test.txt"));
		objectOutputStream.writeObject(emp);
		objectOutputStream.close();
		System.out.println("file added");
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	try {
		ObjectInputStream inputStream=new ObjectInputStream(new FileInputStream("test.txt"));
		
		try {
			Emp emp2= (Emp) inputStream.readObject();
			System.out.println(emp2);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
