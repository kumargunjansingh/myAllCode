package Collection_Framework;
import java.util.*;

public class PriceComparator implements Comparator<TextBook_Comparator> {

	@Override
	public int compare(TextBook_Comparator o1, TextBook_Comparator o2) {
		
		return Double.compare(o1.price, o2.price);   
	}

}
