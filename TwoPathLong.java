
public class TwoPathLong {

	


	
	long center;
	long u1;
	long u2;
	
	
	
	public TwoPathLong(long u1, long c, long u2){
		this.u1 = u1;
		this.center = c;
		this.u2 = u2;
		
	}
	
	public void setU1(long u1){
		this.u1 = u1;
	}
	
	public void setU2(long u2){
		this.u2 = u2;
	}
	
	public long getU1(){
		return this.u1;
	}
	
	public long getU2(){
		return this.u2;
	}
	
	

	public EdgeLong getE1(){
		return new EdgeLong(center, u1);
	}

	public EdgeLong getE2(){
		return new EdgeLong(center, u2);
	}
	
	public long getCenter(){
		return center;
	}
	
	public String toString(){
		return "(" + u1 + ", " + center + ", " + u2 + ")";
	}
	
	public void print(){
		System.out.println(this.toString());
	}
}

	

