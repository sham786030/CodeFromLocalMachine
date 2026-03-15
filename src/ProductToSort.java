import java.util.Comparator;

public class ProductToSort  implements Comparable<ProductToSort>,Comparator<ProductToSort> {
	public String name;
	public int price;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	// make the this method to sort the product list based on price
	@Override
	public int compareTo(ProductToSort o) {
		// TODO Auto-generated method stub
		if(this.price>o.price)
			return 1;
		else if(this.price<o.price)
			return -1;
		else
			return 0;
	}
	
	
	//write compare method to sort the product list based on name and price
	@Override
	public int compare(ProductToSort o1, ProductToSort o2) {
		// TODO Auto-generated method stub
		if(o1.price>o2.price)
			return 1;
		else if(o1.price<o2.price)
			return -1;
		else
			return o1.name.compareTo(o2.name);
	}

}
