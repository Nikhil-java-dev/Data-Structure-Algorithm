package switchProject;

import java.util.Scanner;

public class Project {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char c;
		do {
			System.out.println("Enter Your Choice...");
			System.out.println("Press 1=>For Factorial calculation");
			System.out.println("Press 2=>For Power calculation");
			System.out.println("Press 3=>To Generate Multiplication Table up to n numbers");
			System.out.println("Press 4=>To Generate Fibonacci Series");
			System.out.println("Press 5=>To Check Prime Number");
			System.out.println("Press 6=>To Reverse a number");
			System.out.println("Press 7=>To check Palindrome Number");
			System.out.println("Press 8=>To Calculate total arrangements");
			System.out.println("Press 9=>To Calculate total Selections");
			System.out.println("Press 10=>To Generate nth Row of Pascal Triangle");
			System.out.println("Press 11=>To Generate  Row of Pascal Triangle");
			int choice = sc.nextInt();
			switch(choice) {
				case 1:
					System.out.println("You have selected Factorial Operation");
					System.out.println("Enter the Number: ");
					int n = sc.nextInt();
					int fact = getFact(n);
					System.out.println(n + "! = " + fact);
					break;
				
				case 2:
					System.out.println("You Have Selected Power Operation..");
					System.out.println("Enter a: ");
					int a = sc.nextInt();
					System.out.println("Enter b: ");
					int b = sc.nextInt();
					int pow = getPow(a, b);
					System.out.println(a + " To Power of " + b + " is: " + pow);
					break;
					
				case 3:
					System.out.println("You Have Selected Table Up To n Numbers Operation..");
					System.out.println("Enter the Number: ");
					int p = sc.nextInt();
					generateTableUpToNNumber(p);
					break;
					
				case 4:
					System.out.println("You Have Selected Fibonacci Operation..");
					System.out.println("Enter the Number: ");
					int fi = sc.nextInt();
					int fibo = generateFibonacci(fi);
					System.out.println("Your fibo is: " + fibo);
					break;
					
				case 5:
					System.out.println("You Have Selected Prime Number Operation ");
					System.out.println("Enter Number: ");
					int npr = sc.nextInt();
					boolean prime = isPalindrome(npr);
					if(prime) {
						System.out.println(npr + " is Prime Number!!!");
					} else {
						System.out.println(npr + " is Not a Prime Number!!!");
					}
					break;
					
				case 6:
					System.out.println("You Have Selected Reverse Operrations");
					System.out.println("Enter the number: ");
					int q = sc.nextInt();
					int rev = getReverse(q);
					System.out.println(q + " reverse is: " + rev);
					break;
					
				case 7:
					System.out.println("You Have Selected Palindrome Operation ");
					System.out.println("Enter Number: ");
					int np = sc.nextInt();
					boolean palin = isPalindrome(np);
					if(palin) {
						System.out.println("Number is Palindrome Number!!!");
					} else {
						System.out.println("Number is Not a Palindrome Number!!!");
					}
					break;
					
				case 8:
					System.out.println("You Have Selected total Arrangement Operation ");
					System.out.println("Enter Number: ");
					int num = sc.nextInt();
					System.out.println("Enter Range: ");
					int range = sc.nextInt();
					int perm = printPermutation(num, range);
					System.out.println("Total Permutation is: " + perm);
					break;
					
				case 9:
					System.out.println("You Have Selected total Arrangement Operation ");
					System.out.println("Enter Number: ");
					int ns = sc.nextInt();
					System.out.println("Enter Range: ");
					int rs = sc.nextInt();
					int comb = printCombination(ns, rs);
					System.out.println("Total Permutation is: " + comb);
					break;
					
				case 10:
					System.out.println("You Have Selected Nth row of Pascal Tringle");
					System.out.println("Enter Nth Row: ");
					int row = sc.nextInt();
					printPascal(row);
					break;
					
				case 11:
					System.out.println("You Have Selected  row for Pascal Tringle");
					System.out.println("Enter Row: ");
					int r = sc.nextInt();
					printPascalTringle(r);
					break;
					
				
				default:
					System.out.println("Invalid! Please Select Valid Choice...");
			}
			System.out.println("Enter y / Y to continue...");
			c = sc.next().charAt(0);
		} while(c == 'y' || c == 'Y');
		System.out.println("=======Program Ends=======");
		sc.close();
	}
	
	public static int getFact(int n) {
		int fact = 1;
		int i = 1;
		while(i <= n) {
			fact = fact * i;
			i++;
		}
		return fact;
	}
	
	public static int getPow(int a, int b) {
		int pow = 1;
		for(int i = 1; i <= b; i++) {
			pow = pow * a;
		}
		return pow;
	}
	
	public static void generateTableUpToNNumber(int n) {
		for(int i = 1; i <= n; i++) {
			for(int j = 1; j <= 10; j++)
				System.out.println(i + " * " + j + " = " + i * j);
			System.out.println("=========================");	
		}
	}
		
		public static int getReverse(int n) {
			int rev = 0;
			while(n > 0) {
				int rem = n % 10;
				rev = rev * 10 + rem;
				n /= 10;
			}
			return rev;
		}
		
		public static int generateFibonacci(int n) {
			if(n == 0)
				return 0;
			if(n == 1)
				return 1;
			return generateFibonacci(n - 1) + generateFibonacci(n - 2);
			
		}
		
		public static void printPascal(int n) {
			int comb = 1;
			System.out.printf("%-4d",comb);
			for(int i = 0; i < n; i++) {
				comb = comb * (n - i) / (i + 1);
				System.out.printf("%-4d", comb);
			}
		}
		
		public static void printPascalTringle(int n) {
			int space = n;
			for(int i = 0; i <= n; i++) {
				for(int j = 1; j <= space; j++)
					System.out.print("  ");
				printPascal(i);
				space--;
				System.out.println();
			}
		}
		
		public static int  printPermutation(int n, int r) {
			if(r > n) {
				System.out.println("permutation not allowed...");
				return 0;
			}
			int perm = 1;
			for(int i = 0; i < r; i++ ) {
				perm = perm * (n -i);
			}
			return perm;
		}
		
		public static int  printCombination(int n, int r) {
			if(r > n) {
				System.out.println("Combination not allowed...");
				return 0;
			}
			int comb = 1;
			for(int i = 0; i < r; i++ ) {
				comb = comb * (n - i) / (i + 1);
			}
			return comb;
		}
		
		public static boolean isPalindrome(int n) {
			int rev = getReverse(n);
			if(n != rev)
				return false;
			return true;
		}
		
		public static boolean isPrime(int n) {
			if(n < 2)
				return false;
			else if(n == 2 || n == 3)
				return true;
			else if(n % 2 == 0)
				return false;
			int i = 3;
			for(i = 3; i * i <= n; i += 2) {
				if(n % i == 0)
					return false;
			}
			return true;		
		}
	}
