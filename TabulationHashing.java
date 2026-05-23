import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Random;


public class TabulationHashing {
	
	static int randomFilesCurrentIdx = 0;
    static File[] listOfRandomFiles;
    static DataInputStream randomStream;
    static int shift;
	static int[][] rndMatrix;
    
    
    public static int getRndInt() throws Exception {
		Integer l;
		
		Random gen = new Random();
    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length);
		//try{
		while(randomFilesCurrentIdx <= listOfRandomFiles.length) {
		    try {
			if(null != (l = randomStream.readInt())){//randomStream.readLong())) {
			    //Double d = Math.abs(1.0*l/Long.MAX_VALUE);
			    return Math.abs(l);//d;
			    
			}
		    }
		    catch(Exception e) {
			
		    }
		    if(randomFilesCurrentIdx < listOfRandomFiles.length) {
			randomStream = new DataInputStream(new BufferedInputStream(new FileInputStream(listOfRandomFiles[randomFilesCurrentIdx])));
		    }
		    randomFilesCurrentIdx++;
		    if (listOfRandomFiles.length == randomFilesCurrentIdx){
		        gen = new Random();
		    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length );
		    }
		}
		throw new Exception("No more randomness. Add more random files.");
		//} catch(Exception ex) {
		 //   System.out.println("hvanahme go");	
		  //  return 0;
	    
	    }
    
    public static double getRndDouble() throws Exception {
		Long l;
		
		Random gen = new Random();
    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length);
		//try{
		while(randomFilesCurrentIdx <= listOfRandomFiles.length) {
		    try {
			if(null != (l = randomStream.readLong())) {
			    Double d = Math.abs(1.0*l/Long.MAX_VALUE);
			    return d;
			    
			}
		    }
		    catch(Exception e) {
			
		    }
		    if(randomFilesCurrentIdx < listOfRandomFiles.length) {
			randomStream = new DataInputStream(new BufferedInputStream(new FileInputStream(listOfRandomFiles[randomFilesCurrentIdx])));
		    }
		    randomFilesCurrentIdx++;
		    if (listOfRandomFiles.length == randomFilesCurrentIdx){
		        gen = new Random();
		    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length );
		    }
		}
		throw new Exception("No more randomness. Add more random files.");
		//} catch(Exception ex) {
		 //   System.out.println("hvanahme go");	
		  //  return 0;
	    
	    }
	
	public static int[] createTable(int size) throws Exception{
		
		//int size = (int)Math.pow(2, bits);
		
		int[] randomTable = new int[size];
		
		for (int i =0; i<randomTable.length; i++)
			randomTable[i] = getRndInt();
		
		return randomTable;
		
	}
	
	public static int[][] createRandomMatrix(int rows, int columns) throws Exception{
		
		int[][] rndMatrix = new int[rows][columns];
		
		for (int i = 0; i<rows; i++)
			for(int j = 0; j<columns; j++)
				rndMatrix[i][j] = getRndInt();
		
		return rndMatrix;
	}
	
	public static boolean sign(int v, int shift, int[][] rndMatrix){
		
		int mask = (int)Math.pow(2, shift)-1;
		
		int hash = 0;
		
		int i = 0;
		
		while (v > 0){
			int h = v & mask; 
			v = v >> shift;
			hash = hash^rndMatrix[i][h];
			i++;
		}
		
		return hash > Integer.MAX_VALUE/2;
	}
	
	public static int hashValue(int v, int shift, int[][] rndMatrix){
		
		int mask = (int)Math.pow(2, shift)-1;
		
		int hash = 0;
		
		int i = 0;
		
		while (v > 0){
			int h = v & mask; 
			v = v >> shift;
			hash = hash^rndMatrix[i][h];
			i++;
		}
		
		return hash;
	}
	
	public static int getColor(int u, int shift, int colors, int[][] rndMatrix){
		
		return (int)(colors*(double)hashValue(u, shift, rndMatrix)/Integer.MAX_VALUE);
	}
	
	public static boolean sameColor(int u, int v, int shift, int colors, int[][] rndMatrix){
		
		int c_u = (int)(colors*((double)hashValue(u, shift, rndMatrix)/Integer.MAX_VALUE));
		int c_v = (int)(colors*((double)hashValue(v, shift, rndMatrix)/Integer.MAX_VALUE));
		
		//System.out.println(c_u + " : " + c_v);

		return c_u==c_v;
	}
	
	
	public static boolean sameColorBuiltIn(int u, int v, int colors){
		
		int c_u = (int)(colors*((double)hashValue(u, shift, rndMatrix)/Integer.MAX_VALUE));
		int c_v = (int)(colors*((double)hashValue(v, shift, rndMatrix)/Integer.MAX_VALUE));
		
		//System.out.println(c_u + " : " + c_v);

		return c_u==c_v;
	}
	
	public static int getSigns(int samples, int shift, int[][] rndMatrix) throws Exception{
      
      	
      	int counts = 0;
      	
      	for (int i = 0; i<samples; i++)
      		if(sign(i, shift, rndMatrix))
      			counts++;
		
      	return counts;
		
	}
	
	public static int hashValueBuiltIn(int v){
		
		int mask = (int)Math.pow(2, shift)-1;
		
		int hash = 0;
		
		int i = 0;
		
		//int max = Integer.MAX_VALUE;
		
		while (v > 0){
			int h = v & mask; 
			v = v >> shift;
			//max = max >> shift;
			hash = hash^rndMatrix[i][h];
			i++;
		}
		
		return hash;
	}

	
	public static double[] getStatistics(int samples, int shift, int colors, int[][] rndMatrix) throws Exception{
      
      	
      	int[] counts = new int[colors];
      	
      	for (int i = 0; i<samples; i++)
      		counts[TabulationHashing.getColor(i, shift, colors, rndMatrix)]++;
    	
      	double[] ratios = new double[colors];
      	
      	for (int i =0; i<colors; i++)
      		ratios[i] = (double)counts[i]/samples;
      	
      	return ratios;
		
	}
	
	
	public static void setRandomFiles(File folder, int s) throws Exception{
		listOfRandomFiles = folder.listFiles();
		
		setShift(s);
		setRandomMatrix(); 
	}
	
	
	public static void setShift(int b){
		shift = b;
	
	}

	public static void setRandomMatrix() throws Exception{
		
		int rows = shift;
		int columns = (int)Math.pow(2, shift);
		
		rndMatrix = new int[rows][columns];
		
		for (int i = 0; i<rows; i++)
			for(int j = 0; j<columns; j++)
				rndMatrix[i][j] = getRndInt();
	
	}
	
	
	public static void main(String[] args){
		
		try{
		
			
		String[] paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konsta/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
		File folder = new File(paths[0]);   //C:\Users\probook\Dropbox\Eclipse\workspace\Estimate
		listOfRandomFiles = folder.listFiles();
		
		int bits = 16;
		
		int rows = bits;
		
		int columns = (int)Math.pow(2, bits);

		//int colors = 10;
		
		int[][] rndMatrix = createRandomMatrix(rows, columns);
		
		System.out.println(getSigns(100000, bits, rndMatrix));
		
		/*
		double[] ratios = getStatistics(10000,  bits, colors, rndMatrix);
				
		for (int i = 0; i < colors; i++)
			System.out.println(i + " : " + ratios[i]);;
		
		
		int cnt = 0;
		
		for (int i = 1; i<= 10000; i++){
			double d = (double)hashValue(i, bits, rndMatrix)/Integer.MAX_VALUE;
			if (d <= 0.5)
				cnt++;
		}
		
		System.out.print(cnt);
		*/
		
		//System.out.print(sameColor(1, 12, bits, 1, rndMatrix));
			//System.out.println("i = " + i + " : " + (double)hashValue(i, bits, rndMatrix)/Integer.MAX_VALUE);
		
		} catch(Exception ex){ex.printStackTrace();}
	}


	
}
