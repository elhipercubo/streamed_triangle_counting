
public class Edge implements Comparable<Edge>{

	
	int a;
	int b;
	
	boolean real;
	
	public Edge(int a, int b){
		this.a = a;
		this.b = b;
		real = false;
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
		return "("+a + ", " + b + ") : " + real;
	}
	
	public void setReal(){
		real = true;
	}
	
	public boolean isReal(){
		return this.real;
	}
	
	@Override public int hashCode() {
		  return 31*a + 31*b;
		  }
		
	
	@Override public boolean equals(Object o){
		 if (o instanceof Edge){
			Edge e = (Edge)o;
			return (this.a==e.getA() && this.b==e.getB()) || (this.a==e.getB() && this.b==e.getA());	
		 }
		 else
			 return false;
	 }
	
	
	public int compareTo(Edge anotherEdge) throws ClassCastException {
		
		 if (!(anotherEdge instanceof Edge))
		      throw new ClassCastException("An edge object expected.");
		
		Edge e = (Edge)anotherEdge;
		if (this.a != e.a)
			return Double.compare(this.a, e.a);//this.a-e.a;
		else return Double.compare(this.b, e.b);//this.b-e.b;
	}

	
	

}
