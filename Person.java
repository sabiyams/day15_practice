package com.sampleinheritance;

public class Person {
		String name;
		int age;

		// constructor
		public Person(String name, int age) {
			this.name = name;
			this.age = age;
		}

		// display
		public void display() {
			System.out.println("Name: " + name);
			System.out.println("Age: " + age);
		}
}


