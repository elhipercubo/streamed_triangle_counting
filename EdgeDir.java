
public class EdgeDir implements Comparable<EdgeDir>{

	
	int a;
	int b;
	
	
	
	public EdgeDir(int a, int b){
		this.a = a;
		this.b = b;
		
	}
	
	public int getA(){
		return a;
	}

	public int getB(){
		return b;
	}
	
	public void print(){
		System.out.println(this.toString());
	}
	
	public String toString(){
		return "("+a + ", " + b + ")";
	}
	
	
	@Override public int hashCode() {
		  return 31*a + 31*b;
		  }
		
	
	@Override public boolean equals(Object o){
		 if (o instanceof EdgeDir){
			EdgeDir e = (EdgeDir)o;
			return (this.a==e.getA() && this.b==e.getB());// || (this.a==e.getB() && this.b==e.getA());	
		 }
		 else
			 return false;
	 }
	
	
	public int compareTo(EdgeDir anotherEdge) throws ClassCastException {
		
		 if (!(anotherEdge instanceof EdgeDir))
		      throw new ClassCastException("An edge object expected.");
		
		EdgeDir e = (EdgeDir)anotherEdge;
		if (this.a != e.a)
			return Double.compare(this.a, e.a);//this.a-e.a;
		else return Double.compare(this.b, e.b);//this.b-e.b;
	}

	
	

}
