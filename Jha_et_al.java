import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.*;

public class Jha_et_al {
	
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
				if(null != (l = randomStream.readInt())){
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

	public static double getRndDouble() throws Exception{
		int rnd = getRndInt();
		
		return (1.0*rnd)/Integer.MAX_VALUE;
	}
	
	public static int getRndIntInRange(int range) throws Exception{
		int rnd = getRndInt();
		
		return rnd % range;
	}
	
	public static void setRndPaths(File folder) throws Exception{
		
		listOfRandomFiles = folder.listFiles();
		randomFilesCurrentIdx = getRndIntInRange(listOfRandomFiles.length);
	}
	
	
	
	//the main procedure processing the stream
	public static double reservoirSamplingEdges(String filename, int size_e, int size_w) throws Exception{
		
		//the reservoir of sampled edges
		Edge[] edge_res = new Edge[size_e];
		
		//the reservoir of wedges built from edges in edge_res
		TwoPath[] wedge_res = new TwoPath[size_w];
		
		//the subgraph maintained from sampled edges
		Hashtable<Integer, HashSet<Integer>> sampled_graph = new Hashtable<Integer, HashSet<Integer>>();
		
		//hashtable containing how many sampled edges will be completed to a triangle if a given edge is in the stream
		Hashtable<Edge, Integer> unclosed_edges = new Hashtable<Edge, Integer>();
		
		
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
        String line = "";
      	StringTokenizer st;
      	
      	//the number of the edge in the stream
      	int t = 0;
      	
      	//total number of sampled edges and wedges
      	int tot_wedges = 0;
      	int tot_edges = 0;
      	
      	while ((line = bufRdr.readLine()) != null){
      		
	  		if (line.startsWith("#") )
	      		continue;
	  		double rnd = getRndDouble();
			
	  		st = new StringTokenizer(line, "	");
			
			if (st.countTokens() != 2)
				st = new StringTokenizer(line, " ");
			
	  		int u1 = Integer.parseInt(st.nextToken());
			int u2 = Integer.parseInt(st.nextToken());
			
			if (u1 > u2)
				continue;
			
			t++;
			
			Edge e = new Edge(u1, u2);
			
			if (unclosed_edges.containsKey(e)){
				int d = unclosed_edges.get(e);
				unclosed_edges.remove(e);
				e.setReal();
				unclosed_edges.put(e, d);
			}
	  		
			
	  		if (((1.0 - Math.pow((1.0 - 1.0/t), size_e)) > rnd) ){
				
				int r = getRndIntInRange(size_e);
				
				Edge old_edge = edge_res[r];
				edge_res[r] = e;
				
				tot_edges++;
				
				if (old_edge != null){
					
					tot_edges--;
					
					tot_wedges -= sampled_graph.get(old_edge.getA()).size() +  sampled_graph.get(old_edge.getB()).size() - 2;
					
					sampled_graph.get(old_edge.getA()).remove(old_edge.getB());
				
					if (sampled_graph.get(old_edge.getA()).isEmpty())
						sampled_graph.remove(old_edge.getA());
					
					sampled_graph.get(old_edge.getB()).remove(old_edge.getA());
					if (sampled_graph.get(old_edge.getB()).isEmpty())
						sampled_graph.remove(old_edge.getB());
				}
				
				HashSet<Integer> nbrs1 = new HashSet<Integer>();
				HashSet<Integer> nbrs2 = new HashSet<Integer>();
				
				if (sampled_graph.containsKey(u1))
					nbrs1 = sampled_graph.get(u1);
				
				if (sampled_graph.containsKey(u2))
					nbrs2 = sampled_graph.get(u2);
				
				int new_wedges = nbrs1.size() + nbrs2.size();
				
				TwoPath[] new_2paths = new TwoPath[new_wedges];
				
				int i = 0;
				
				for (int n : nbrs1){
					new_2paths[i++] = new TwoPath(n, u1, u2);
					}
				
				for (int n : nbrs2){
					new_2paths[i++] = new TwoPath(n, u2, u1);
					}
				
				tot_wedges += new_wedges;
				
				nbrs1.add(u2);
				nbrs2.add(u1);
				
				sampled_graph.put(u1, nbrs1);
				sampled_graph.put(u2, nbrs2);
				
				double heads = 1.0;
				if (tot_wedges > 0)
					heads = (1.0*new_wedges)/tot_wedges;

			
				for (i=0; i < size_w; i++)
					if (heads >= getRndDouble() && new_wedges > 0){
						
						TwoPath old_wedge = wedge_res[i];
						
						if (old_wedge != null){
							Edge old_e = old_wedge.getEndpoints();
						
							int k = unclosed_edges.get(old_e)-1;
							
							if (k>0)
								unclosed_edges.put(old_e, k);
							else 
								unclosed_edges.remove(old_e);
						}
						
						int rnd_w = getRndIntInRange(new_wedges);
						TwoPath new_wedge = new_2paths[rnd_w];
						
						Edge new_e = new_wedge.getEndpoints();
						
						int k = 0;
						if (unclosed_edges.containsKey(new_e))
							k = unclosed_edges.get(new_e);
						
						unclosed_edges.put(new_e, k+1);
						
						wedge_res[i] = new_wedge;
						
					}
		
	  		}
      	}
    	bufRdr.close();
      	
      	int samples = 0;
      	int closed = 0;
      	Enumeration<Edge> en_edges = unclosed_edges.keys();
      	while (en_edges.hasMoreElements()){
      		Edge next = en_edges.nextElement();
      	
      		
      		samples += unclosed_edges.get(next);
      		if (next.isReal())
      			closed += unclosed_edges.get(next);
      	}
		
    
      double rho = (1.0*closed)/samples;
      double wedges_estimate = ((1.0*t)/tot_edges)*((1.0*t)/(tot_edges-1))*tot_wedges;
   
      System.out.println("Clustering coefficient = " + 3.0*rho);
      System.out.println("Triangles " + rho*wedges_estimate);
     
      return rho*wedges_estimate;	
		
	}
	
	public static int countClosedWedges(String filename, TwoPath[] wedge_res) throws Exception{
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
        String line = "";
      	StringTokenizer st;
		
      	HashSet<Edge> hse = new HashSet<Edge>();
      	
      	for (TwoPath tp : wedge_res)
      		hse.add(tp.getEndpoints());
      			
      	int cnt = 0;		
      		
      	while ((line = bufRdr.readLine()) != null){
      		
	  		if (line.startsWith("#") )
	      		continue;	  		
			
	  		st = new StringTokenizer(line, "	");
			
			if (st.countTokens() != 2)
				st = new StringTokenizer(line, " ");
			
	  		int u1 = Integer.parseInt(st.nextToken());
			int u2 = Integer.parseInt(st.nextToken());
			
			if (hse.contains(new Edge(u1, u2)))
				cnt++;
      	}
      	
      	bufRdr.close();
      	
      	System.out.println("Closed " + cnt);
		return cnt;
	}
	

	//used for testing
	public static void main(String[] args){
		
		try{ 
				
			String[] paths = {"C:/Users/probook/Dropbox/Graphs/", "C:/Users/konk/Dropbox/Graphs/", "C:/Users/probook/Desktop/"};
			String[] random_paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konk/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
			String[] graphs = 
				{"test", "www", "WikiTalk", "Oregon", "as-caida20071105", "roadNet-TX",  "web-BerkStan", "Email-EuAll", "web-Stanford", "soc-Epinions1", 
					 "youtube", "com-orkut", "Amazon0601", "p2p-Gnutella31",
					"Enron", "CondMat", "Cit-HepPh",  "web-Google",  "CondMat", "Oregon_undirected", "Cit-HepPh",
					"CA-HepTh", "CA-AstroPh", "roadNet-CA", "roadNet-PA", "amazon_undirected", "CondMat", "MovieActorSorted1000_undirected", 
					"web-Stanford_undirected", "Wiki-Vote", "as-skitter", "Brightkite_edges", "p2p-Gnutella31", "Amazon0312",
				    "Email-EuAll", "soc-sign-Slashdot081106", 
					"p2p-Gnutella25", "com-lj.ungraph", "com-youtube.ungraph_2undir", "twitter", 
					"flixster", "flickrEdges", "cit-Patents",  "accidents_graph",
					"kosarak_graph", "twitter_rv.net", "test"};
	
			byte location = 1;
			
			File folder = new File(random_paths[location]);
			listOfRandomFiles = folder.listFiles();
			
			byte graph = 1;
			int s_e = 40000;
			int s_w = 40000;
			
			System.out.println(graphs[graph]);
			
			String filename = paths[location] + graphs[graph] + "_undir.txt";
			
			for (int i=0; i<10; i++){
				System.out.println("Round " + i);
				reservoirSamplingEdges(filename, s_e, s_w);
			}
		
		} catch(Exception ex){ex.printStackTrace();}
		
	}
}
