package week2Workshop;

interface A{
	default void show() {
		System.out.println("Hello from A");
	}
}

interface B{
	default void show() {
		System.out.println("Hello from B");
	}
}

class C implements A , B{
	public void show() {
        A.super.show();
        B.super.show();
    }
}
public class MutipleInheritence2 {

	public static void main(String[] args) {
		C cat = new C();
		cat.show();
	}

}
