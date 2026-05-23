import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.*;


public class VCTriangleCounting {
	
	
static int randomFilesCurrentIdx = 0;
static File[] listOfRandomFiles;
static DataInputStream randomStream;
   
public static long getRndLong() throws Exception {
	Long l;
	
	Random gen = new Random();
	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length);

	while(randomFilesCurrentIdx <= listOfRandomFiles.length) {
	    try {
		if(null != (l = randomStream.readLong())) 
		    return Math.abs(l);
	    }
	    catch(Exception e) {
		
	    }
	    if(randomFilesCurrentIdx < listOfRandomFiles.length) 
	    	randomStream = new DataInputStream(new BufferedInputStream(new FileInputStream(listOfRandomFiles[randomFilesCurrentIdx])));
	    
	    randomFilesCurrentIdx++;
	    if (listOfRandomFiles.length == randomFilesCurrentIdx){
	        gen = new Random();
	    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length );
	    }
	}
	throw new Exception("No more randomness. Add more random files.");
    }
    
public static int getRndInt() throws Exception {
		Integer l;
		
		Random gen = new Random();
    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length);
		
		while(randomFilesCurrentIdx <= listOfRandomFiles.length) {
		    try {
			if(null != (l = randomStream.readInt())){//randomStream.readLong())) {
			    //Double d = Math.abs(1.0*l/Long.MAX_VALUE);
			    return Math.abs(l);//d;
			    
			}
		    }
		    catch(Exception e) {
			
		    }
		    if(randomFilesCurrentIdx < listOfRandomFiles.length) 
		    	randomStream = new DataInputStream(new BufferedInputStream(new FileInputStream(listOfRandomFiles[randomFilesCurrentIdx])));
		    
		    randomFilesCurrentIdx++;
		    if (listOfRandomFiles.length == randomFilesCurrentIdx){
		        gen = new Random();
		    	randomFilesCurrentIdx = gen.nextInt(listOfRandomFiles.length );
		    }
		}
		throw new Exception("No more randomness. Add more random files.");
		
	    }
	
public static long getRndLongInRange(long range) throws Exception{
	long rnd = getRndInt();//getRndLong();
	
	return rnd % range;
}
	

public static int getRndIntInRange(int range) throws Exception{
	int rnd = getRndInt();
	
	return rnd % range;
}
	
	
	
public static Hashtable<Integer, Neighbors> getDegrees(String fname, HashSet<Integer> cover) throws Exception{
	
	File file = new File(fname);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	Hashtable<Integer, Neighbors> degrees = new Hashtable<Integer, Neighbors>();
	
	
	Iterator<Integer> iter = cover.iterator();
	
	while (iter.hasNext())
		degrees.put(iter.next(), new Neighbors(0, 0));
	
	String line = "";
	StringTokenizer st;
  	
  	while ((line = bufRdr.readLine()) != null){
  		
  		
  		if (line.startsWith("#") )
      		continue;
      		
        	
		st = new StringTokenizer(line, "	");
			
		if (st.countTokens() != 2){
			System.out.println(line + " : " + st.countTokens());
		}
			
		int u1 = Integer.parseInt(st.nextToken());
		int u2 = Integer.parseInt(st.nextToken());
		
		if (degrees.containsKey(u1)){
			Neighbors nbrs = degrees.get(u1);
			if (degrees.containsKey(u2))  
				nbrs.incrCover();
			
			else nbrs.incrUncover();
			degrees.put(u1, nbrs);		
		}
  	}	
	
	bufRdr.close();
	return degrees;
}
	
public static long getTotalNrOfTwoPaths(String fname) throws Exception{
		
		File file = new File(fname);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
		long two_paths = 0;
		
		Hashtable<Integer, Integer> hsv = new Hashtable<Integer, Integer>();
		
		String line = "";
		StringTokenizer st;
      	
      	
      	while ((line = bufRdr.readLine()) != null){
      		
      		if (line.startsWith("#") )
	      		continue;
	      		       	
			st = new StringTokenizer(line, "	");
				
			if (st.countTokens() != 2){
				System.out.println(line + " : " + st.countTokens());
			}
				
			int u1 = Integer.parseInt(st.nextToken());
			
			int d = 0;
			
			if (hsv.containsKey(u1))
				d = hsv.get(u1);
			hsv.put(u1, d+1);
			
      	}
		
		bufRdr.close();
		
		
		Enumeration<Integer> en = hsv.keys();
		
		while (en.hasMoreElements()){
			
			int key = en.nextElement();
			int d = hsv.get(key);
			two_paths += d*(d-1)/2;
		}
		
		return two_paths;
	}




public static void writeToEdges(String input, String output) throws Exception{
	
	File file = new File(input);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	BufferedWriter bufWrt = new BufferedWriter(new FileWriter(output));
	
	String line = "";
	StringTokenizer st;
  	
  	while ((line = bufRdr.readLine()) != null){	
  		
  		if (line.startsWith("#") )
      		continue;
        	
		st = new StringTokenizer(line, " ");
		bufWrt.write(st.nextToken() +  "	" + st.nextToken());
		bufWrt.newLine();
		
  	}
  	
  	bufRdr.close();
  	bufWrt.close();
}
	

public static HashSet<Integer> getMatching(String fname) throws Exception{
	
	File file = new File(fname);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	HashSet<Integer> hsm = new HashSet<Integer>();
	
	String line = "";
	StringTokenizer st;
	
	int cnt = 0;
  	
  	while ((line = bufRdr.readLine()) != null){
  			
  		if (line.startsWith("#") )
      		continue;
  		
      	cnt++;		
		st = new StringTokenizer(line, "	");
			
		if (st.countTokens() != 2)
			st = new StringTokenizer(line, " ");
			
		int u1 = Integer.parseInt(st.nextToken());
		int u2 = Integer.parseInt(st.nextToken());
		
		if (!hsm.contains(u1) && !hsm.contains(u2)){
				hsm.add(u1);
				hsm.add(u2);
		}
  	}
	
	bufRdr.close();
	
	System.out.println("MM = " + hsm.size() + " : m = " + cnt/2.0);
	
	System.out.println("Matching fraction of whole graph \n" + (2.0*hsm.size())/cnt);
	
	return hsm;
}


public static Hashtable<Integer, Integer> getNrOfNeighbors(Hashtable<Integer, Double> degrees, double incr, int n){
	
	Hashtable<Integer, Integer> htd = new Hashtable<Integer, Integer>();
	
	if (n==2){
		
		Enumeration<Integer> en = degrees.keys();
		
		while (en.hasMoreElements()){
			int key = en.nextElement();
			double val = degrees.get(key);
			int c = (int)val;
			double u = val - c; 
			htd.put(key, (int)Math.round(u/incr));
		}
	}
	
	if (n==3){
		
		Enumeration<Integer> en = degrees.keys();
		
		while (en.hasMoreElements()){
			int key = en.nextElement();
			double val = degrees.get(key);
			int c = (int)val;
			
			htd.put(key, c);
		}
	}
	
	return htd;
}


public static long getNrOfTwoPaths(Hashtable<Integer, Neighbors> degrees, int n){
	
	long nr = 0;
	
	if (n==2){
		
		Enumeration<Integer> en = degrees.keys();
		
		while(en.hasMoreElements()){
			int key = en.nextElement();
			Neighbors nbrs = degrees.get(key);
			nr += nbrs.getCover()*nbrs.getUncover(); //getUncoverNbrs(val, incr);
		}
	}
	
	if (n==3){
		
		Enumeration<Integer> en = degrees.keys();
		
		while(en.hasMoreElements()){
			int key = en.nextElement();
			Neighbors nbrs = degrees.get(key);
			nr += (nbrs.getCover()*(nbrs.getCover()-1))/2;//(getCoverNbrs(val)*(getCoverNbrs(val)-1))/2;
		}
	}
	
	return nr;
	
}


public static ArrayList<TwoPathLong> getRealTwoPaths2(String fname, HashSet<Integer> cover, ArrayList<TwoPathLong> two_path_numbers) throws Exception{
	
	//the first edge is the implicit description (1, "5th neighbor of 1"), we then find
	//the 5th neighbor of 1 and store it, say it is 12. we consider neighbors in the cover
	Hashtable<EdgeLong, Integer> hte_cover = new Hashtable<EdgeLong, Integer>();
	Hashtable<EdgeLong, Integer> hte_uncover = new Hashtable<EdgeLong, Integer>();
		
	for (TwoPathLong tp : two_path_numbers){
		hte_cover.put(tp.getE1(), 0);
		hte_uncover.put(tp.getE2(), 0);
		}
	
	//the centers of the 2-paths together with the number of their neighbors
	Hashtable<Long, Pair> centers = new Hashtable<Long, Pair>();
		
	for (TwoPathLong tp : two_path_numbers){
		centers.put(tp.getCenter(), new Pair());
		}
	
	File file = new File(fname);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	String line = "";
	StringTokenizer st;
  	
	//find the real edges part the sampled 2-paths
  	while ((line = bufRdr.readLine()) != null){
  			
  		if (line.startsWith("#") )
      		continue;	
        	
		st = new StringTokenizer(line, "	");
			
		if (st.countTokens() != 2){
			System.out.println(line + " : " + st.countTokens());
		}
			
		long u1 = Integer.parseInt(st.nextToken());
		long u2 = Integer.parseInt(st.nextToken());
		
		if (centers.containsKey(u1)){
			Pair p = centers.get(u1);
			if (cover.contains((int)u2))
				p.incrC();
			
			else p.incrU();
			
			centers.put(u1, p);
			
			EdgeLong key_cover = new EdgeLong(u1, (long)p.getC());
			if (cover.contains((int)u2) && hte_cover.containsKey(key_cover))
				hte_cover.put(key_cover,  (int)u2);
			
			EdgeLong key_uncover = new EdgeLong(u1, (long)p.getU());
			if (!cover.contains((int)u2) && hte_uncover.containsKey(key_uncover))
				hte_uncover.put(key_uncover,  (int)u2);	
		}
  	}
  	
  	bufRdr.close();
  	
  	ArrayList<TwoPathLong> altp = new ArrayList<TwoPathLong>();
  	
  	//update the implicit 2-paths to real 2-paths
  	for (TwoPathLong tp : two_path_numbers){
  		EdgeLong e1 = tp.getE1();
  		EdgeLong e2 = tp.getE2();
  		
  		tp.setU1(hte_cover.get(e1));
  		tp.setU2(hte_uncover.get(e2));
  		
  		altp.add(tp);
  	}
	
	return altp;
}

public static ArrayList<TwoPathLong> getRealTwoPaths3(String fname, HashSet<Integer> cover, ArrayList<TwoPathLong> two_path_numbers) throws Exception{
	
	//the first edge is the implicit description (1, "5th neighbor of 1"), we then find
	//the 5th neighbor of 1 and store it, say it is 12. we consider only endpoints in the cover
	Hashtable<EdgeLong, Integer> hte = new Hashtable<EdgeLong, Integer>();
	
	for (TwoPathLong tp : two_path_numbers){
		hte.put(tp.getE1(), 0);
		hte.put(tp.getE2(), 0);
	}
	
	//the centers of the 2-paths together with the number of their neighbors
	Hashtable<Integer, Integer> centers = new Hashtable<Integer, Integer>();
	
	for (TwoPathLong tp : two_path_numbers){
		centers.put((int)tp.getCenter(), -1);
	}
	
	File file = new File(fname);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	
	String line = "";
	StringTokenizer st;
  	
  	
	//find the real edges part the sampled 2-paths
  	while ((line = bufRdr.readLine()) != null){
  		
  		if (line.startsWith("#") )
      		continue;	
        	
		st = new StringTokenizer(line, "	");
			
		if (st.countTokens() != 2){
			System.out.println(line + " : " + st.countTokens());
		}
			
		int u1 = Integer.parseInt(st.nextToken());
		int u2 = Integer.parseInt(st.nextToken());
		
		if (centers.containsKey(u1)){
			if (cover.contains(u2)){
				int ep = centers.get(u1);
				ep++;
				centers.put(u1, ep);
			
				EdgeLong key = new EdgeLong(u1, ep);
				if (hte.containsKey(key))
					hte.put(key,  u2);
			}
		}
  	}
  	
  	bufRdr.close();
  	
  	ArrayList<TwoPathLong> altp = new ArrayList<TwoPathLong>();
  	
  	//update the implicit 2-paths to real 2-paths
  	for (TwoPathLong tp : two_path_numbers){
  		EdgeLong e1 = tp.getE1();
  		EdgeLong e2 = tp.getE2();
  		
  		tp.setU1(hte.get(e1));
  		tp.setU2(hte.get(e2));
  		
  		altp.add(tp);
  	}
	return altp;
}

public static int countTriangles(String fname, ArrayList<TwoPathLong> altp) throws Exception{
	
	int T3 = 0;
	
	Hashtable<EdgeLong, Integer> missing = new Hashtable<EdgeLong, Integer>();
	
	for (TwoPathLong tp : altp){
		EdgeLong key = new EdgeLong(tp.getU1(), tp.getU2());
		if (missing.containsKey(key)){
			int val = missing.get(key);
			missing.put(key, val+1);
		}
		else missing.put(key, 1);
	}
	
	File file = new File(fname);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	String line = "";
	StringTokenizer st;
  	
	//find the real edges part the sampled 2-paths
  	while ((line = bufRdr.readLine()) != null){
  		
  		if (line.startsWith("#") )
      		continue;
        	
		st = new StringTokenizer(line, "	");
			
		if (st.countTokens() != 2)
			System.out.println(line + " : " + st.countTokens());
			
		int u1 = Integer.parseInt(st.nextToken());
		int u2 = Integer.parseInt(st.nextToken());
		EdgeLong key = new EdgeLong(u1, u2);
		
		if (missing.containsKey(key))
			T3 += missing.get(key);
  		}
  	
  	bufRdr.close();	
	
	return T3;
}

public static ArrayList<TwoPathLong> getRndTwoPathNumbers(Hashtable<Integer, Neighbors> degrees, int K, long range, int n) throws Exception{
	
	ArrayList<TwoPathLong> rnds = new ArrayList<TwoPathLong>();
	
	ArrayList<Long> vertices = new ArrayList<Long>();
	ArrayList<Long> dgrs2 = new ArrayList<Long>();
	ArrayList<Long> dgrs3 = new ArrayList<Long>();
	
	long sum2 = 0;
	long sum3 = 0;
	
	Enumeration<Integer> en = degrees.keys();
	
	while (en.hasMoreElements()){
		int v = en.nextElement();
		
		vertices.add((long)v);
		Neighbors nbrs = degrees.get(v);
		
	
		sum2 += nbrs.getUncover()*nbrs.getCover();
		dgrs2.add(sum2);
		
		sum3 += (nbrs.getCover()*(nbrs.getCover() -1))/2;
		if (nbrs.getCover()*(nbrs.getCover() -1) < 0){
			System.out.println("Less than 0 " + nbrs.getCover() + " * " + (nbrs.getCover() -1) + " = " + nbrs.getCover()*(nbrs.getCover() -1));
		}
		dgrs3.add(sum3);		
	}
	
	for (int i=0; i<K; i++)
		rnds.add(getTwoPathNrBinarySearch(vertices,  dgrs2, dgrs3, getRndLongInRange(range), n));
	return rnds;
}


public static TwoPathLong getTwoPathNrBinarySearch(ArrayList<Long> vertices, ArrayList<Long> dgrs2, ArrayList<Long> dgrs3, long number, int n){
	
	TwoPathLong tp = new TwoPathLong(-1,-1,-1);
	
	if (n==2){
		
		int ind = Collections.binarySearch(dgrs2, number);	
		
		if (ind < 0)
			ind = (-1)*ind -1;
		else{
			ind++;
		    while (dgrs2.get(ind)-dgrs2.get(ind-1) == 0)
		    	ind++;
			}
		
		long du = dgrs2.get(ind);
		long dc = dgrs3.get(ind);
		
		
		
		if (ind > 0){
			number -= dgrs2.get(ind - 1);
			du -= dgrs2.get(ind - 1);
			dc -= dgrs3.get(ind - 1);
		}
		
		
		
		dc = (1 + (int)Math.round(Math.sqrt(1+8*dc)))/2;
		du = du/dc;
		
		long i = number/du;
		long j = number - i*du;
		tp = new TwoPathLong(i, vertices.get(ind), j);
	}
	
	if (n==3){
		
		int ind = Collections.binarySearch(dgrs3, number);
		
		if (ind < 0)
			ind = (-1)*ind -1;
		else{
			ind++;
		    while (dgrs3.get(ind)-dgrs3.get(ind-1) == 0)
		    	ind++;
		}
		
		if (ind > 0)
			number -= dgrs3.get(ind - 1);
		
		long dc = dgrs3.get(ind);
		if (ind > 0)
			dc -= dgrs3.get(ind - 1);
		
		dc = (1 + (int)Math.round(Math.sqrt(1+8*dc)))/2;
		
		long i = dc - (int)Math.ceil( (1.0 + Math.sqrt(1.0 + 4.0*(dc*dc - dc - 2*number) ))/2.0 );
		long j =  number - i*dc + i*(i+1)/2 + i + 1;
		tp = new TwoPathLong(i, vertices.get(ind), j);
	}
	
	return tp;
}

public static void printDegrees(Hashtable<Integer, Double> degrees, double incr){
	
	Enumeration<Integer> en = degrees.keys();
	
	while (en.hasMoreElements()){
		int key = en.nextElement();
		double val = degrees.get(key);
		int c = (int)val;
		double u = val - c; 
		System.out.println(key + " : " + c + " -- " + (int)Math.round(u/incr));
	}
}

	
	public static void main(String[] args){
		
		try{
			
			String[] paths = {"C:/Users/probook/Dropbox/Graphs/", "C:/Users/konk/Dropbox/Graphs/", "C:/"};
			String[] random_paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konk/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
			String[] graphs = 
				{"com-youtube", "www", "DBLP", "WikiTalk", "Oregon", "Email-EuAll", "web-Stanford", "soc-Epinions1", "com-lj", "CondMat",
					"as-caida20071105", "youtube", "com-orkut", "Amazon0601", "p2p-Gnutella31",
					"Enron", "CondMat", "Cit-HepPh",  "web-Google", "web-BerkStan", "CondMat", "Oregon_undirected", "Cit-HepPh",
					"CA-HepTh", "CA-AstroPh", "roadNet-CA", "roadNet-PA", "amazon_undirected", "CondMat", "MovieActorSorted1000_undirected", 
					"web-Stanford_undirected", "Wiki-Vote", "as-skitter", "Brightkite_edges", "p2p-Gnutella31", "Amazon0312",
				    "Email-EuAll", "soc-sign-Slashdot081106", "roadNet-TX", 
					"web-NotreDame", "p2p-Gnutella25", "com-lj.ungraph", "com-youtube.ungraph_2undir", "twitter", 
					"flixster", "flickrEdges", "cit-Patents",  "accidents_graph",
					"kosarak_graph", "twitter_rv.net", "test"};

			byte location = 0;
			
			File folder = new File(random_paths[location]);
			listOfRandomFiles = folder.listFiles();
			
			byte graph = 3;
			
			System.out.println(graphs[graph]);
			
			long t0 = System.currentTimeMillis();
		    
			String fname = paths[location] + graphs[graph] + "_undir.txt";
			
			//1st pass
			HashSet<Integer> cover = getMatching(fname);
			
			
			//2nd pass
			Hashtable<Integer, Neighbors> degrees = getDegrees(fname, cover);
			
			int K = 40000;
			long range2 = getNrOfTwoPaths(degrees, 2);
			long range3 = getNrOfTwoPaths(degrees, 3);
			System.out.println("2-paths C2 = " + range2/1000);
			System.out.println("2-paths C3 = " + range3/1000);	
			
			System.out.println("Total number of 2-paths " + getTotalNrOfTwoPaths(fname)/1000);
			
			//System.exit(0);
			
			int runs = 1;
			
			long exact = 2024;//3986507;//3056386;//9203519;//1624481;//36365;//19894;//267313;//633319568;
			
			double are = 0.0;
			
			double max = 0.0;
			
			double variance = 0.0;
			
			for (int i = 0; i < runs; i++){
			 
				System.out.println("run " + i);
				
				ArrayList<TwoPathLong> rnd_two_paths2 =  getRndTwoPathNumbers(degrees, K, range2, 2);
				ArrayList<TwoPathLong> rnd_two_paths3 =  getRndTwoPathNumbers(degrees, K, range3, 3);
				
				//3rd pass
				ArrayList<TwoPathLong> real_two_paths2 = getRealTwoPaths2(fname, cover, rnd_two_paths2);
				ArrayList<TwoPathLong> real_two_paths3 = getRealTwoPaths3(fname, cover, rnd_two_paths3);
				
				
				//4th pass
				double T3C2 = 1.0*countTriangles(fname, real_two_paths2)/K;//0.5*range2*countTriangles(fname, real_two_paths2)/K;//1.0*countTriangles(fname, real_two_paths2)/K;//0.5*range2*countTriangles(fname, real_two_paths2)/K;
				//double T3C3 = 1.0*countTriangles(fname, real_two_paths3)/K;//0.333*range3*countTriangles(fname, real_two_paths3)/K;//1.0*countTriangles(fname, real_two_paths3)/K;//0.333*range3*countTriangles(fname, real_two_paths3)/K;
				
				//System.out.println(T3C2 + " : " + T3C3);
				
				
				/*
				
				double triangles = T3C2 + T3C3;
				
				if (max < Math.abs(triangles - exact)/triangles)
					max = Math.abs(triangles - exact)/triangles;
				
				are += Math.abs(triangles - exact)/triangles;
				
				variance += Math.pow(triangles - exact, 2);
				
				//System.out.println("T3 C,2 = " + T3C2);
				//System.out.println("T3 C,3 = " + T3C3);
				//System.out.println("T3 = " + (T3C2 + T3C3));
				
				System.out.println("are = " + are/(i+1) + " max = " + max);
				*/
			
			}
			
			//System.out.println((int)(10000*are/runs)/10000.0 + " & " + (int)(10000*max)/10000.0 + " & " + (int)(10000*Math.sqrt(variance/runs)/exact)/10000.0);
			
			long t1 = System.currentTimeMillis();
		    System.out.println("End algorithm");
			double elapsedTimeSeconds = (t1 - t0)/1000.0;
			System.out.println("Time in seconds = " + elapsedTimeSeconds + " s");
					
		} catch(Exception ex){ex.printStackTrace();}
	}
}