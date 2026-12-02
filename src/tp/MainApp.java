package tp;


	
		public class MainApp {
			 public static void main ( String [] args ) {
			
			 // A. Create book1 and fill it via SETTERS
			 Book book1 = new Book () ;
			 book1 . setTitle (" Clean Code ") ;
			 book1 . setAuthor (" Robert C. Martin ") ;
			 book1 . setPrice (3200.0) ;
			 book1 . setYear(2030);
			 
			
			 // B. Create book2 and fill it via SETTERS
			 Book book2 = new Book () ;
			 book2 . setTitle (" Effective Java ") ;
			 book2 . setAuthor (" Joshua Bloch ") ;
			 book2 . setPrice (3999.0) ;
			 book2 . setYear(2000);
			 
			 
			 Book book3=new Book();
			 book3 . setTitle (" oumnia ") ;
			 book3 . setAuthor (" historia ") ;
			 book3 . setPrice (6800.0) ;
			 book3.setYear(2026);
		
		// C. Display both
		 System . out . println (" === Book 1 === ") ;
		book1 . displayInfo () ;
		
		
		 System . out . println (" === Book 2 === ") ;
		 book2 . displayInfo () ;
		 
		 
		
		 // D. READ a value via GETTER
		 System . out . println (" Book 1 price is: " + book1 . getPrice () + " DA") ;
		
		
		 // E. MODIFY a value via SETTER
		 book1 . setPrice (2900.0) ;
		 System . out . println (" === Book 1 after price update === ") ;
		 book1.displayInfo ();
		 
		 System . out . println (" === Book 3 === ") ;
			book3 . displayInfo () ;
			
			book2 . setPrice (3999.0) ;
			 System . out . println (" === Book 2 after price update === ") ;
			 book2.displayInfo ();
		
		 // F. Try to access a private field directly ( UNCOMMENT TO SEE
		
		 // book1 . price = -5.0; // Compile error : price has private
			// book1 . price = -5.0; // Compile error : price has private
		 
		 }
		 }

