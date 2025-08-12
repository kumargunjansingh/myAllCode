package Method_Overriding;

public class encap {
private int id;

public int getID() {
	return id;
}
public void setId(int id) {
	this.id=id;
}


encap(int id){
	this.id=id;
}
public static void main(String[] args) {
	encap a=new encap(12);
	System.out.println(a.id);
}
}
