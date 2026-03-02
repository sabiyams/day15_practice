package com.sampleinheritance;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   String name=sc.nextLine();
	   int age=sc.nextInt();
	   int rollnumber=sc.nextInt();
	   Students s=new Students(name,age,rollnumber);
	   s.display();
	   sc.close();
	}
}


