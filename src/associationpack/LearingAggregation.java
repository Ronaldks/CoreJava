package associationpack;

class Book{
	String title;
	int pages;
	
	Book(String title,int pages){
		this.title=title;
		this.pages=pages;
	}
	
	String displayInfo() {
		return this.title+"("+this.pages+")";
	}
}

class Library{
	String name;
	int year;
	Book[] books;
	
		Library(String name, int year, Book[] books) {
		this.name = name;
		this.year = year;
		this.books = books;
	}
		
		void displayInfo() {
			System.out.println("The "+this.year+ " "+this.name);
			System.out.println("The book in this library: ");
			for (Book x:books) {
				System.out.println(x.displayInfo());
			}
		}
	
	
}





public class LearingAggregation {

	public static void main(String[] args) {
		
		Book b1=new Book("The Choosen",230);
		Book b2=new  Book("Hello me",330);
		Book b3=new Book("Paradise",450);
		
		Book[] books= {b1,b2,b3};
		
//		for(Book x:books) {
//			System.out.println(x.displayInfo());
//		}
		
		Library l1=new Library("jyothi", 2026, books);
		l1.displayInfo();
		
	}

}
