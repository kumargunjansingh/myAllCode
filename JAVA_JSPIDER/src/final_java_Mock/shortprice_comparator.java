package final_java_Mock;

import java.util.Comparator;

public class shortprice_comparator implements Comparator<car1>{

	@Override
	public int compare(car1 o1, car1 o2) {
		
		return o1.price-o2.price;
	}

}
