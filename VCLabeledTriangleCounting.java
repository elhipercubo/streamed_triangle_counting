import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
//import java.io.BufferedWriter;
//import java.io.FileWriter;
import java.util.*;


public class VCLabeledTriangleCounting {
	
	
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

public static void setRndPaths(File folder){
	
	randomFilesCurrentIdx = 0;
	listOfRandomFiles = folder.listFiles();
}
	
public static long getNrOfTwoPaths(String filename, int n) throws Exception{
	
	long sum = 0;
	
	File file = new File(filename);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	String line = "";
	StringTokenizer st;
	
	
	while ((line = bufRdr.readLine()) != null){
			
  		if (line.startsWith("#") )
      		continue;
  	
		st = new StringTokenizer(line, "\t");
			
		if (st.countTokens() != 3){
			System.err.println("Something wrong.");
			System.exit(0);
		}
			
		Integer.parseInt(st.nextToken());
		int dc = Integer.parseInt(st.nextToken());
		int du = Integer.parseInt(st.nextToken());
		
		if (n==2)
			sum += du*dc;
		
		if (n==3)
			sum += (dc*(dc-1))/2; 
	}
	
	bufRdr.close();
	
	return sum;
}
	
public static ArrayList<TwoPathLong> getRndTwoPathNumbers(String filename, int K, long range, int n) throws Exception{
	
	ArrayList<TwoPathLong> rnd_paths = new ArrayList<TwoPathLong>();
	
	
	LinkedList<Long> rand_nrs = new LinkedList<Long>();
	
	for (int i=0; i<=K; i++)
		rand_nrs.add(getRndLongInRange(range));
		
	Collections.sort(rand_nrs);
	
	File file = new File(filename);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	String line = "";
	StringTokenizer st;
	
	
	long curr_nr = 0;
	
	boolean next_line = true;
	boolean next_number = true;
	
	long curr_sum = 0;
	
	while (!rand_nrs.isEmpty()){
		
		
		if (next_number){
			curr_nr = rand_nrs.getFirst() - curr_sum;
			next_number = false;
		}
		
		if (next_line && ((line = bufRdr.readLine()) == null))
			next_line = false;
			
  		if (line.startsWith("#") )
      		continue;
  	
		st = new StringTokenizer(line, "\t");
			
		if (st.countTokens() != 3){
			System.err.println("Something wrong.");
			System.exit(0);
		}
			
		int v = Integer.parseInt(st.nextToken());
		int dc = Integer.parseInt(st.nextToken());
		int du = Integer.parseInt(st.nextToken());
		
		if (n==2){

			if (curr_nr - dc*du < 0){
				
				long i = curr_nr/du;
				long j = curr_nr - i*du;
				rnd_paths.add(new TwoPathLong(i, v, j));
				rand_nrs.remove();
				
				next_line = false;	
				next_number = true;
			}
			
			else{ 
				
				curr_nr -= dc*du;
				curr_sum += dc*du;
				next_line = true;	
				next_number = false;
			}
		}
				
		if (n==3){
			
			if (curr_nr - (dc*(dc-1))/2 < 0){
							
				long i = dc - (int)Math.ceil( (1.0 + Math.sqrt(1.0 + 4.0*(dc*dc - dc - 2*curr_nr) ))/2.0 );
				long j =  curr_nr - i*dc + i*(i+1)/2 + i + 1;
				rnd_paths.add(new TwoPathLong(i, v, j));
				
				next_line = false;	
				next_number = true;
				
				if (!rand_nrs.isEmpty())
					curr_nr = rand_nrs.remove() - curr_nr;
				else 
					break;
			}
			
			else{
				curr_nr -= (dc*(dc-1))/2;
				curr_sum += (dc*(dc-1))/2;
				
				next_line = true;	
				next_number = false;
			}
		}
	}
	
	bufRdr.close();
	
	return rnd_paths;
}


public static ArrayList<TwoPathLong> getRealTwoPaths2(String fname, ArrayList<TwoPathLong> two_path_numbers) throws Exception{
	
	//the first edge is the implicit description (1, "5th neighbor of 1"), we then find
	//the 5th neighbor of 1 and store it, say it is 12. we consider only neighbors in the cover
	//similar for neighbors not in the cover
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
        	
		st = new StringTokenizer(line, "\t");
			
		if (st.countTokens() != 2){
			System.out.println(line + " : " + st.countTokens());
		}
			
		long u1 = Integer.parseInt(st.nextToken());
		long u2 = Integer.parseInt(st.nextToken());
		
		if (centers.containsKey(u1)){
			
			Pair p = centers.get(u1);
			if (u2 < 0)
				p.incrC();
			
			else p.incrU();
			
			centers.put(u1, p);
			
			EdgeLong key_cover = new EdgeLong(u1, (long)p.getC());
			if (u2 < 0 && hte_cover.containsKey(key_cover))
				hte_cover.put(key_cover, (int)u2);
			
			EdgeLong key_uncover = new EdgeLong(u1, (long)p.getU());
			if (u2 > 0 && hte_uncover.containsKey(key_uncover))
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

	
public static ArrayList<TwoPathLong> getRealTwoPaths3(String fname, ArrayList<TwoPathLong> two_path_numbers) throws Exception{
	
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
			if (u2 < 0){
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
		else 
			missing.put(key, 1);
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

	public static void main(String[] args){
		
		try{
			
			String[] paths = {"C:/Users/probook/Dropbox/Graphs/", "C:/Users/konk/Dropbox/Graphs/", "C:/Users/probook/Desktop/"};
			String[] random_paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konk/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
			String[] graphs = 
				{"test", "www", "WikiTalk", "Oregon", "roadNet-TX",  "web-BerkStan", "Email-EuAll", "web-Stanford", "soc-Epinions1", 
					"as-caida20071105", "youtube", "com-orkut", "Amazon0601", "p2p-Gnutella31",
					"Enron", "CondMat", "Cit-HepPh",  "web-Google",  "CondMat", "Oregon_undirected", "Cit-HepPh",
					"CA-HepTh", "CA-AstroPh", "roadNet-CA", "roadNet-PA", "amazon_undirected", "CondMat", "MovieActorSorted1000_undirected", 
					"web-Stanford_undirected", "Wiki-Vote", "as-skitter", "Brightkite_edges", "p2p-Gnutella31", "Amazon0312",
				    "Email-EuAll", "soc-sign-Slashdot081106", 
					"web-NotreDame", "p2p-Gnutella25", "com-lj.ungraph", "com-youtube.ungraph_2undir", "twitter", 
					"flixster", "flickrEdges", "cit-Patents",  "accidents_graph",
					"kosarak_graph", "twitter_rv.net", "test"};

			byte location = 1;
			
			File folder = new File(random_paths[location]);
			listOfRandomFiles = folder.listFiles();
			
			byte graph = 2;
			
			System.out.println(graphs[graph]);
			
			long t0 = System.currentTimeMillis();
		    
			String cover = paths[location] + "/labeled/" + graphs[graph] + "_cover.txt";
			
			int K = 30000; //#samples
			
			long range2 = getNrOfTwoPaths(cover, 2);
			long range3 = getNrOfTwoPaths(cover, 3);
			
			System.out.println(range2);
			System.out.println(range3);
			
			ArrayList<TwoPathLong> altp2 = getRndTwoPathNumbers(cover, K, range2, 2);
			ArrayList<TwoPathLong> altp3 = getRndTwoPathNumbers(cover, K, range3, 3);
			
			
			String labeled_graph = paths[location] + "labeled/" + graphs[graph] + "_labeled.txt";
			
			ArrayList<TwoPathLong> rtp2 = getRealTwoPaths2(labeled_graph, altp2);
			ArrayList<TwoPathLong> rtp3 = getRealTwoPaths3(labeled_graph, altp3);
			
			
			double T3C2 = 0.5*range2*countTriangles(labeled_graph, rtp2)/K;//0.5*range2*countTriangles(fname, real_two_paths2)/K;
			double T3C3 = 0.333*range3*countTriangles(labeled_graph, rtp3)/K;//0.333*range3*countTriangles(fname, real_two_paths3)/K;
			
			System.out.println("#Triangles " + (T3C2 + T3C3));
			
			long t1 = System.currentTimeMillis();
		    System.out.println("End algorithm");
			double elapsedTimeSeconds = (t1 - t0)/1000.0;
			System.out.println("Time in seconds = " + elapsedTimeSeconds + " s");
					
		} catch(Exception ex){ex.printStackTrace();}
	}
}