package Vector.com;

import java.util.Vector;

public class SortCustomObjet 
{

	public static void main(String[] args) 
	{
		
		
		Product1 p1 = new Product1(107,"Rani",8000D);
		Product1 p2 = new Product1(107,"Avi",3500D);
		Product1 p3 = new Product1(103,"shekhar",2800D);
		Product1 p4 = new Product1(101,"Vedant",1200D);
		
		
		Vector<Product1> pro = new Vector<>();
		
		pro.add(p1);
		pro.add(p2);
		pro.add(p3);
		pro.add(p4);
		
		System.out.println("Original Data :");
		pro.forEach(IO::print);
		
		System.out.println("Asending order");
		System.out.println("========================================================================");
		System.out.println("Sorting Based on id :");
		pro.sort((s1,s2)->s1.id().compareTo(s2.id()));
		pro.forEach(IO::print);
		
		System.out.println("========================================================================");
		System.out.println("Sorting Based on Name :");
		
		
		
		

		
		
		
		
		
		
	}

}

record Product1(Integer id,String name,Double price)
{
	
}