import java.util.Comparator;

public class ProductToSortUsingComparator implements Comparator<ProductToSortUsingComparator> {
	public String name;
	public int price;
	//	getter and setter methods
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
	// make the this method to sort the product list based on price and name
	@Override
	public int compare(ProductToSortUsingComparator o1, ProductToSortUsingComparator o2) {
		// TODO Auto-generated method stub
		if(o1.price>o2.price)
			return 1;
		else if(o1.price<o2.price)
			return -1;
		else
			return o1.name.compareTo(o2.name);
	}

	
	

}
