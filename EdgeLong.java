
public class EdgeLong implements Comparable<EdgeLong>{

	
	long a;
	long b;
	
	boolean real;
	
	public EdgeLong(long a, long b){
		this.a = a;
		this.b = b;
		real = false;
	}
	
	public long getA(){
		return a;
	}

	public long getB(){
		return b;
	}
	
	public void print(){
		System.out.println(this.toString());
	}
	
	public String toString(){
		return "("+a + ", " + b + ")";
	}
	
	
	@Override public int hashCode() {
		
		return (int)(31*a + 17*b);
		  }
		
	
	@Override public boolean equals(Object o){
		 if (o instanceof EdgeLong){
			EdgeLong e = (EdgeLong)o;
			return (this.a==e.getA() && this.b==e.getB());// || (this.a==e.getB() && this.b==e.getA());	
		 }
		 else
			 return false;
	 }
	
	
	public int compareTo(EdgeLong anotherEdge) throws ClassCastException {
		
		 if (!(anotherEdge instanceof EdgeLong))
		      throw new ClassCastException("An edge object expected.");
		
		EdgeLong e = (EdgeLong)anotherEdge;
		if (this.a != e.a)
			return (int)this.a-(int)e.a;
		else return (int)this.b-(int)e.b;
	}


}
