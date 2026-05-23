
public class Neighbors {
	
	private long cover;
	private long uncover;
	
	public Neighbors(long c, long u){
		this.cover = c;
		this.uncover = u;
	}
	
	public void incrCover(){
		cover++;
	}
	
	public void incrUncover(){
		uncover++;
	}

	public long getCover(){
		return cover;
	}
	
	public long getUncover(){
		return uncover;
	}
}
