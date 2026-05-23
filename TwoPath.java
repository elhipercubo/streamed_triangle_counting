
public class TwoPath {
	
	int center;
	int u1;
	int u2;
	
	
	
	public TwoPath(int u1, int c, int u2){
		this.u1 = u1;
		this.center = c;
		this.u2 = u2;
		
	}
	
	public void setU1(int u1){
		this.u1 = u1;
	}
	
	public void setU2(int u2){
		this.u2 = u2;
	}
	
	public int getU1(){
		return this.u1;
	}
	
	public int getU2(){
		return this.u2;
	}
	
	
	public Edge getE1(){
		return new Edge(center, u1);
	}

	public Edge getE2(){
		return new Edge(center, u2);
	}
	
	public Edge getEndpoints(){
		
		if (u1 < u2)
			return new Edge(u1, u2);
		else 
			return new Edge(u2, u1);
	}
	
	public int getCenter(){
		return center;
	}
	
	public String toString(){
		return "(" + u1 + ", " + center + ", " + u2 + ")";
	}
	
	public void print(){
		System.out.println(this.toString());
	}
}
