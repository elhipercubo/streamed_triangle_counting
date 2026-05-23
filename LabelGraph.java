import java.io.*;
import java.util.*;



public class LabelGraph{
	
	public static void compareFilesLineByLine(String f1, String f2) throws Exception{
		
		File file1 = new File(f1);
		BufferedReader bufRdr1 = new BufferedReader(new FileReader(file1));
		
		File file2 = new File(f2);
		BufferedReader bufRdr2 = new BufferedReader(new FileReader(file2));
		
		String line1 = "";
	    StringTokenizer st1;
		
	    String line2 = "";
	    StringTokenizer st2;
	    
	    while ((line1 = bufRdr1.readLine()) != null && (line2 = bufRdr2.readLine()) != null){
	    	
	    	st1 = new StringTokenizer(line1, "	");
	    	st2 = new StringTokenizer(line2, "	");
	    	
	    	
	    	if (Math.abs(Integer.parseInt(st1.nextToken())) != Math.abs(Integer.parseInt(st2.nextToken())))
	    		System.err.println("Not equal " + line1 + " : " + line2);
	    		
	    		if (Math.abs(Integer.parseInt(st1.nextToken())) != Math.abs(Integer.parseInt(st2.nextToken())))
		    		System.err.println("Not equal " + line1 + " : " + line2);
	    	
	    }
	    
	    bufRdr1.close();
	    bufRdr2.close();
	}
	
	public static void writeCoverSingleRun(String filename, String cover, int rnd, double step, int[][] rndMatrix, int shift) throws Exception{
	
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
        String line = "";
      	StringTokenizer st;
      	
      	Hashtable<Integer, Neighbors> degrees = new Hashtable<Integer, Neighbors>();
      	
      	
      	
      	while ((line = bufRdr.readLine()) != null){
      		
	  		if (line.startsWith("#") )
	      		continue;
	  	
			st = new StringTokenizer(line, "	");
				
			if (st.countTokens() != 2)
				st = new StringTokenizer(line, " ");
				
			int u1 = Integer.parseInt(st.nextToken());
			int u2 = Integer.parseInt(st.nextToken());
			
			if (u1<0){
				
				double hv = (1.0*TabulationHashing.hashValue(Math.abs(u1), shift, rndMatrix))/Integer.MAX_VALUE;
				
				if  (hv > (rnd-1)*step && hv <=rnd*step){
	
					Neighbors nbrs = new Neighbors(0,0);
					if (degrees.containsKey(u1))
						nbrs = degrees.get(u1);
					
					if (u2 < 0)
						nbrs.incrCover();
					else nbrs.incrUncover();	
					degrees.put(u1, nbrs);
					}
				}
			}
      	
      	bufRdr.close();
      	
      
      	FileWriter fstream = new FileWriter(cover, true);
        BufferedWriter out = new BufferedWriter(fstream);
        
        Enumeration<Integer> vertices = degrees.keys();
        
        while (vertices.hasMoreElements()){
        	int v = vertices.nextElement();
        	out.write(v + "\t" + degrees.get(v).getCover() + "\t" + degrees.get(v).getUncover() + "\n");
        }
        
        out.close();
	}
	
	public static void writeCover(String filename, String cover_file, double step, int shift) throws Exception{
		
		int columns = (int)Math.pow(2, shift);
		
		int[][] rndMatrix = TabulationHashing.createRandomMatrix(shift, columns);
		
		File f = new File(cover_file);
      	if(f.exists())
      		f.delete();
      	
      	int i = 0;
		
		while (i*step < 1)
			writeCoverSingleRun(filename, cover_file, ++i, step, rndMatrix, shift);
		
	}
	
	public static HashSet<Integer> writeLabelsSingleRun(String filename, String new_file, HashSet<Integer> hsm, int capacity) throws Exception{
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
		FileWriter labeled = new FileWriter(new_file);
		BufferedWriter out = new BufferedWriter(labeled);
		
		HashSet<Integer> hsm_new = new HashSet<Integer>();
		
		String line = "";
		StringTokenizer st;
		
		
	  	while ((line = bufRdr.readLine()) != null){
	  			
	  		if (line.startsWith("#") )
	      		continue;
	  	
			st = new StringTokenizer(line, "	");
				
			if (st.countTokens() != 2)
				st = new StringTokenizer(line, " ");
				
			int u1 = Integer.parseInt(st.nextToken());
			if (u1 == 0)
				u1 = Integer.MAX_VALUE-1;
			int u2 = Integer.parseInt(st.nextToken());
			if (u2 == 0)
				u2 = Integer.MAX_VALUE-1;
			if (u1 > 0 && u2 > 0 && !hsm.contains(u1) && !hsm.contains(u2) && !hsm_new.contains(u1) && !hsm_new.contains(u2) && hsm_new.size() < capacity){
			
				hsm_new.add(u1);
				hsm_new.add(u2);
			}
			
			if (hsm.contains(u1) || hsm_new.contains(u1))
				u1 *= -1;
			if (hsm.contains(u2) || hsm_new.contains(u2))
				u2 *=-1;
			
			out.write(u1 + "\t" + u2);
			out.newLine();	
	  	}
	  	
	  

		
		bufRdr.close();
		out.close();
		
		return hsm_new;
	}
	
	public static int checkCoverSize(String filename) throws Exception{
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
		
		HashSet<Integer> hsm = new HashSet<Integer>();
		
		String line = "";
		StringTokenizer st;
		
		
	  	
	  	while ((line = bufRdr.readLine()) != null){
	  		
	  		if (line.startsWith("#") )
	      		continue;
	  	
			st = new StringTokenizer(line, "	");
				
			if (st.countTokens() != 2)
				st = new StringTokenizer(line, " ");
				
			int u1 = Integer.parseInt(st.nextToken());
			int u2 = Integer.parseInt(st.nextToken());
			
			if (u1>0 && u2 > 0)
				System.err.println(line);
			
			if (u1 < 0)
				hsm.add(u1);
			

			if (u2 < 0)
				hsm.add(u2);
	  	}
	  	bufRdr.close();
	  	return hsm.size();
		
	}
	
	public static String writeLabels(String filename, String outpath, int capacity) throws Exception{
		
		int i = 0;
		String outname = outpath + i + "_labeled.txt";
		HashSet<Integer> hsm = new HashSet<Integer>();
		
		while(true){
			
			File f = new File(filename);
			
			if ((hsm=writeLabelsSingleRun(filename, outname, hsm, capacity)).size() == 0){
				if (f.exists() && i > 0)
					f.delete();
				
				break;
			}
			
			if (f.exists()  && i > 0)
				f.delete();
			
			i++;//System.out.println("i = " +	(i++));
			
			filename = outname;
			outname = outpath + i + "_labeled.txt";
		}
		
		
		File f = new File(outname);
      	if(f.exists()){
      		f.renameTo(new File(outpath+"_labeled.txt"));
      		f.deleteOnExit();
      	}
		
		return outpath+"_labeled.txt";
	}
	
	public static void main(String[] args){
		
		try{
			
			String[] paths = {"C:/Users/probook/Dropbox/Graphs/", "C:/Users/konk/Dropbox/Graphs/"};
			String[] random_paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konk/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
			
			String[] graphs = 
				{"test", "NY", "web-BerkStan", "as20000102", "WikiTalk", "Oregon", "www",  "roadNet-TX", "Email-EuAll", "web-Stanford", "soc-Epinions1", "com-orkut_undir", "as-caida20071105_undir", "youtube", 
					"amazon", "Amazon0505", "Amazon0601", "p2p-Gnutella31",
					"Enron", "DBLP",  "CondMat", "cit-Patents", "Cit-HepPh","CA-HepTh", "CA-AstroPh", 
					"CondMat", "MovieActorSorted1000_undirected", "Wiki-Vote", "as-skitter", 
					"Brightkite_edges", "p2p-Gnutella31", "Amazon0312",
				    "web-Google", "soc-sign-Slashdot081106", "web-NotreDame", "p2p-Gnutella25", "as-caida20071105", 
					"com-lj.ungraph", "com-youtube.ungraph", "twitter", 
					"flixster", "flickrEdges", "accidents_graph",
					"kosarak_graph", "twitter_rv.net", "test"};
			
			byte location = 1;
			
			File folder = new File(random_paths[location]);   //C:\Users\probook\Dropbox\Eclipse\workspace\Estimate
			TabulationHashing.listOfRandomFiles = folder.listFiles();
			
			
			
			String results = paths[location] + "labeled/";
			
			int capacity = 30000;
		
			byte graph = 4;
			
			System.out.println(graphs[graph]);
			
			String filename = paths[location] + graphs[graph] + "_undir.txt";
			
			filename = writeLabels(filename, results + graphs[graph], capacity);
			
			System.out.println("Cover size = " + checkCoverSize(filename));
			System.out.println("Graph labeled.");
			
			
			//compareFilesLineByLine(paths[location] + graphs[graph] + "_undir.txt", filename);
			
			
			
			String cover_file = results + graphs[graph] + "_cover.txt"; 
			
			double step = 0.2;
			int shift = 8;
			
			writeCover(filename, cover_file, step, shift);
			
			/*
			int i = 0;
			double step = 0.2;
			
			int shift = 8;
			
			int columns = (int)Math.pow(2, shift);
			
			int[][] rndMatrix = TabulationHashing.createRandomMatrix(shift, columns);
			
			File f = new File(cover_file);
	      	if(f.exists())
	      		f.delete();
			
			while (i*step < 1)
				writeCover(filename, cover_file, ++i, step, rndMatrix, shift);
			*/
			System.out.println("Cover written.");
		
		}catch(Exception ex){ex.printStackTrace();}
	}
}
