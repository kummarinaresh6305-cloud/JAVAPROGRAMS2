package oops;
class product{
	//attributes
	int pid;
	String name;
    int price;
	//Constructed
	product(){
		System.out.println(">> product object constructed");
	}
	void setpid(int pid) {
		this.pid=pid;
	}
	int getpid() {
		return pid;
	}
	//method
	void setprojectdetails(int pid,String name,int price){
		this.pid=pid;
		this.name=name;
		this.price=price;
	}
	void display() {
		System.out.println("-----"+pid+"-----");
		System.out.println("name\t"+name);
		System.out.println("price\t"+price);
	}
}
class mobile extends product{
	String os;
	int ram;
	int sdcardsize;
	mobile(){
		System.out.println("mobile object constructed");
	}
	void setprojectdetails(int pid,String name,int price,String os,int ram,int sdcardsize){
		this.pid=pid;
		this.name=name;
		this.price=price;
		this.os=os;
		this.ram=ram;
		this.sdcardsize=sdcardsize;
	}
	void display() {
		System.out.println("-----"+pid+"-----");
		System.out.println("name\t"+name);
		System.out.println("price\t"+price);
		System.out.println("-----"+os+"-----");
		System.out.println("ram\t"+ram);
		System.out.println("sdcardsize\t"+sdcardsize);	
	}

}
public class inhritence {

	public static void main(String[] args) {
		product p = new product();
		System.out.println("product: "+p);
		p.setprojectdetails(1,"hghf",34);
		p.display();
		product p1 = new product();
		p1.name="pyton";
		p1.price=20;
	    p1.display();
	    p1.setpid(200);
		p1.getpid();
		 p1.display();
		mobile m = new mobile();
		m.setprojectdetails(12, "hgjfhf", 100);
		m.display();
		m.setprojectdetails(12, "hgjfhf", 100,"android", 34, 30);
		m.display();
	}

}
