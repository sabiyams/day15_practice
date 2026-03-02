package com.sampleinheritance;

	//student class
		//extends give the properties and methods from the parent class
		public class Students extends Person {
			int rollnumber;

			// constructor
			/*
			 * the extends only use the variables only but it can't aces the values that's
			 * why we take the parameter in student constructor
			 */
			public Students(String name, int age, int rollnumber) {
				super(name, age);// super keyword take the and jump into a parent class
				this.rollnumber = rollnumber;
			}

			// override display method
			@Override
			public void display() {
				super.display();
				System.out.println("Roll Number: " + rollnumber);
			}
		}

