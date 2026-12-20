package Vector.com;

import java.util.Collections;
import java.util.Vector;

public class CustomObject 
{

	public static void main(String[] args) 
	{
		
		Vector<Product01> listofProduct = new Vector<>();
		listofProduct.add(new Product01(33,"ravi",45000D));
		listofProduct.add(new Product01(44,"Avi", 23000D));
		listofProduct.add(new Product01(11,"Shree",56000D));
		listofProduct.add(new Product01(88,"shiv", 78000D));
		
		System.out.println("Original Data :");
		
		for(Product01 p1 : listofProduct)
		{
			System.out.println(p1);
		}
		
//		Collections.sort(listofProduct);
		
		System.out.println("Sort Product Object Based On the price ");
		
		for(Product01 p2 : listofProduct)
		{
			System.out.println(p2);
		}	
	}

}

record Product01(Integer id,String name,Double price)
{
	public int compareTo(Product01 p2)
	{
		return Double.compare(this.price(),p2.price());
		
	}
	
}
