import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductToSortService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	List<ProductToSort> productList=new ArrayList<ProductToSort>();
		
		ProductToSort product1=new ProductToSort();
		product1.setName("A");
		product1.setPrice(20);
		
		ProductToSort product2=new ProductToSort();
		product2.setName("B");
		product2.setPrice(10);
		
		ProductToSort product3=new ProductToSort();
		product3.setName("C");
		product3.setPrice(30);
		
		productList.add(product1);
		productList.add(product2);
		productList.add(product3);
		
		Collections.sort(productList);
		productList.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));
		//Sorting the product list based on price
		
		List<ProductToSortUsingComparator> productList1=new ArrayList<ProductToSortUsingComparator>();
		ProductToSortUsingComparator product4=new ProductToSortUsingComparator();
		product4.setName("A");
		product4.setPrice(20);
		ProductToSortUsingComparator product5=new ProductToSortUsingComparator();
		product5.setName("B");		
		product5.setPrice(10);
		ProductToSortUsingComparator product6=new ProductToSortUsingComparator();
		product6.setName("C");
		product6.setPrice(30);
		productList1.add(product4);
		productList1.add(product5);
		productList1.add(product6);
		//Sorting the product list based on price and name
		Collections.sort(productList1, new ProductToSortUsingComparator());
		productList1.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));
		
		
	}

}
