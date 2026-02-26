package linkedList;

public class BoxDriver {
	public static void main(String[] args) {
	Box<Integer> b1 = new Box<>(12);
	System.out.println(b1.getValue());
	Box<Double> b2 = new Box<>(12.5);
	System.out.println(b2.getValue());
}
}
