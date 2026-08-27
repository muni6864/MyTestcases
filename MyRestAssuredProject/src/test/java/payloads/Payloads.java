package payloads;
import pojo.Products;
import java.util.Random;

import com.github.javafaker.Faker;

public class Payloads {
	
	private static final Faker faker=new Faker();
	private static final String categories[]= {"electronics", "furniture", "clothing", "books", "beauty"};
	Random random=new Random();

	//Product
	Products productPayload() {

	String name=faker.commerce().productName();
	double price= Double.parseDouble(faker.commerce().price());
	String description=faker.lorem().sentence();
	String imageUrl="https://i.pravatar.cc/100";
	String category=categories[random.nextInt(categories.length)];
	
	return new Products(name, price, description, imageUrl, category);
	}

}
