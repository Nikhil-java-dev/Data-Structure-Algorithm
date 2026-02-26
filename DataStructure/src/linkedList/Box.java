package linkedList;

public class Box <E> {
	E e;
	
	Box(E e){
		this.e = e;
	}
	
	public E getValue() {
		return e;
	}
}
