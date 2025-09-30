package apple;

class book{
	Author a = new Author();
	String name;
	double price;
	int qtyStock;
	book()
	{
		name = "Java basics";
		price = 100.50;
		qtyStock=50;
	}
	void displays()
	{
		System.out.println("Book name     : "+name);
		System.out.println("Author        : "+a.name);
		System.out.println("Author email  : "+a.email);
		System.out.println("gender        : "+a.gender);
		System.out.println("Price         : "+price);
		System.out.println("quantity stock: "+qtyStock);
	}
}

	


