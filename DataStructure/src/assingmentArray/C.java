package assingmentArray;

public class C implements A, B{
	public void m1() {
		System.out.println("Implementation of m1 method from interface A");
	}

	public void m2() {
		System.out.println("Implementation of m2 method from interface B");
	}

	public static void main(String[] args) {
		C obj = new C();
		obj.m1();
		obj.m2();
	}
}
