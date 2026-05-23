
public class Pair {
	
	int c;
	int u;
	
	public Pair(){
		 this.c = -1;
		 this.u = -1;
	}
	
	public void incrC(){
		c++;
	}
	
	public void incrU(){
		u++;
	}
	
	public int getC(){
		return this.c;
	}
	
	public int getU(){
		return this.u;
	}
	
	public void print(){
		System.out.println("cover " + c + ", uncover = " + u);
	}


}
