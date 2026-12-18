package Vector.com;

import java.util.Vector;

public class UpdatingOrmodification 
{

	public static void main(String[] args) 
	{
		Product p1 = new Product(101,"raj",45000D);
		Product p2 = new Product(103,"Avi",12000D);
		Product p3 = new Product(105,"Tilak",95000D);
		
		Vector<Product> pro = new Vector<>();
		pro.add(p1);
		pro.add(p2);
		pro.add(p3);	
		System.out.println("Original List");
		
		System.out.println(pro);
		
		Integer id = Integer.valueOf(IO.readln("Enter the Employee id to delete :"));
		
		
		
		
		for(Product product : pro )
		{
			if(product.id().equals(id))
			{
				pro.remove(product);
				break;
				
			}
		}
		
		System.out.println(pro);
		
		
		System.out.println(pro);
		System.out.println("After Sorting Element ");
		
		pro.sort((s1,s2) -> s1.id().compareTo(s2.id()));
		
		System.out.println(pro);

	}

}

record Product(Integer id,String name,Double price)
{
	
}