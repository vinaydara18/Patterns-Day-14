package com.codegnan.patternsexamples;

public class ButterflyPattern {

	public static void main(String[] args) {
		int rows=5;
		//upper part of the butterfly pattern(expanding wings)
		for(int i=1;i <=rows; i++) {//outer for loop(controls the current row number)
			//inner for loop 1:print the stars as left wing
			for(int j = 1;j<=i;j++) {
				System.out.print("*");
			}
			//inner for loop 2:print spaces in middle gap.
			//the number of spaces decreases as i increases.
			//formula = 2*(rows-i);
			int spaces=2*(rows-i);
			for(int k=1;k<=spaces;k++) {
				System.out.print(" ");
			}
			//inner for loop 3:print stars as right wing
			for(int a=1;a<=i;a++) {
				System.out.print("*");
			}
			System.out.println();
			
		}
		//lower part of the butter fly pattern
		for(int i=rows-1;i>=1;i--) {//outer for for below butterfly pattern rows.
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			//innerloop2 print spaces.
			int spaces= 2 *(rows-i);
			for(int k=1;k <= spaces; k++) {
				System.out.print(" ");
			}
			for(int a=1;a<=i;a++) {
				System.out.print("*");
			}
			System.out.println();
		}
			
		}
		}
