package Collection_Framework;
import java.util.Comparator;

public class titleComparator implements Comparator<TextBook_Comparator> {

	@Override
	public int compare(TextBook_Comparator o1, TextBook_Comparator o2) {
		
		return o1.title.compareTo(o2.title);
	}

}

  

