package week2Workshop;

interface Readable{
	public void read();
}

interface Writable{
	public void write();
}

class Book_bk implements Readable,Writable{
	public void read() {
		System.out.println("I am reading");
	}
	
	public void write() {
		System.out.println("i am writing");
	}
}
public class MultipleInheritence1 {

	public static void main(String[] args) {
		Book_bk book = new Book_bk();
		book.read();
		book.write();

	}

}
