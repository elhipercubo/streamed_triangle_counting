import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;


public class UndirectInMemory {
	
	
public static HashSet<EdgeDir> sampleGraph(String filename, int colors) throws Exception{
	
	File file = new File(filename);
	BufferedReader bufRdr = new BufferedReader(new FileReader(file));
	
	
    HashSet<EdgeDir> edges = new HashSet<EdgeDir>();
    
    String line = "";
  	StringTokenizer st;
  
  	int cnt = 0;
  	
  	while ((line = bufRdr.readLine()) != null){
  		
  		
  		if (cnt++ % 1000000 == 0)
  			System.out.println(cnt-1);
  		
  		if (line.startsWith("#") )
  			continue;
  		
    	
		st = new StringTokenizer(line, "	");
		
		if (st.countTokens() != 2){
			st = new StringTokenizer(line, " ");
		}
		
		int u1 = Integer.parseInt(st.nextToken());
		int u2 = Integer.parseInt(st.nextToken());
		
		if (u1 == u2)
			continue;
	
		edges.add(new EdgeDir(u1, u2));
		edges.add(new EdgeDir(u2, u1));	
					
  	}
  	
  	bufRdr.close();
  	
  	HashSet<EdgeDir> sampled = new HashSet<EdgeDir>();
  	
  	for (EdgeDir e : edges)
  		if (TabulationHashing.getRndDouble() <= 1.0/colors){
  			sampled.add(e);
  			sampled.add(new EdgeDir(e.getB(), e.getA()));
  		}

  	
  	
  	return sampled;
  	
}	
	
public static HashSet<EdgeDir> sampleGraphMS(String filename, int colors) throws Exception{
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
		
        HashSet<EdgeDir> sampled = new HashSet<EdgeDir>();
        
        String line = "";
      	StringTokenizer st;
      
      	int cnt = 0;
      	
      	while ((line = bufRdr.readLine()) != null){
      		
      		
      		if (cnt++ % 10000000 == 0)
      			System.out.println(cnt-1);
      		
      		if (line.startsWith("#") )
      			continue;
      		
        	
			st = new StringTokenizer(line, "	");
			
			if (st.countTokens() != 2){
				st = new StringTokenizer(line, " ");
			}
			
			int u1 = Integer.parseInt(st.nextToken());
			int u2 = Integer.parseInt(st.nextToken());
			
			if (u1 == u2)
				continue;
			
			if (TabulationHashing.sameColorBuiltIn(u1, u2, colors)){
				sampled.add(new EdgeDir(u1, u2));
				sampled.add(new EdgeDir(u2, u1));				
			}			
      	}
      	
      	
      	bufRdr.close();
      	
      	return sampled;
      	
	}
	
	
	public static HashSet<EdgeDir> loadEdgesInMemory(String filename) throws Exception{
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		

		String line = "";
		StringTokenizer st;
		
		HashSet<EdgeDir> edges = new HashSet<EdgeDir>();
		
	  	
	  	while ((line = bufRdr.readLine()) != null){
	  		
	  		
	  		if (line.startsWith("#") )
	      		continue;
	      		
	        	
			st = new StringTokenizer(line, "	");
				
			if (st.countTokens() != 2){
				st = new StringTokenizer(line, " ");
			}
				
			
			int u1 = Integer.parseInt(st.nextToken());
			int u2 = Integer.parseInt(st.nextToken());
			
			if (u1 == u2)
				continue;
			
			//if (u1<u2)
				edges.add(new EdgeDir(u1, u2));
			
			//else 
				edges.add(new EdgeDir(u2, u1));
			
	  	}
	  	
	  	bufRdr.close();
	  	
	  	return edges;
	}
	
	
	public static ArrayList<EdgeDir> sortEdges(HashSet<EdgeDir> edges){
		
		ArrayList<EdgeDir> edge_array = new ArrayList<EdgeDir>();
		
		for (EdgeDir e : edges)
			edge_array.add(e);
		
		Collections.sort(edge_array);
		
		return edge_array;
	}
	
	
	public static long getNrOfTwoPaths(ArrayList<EdgeDir> sorted_edges){
		
		long nr2p = 0;
		
		int old_vertex = -1;
		int curr_vertex = 0;
		
		long nbrs = 0;
		
		for (EdgeDir e : sorted_edges){
			
			
			curr_vertex = e.getA();
			
			if (curr_vertex == old_vertex)
				nbrs++;
			
			else{
				nr2p += (nbrs*(nbrs-1))/2;
				nbrs = 1;
				old_vertex = curr_vertex;
			}	
		}
		
		nr2p += (nbrs*(nbrs-1))/2;
		
		
		
		return nr2p;
	}
	
	public static int countTriangles(ArrayList<EdgeDir> sorted_edges, HashSet<EdgeDir> edges){
	
		int old_vertex = -1;
		int curr_vertex = -2;
		
		int tr = 0;
		
		ArrayList<Integer> neighbors = new ArrayList<Integer>();
		
		int cnt = 0;
		
		for (EdgeDir e : sorted_edges){
			
			if (cnt++%1000000 == 0)
				System.out.println(cnt-1);
			
			curr_vertex = e.getA();
			
			if (curr_vertex == old_vertex)
				neighbors.add(e.getB());
			
			else{
				
				for (int i = 0; i < neighbors.size(); i++)
					for (int j = i+1; j<neighbors.size(); j++){
						EdgeDir ed = new EdgeDir(neighbors.get(i), neighbors.get(j));
						if (edges.contains(ed))
							tr++;
					}
						
				
				neighbors.clear();
				neighbors.add(e.getB());
				old_vertex = curr_vertex;
			}
		}
		
		for (int i = 0; i < neighbors.size(); i++)
			for (int j = i+1; j<neighbors.size(); j++){
				EdgeDir ed = new EdgeDir(neighbors.get(i), neighbors.get(j));
				if (edges.contains(ed))
					tr++;
			}
		
		return tr/3;
	}
	
	public static void writeToFile(String output, ArrayList<EdgeDir> sorted_edges) throws Exception{
		
		FileWriter fstream = new FileWriter(output);
	    BufferedWriter out = new BufferedWriter(fstream);
	    
	    for (EdgeDir e : sorted_edges){
	    	out.write(e.getA() +  "	" + e.getB());
	    	out.newLine();
	    }
	    
	    out.close();
	}
	
	public static void main(String[] args){
		
		
		try{
			
			String[] paths = {"C:/Users/probook/Dropbox/Graphs/", "C:/Users/konk/Dropbox/Graphs/", "C:/Users/probook/Desktop/"};
			String[] random_paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konk/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
			
			String[] graphs = 
				{"twitter", "as20000102", "WikiTalk", "Oregon", "www", "Email-EuAll", "web-Stanford", "soc-Epinions1", "com-orkut_undir", "as-caida20071105_undir", "youtube", 
					"amazon", "Amazon0505", "Amazon0601", "p2p-Gnutella31",
					"Enron", "DBLP",  "CondMat", "cit-Patents", "Cit-HepPh","CA-HepTh", "CA-AstroPh", 
					"CondMat", "MovieActorSorted1000_undirected", "Wiki-Vote", "as-skitter", 
					"Brightkite_edges", "p2p-Gnutella31", "Amazon0312",
				    "web-Google", "soc-sign-Slashdot081106", "web-NotreDame", "p2p-Gnutella25", "as-caida20071105", 
					"com-lj.ungraph", "com-youtube.ungraph", "twitter", 
					"flixster", "flickrEdges","web-BerkStan", "accidents_graph",
					"kosarak_graph", "twitter_rv.net", "test"};

			byte location = 1;
			
			File folder = new File(random_paths[location]);
			
		
			byte graph = 0;
			
			System.out.println(graphs[graph]);
			
			String filename = paths[location] + graphs[graph] + ".txt";
			
			int colors = 1;
			
			double triangles = 0.0;
			
			int runs = 1;
			
			int exact = 2024;//3986507;//1624481;//36365;//19894;//633319568;
			
			double are = 0.0;
			
			double max = 0.0;
			
			double variance = 0.0;
			
			for (int i = 0; i<runs; i++){
				
				System.out.println("run " + i);
				
				TabulationHashing.setRandomFiles(folder, 8);
				
				HashSet<EdgeDir> edges = loadEdgesInMemory(filename);
				//HashSet<Edge> edges = sampleGraphMS(filename, colors);
				
				
				System.out.println("Loaded");
				
				ArrayList<EdgeDir> sorted_edges = sortEdges(edges);

				System.out.println("Sorted");
				
				writeToFile(paths[location] + graphs[graph] + "_undir.txt", sorted_edges);
				
				System.out.println("Written");
				
				System.out.println("#Triangles = " + countTriangles(sorted_edges, edges));
				
				System.exit(0);
				
				//double p = 2.0/colors - 1.0/Math.pow(colors, 2);
			
				triangles = Math.pow(colors, 2)*countTriangles(sorted_edges, edges);
				
				if (max < Math.abs(triangles - exact)/triangles)
					max = Math.abs(triangles - exact)/triangles;
				
				are += Math.abs(triangles - exact)/triangles;
				
				variance += Math.pow(triangles - exact, 2);
				
				System.out.println("are = " + are/(i+1) + " max = " + max);
			
			}
			
			
			System.out.println((int)(10000*are/runs)/10000.0 + " & " + (int)(10000*max)/10000.0 + " & " + (int)(10000*Math.sqrt(variance/runs)/exact)/10000.0);
			
			//System.out.println("Transitivity ratio = " + (3.0*triangles)/getNrOfTwoPaths(sorted_edges));
			
			
		} catch(Exception ex){ex.printStackTrace();}
		
		
	}

}
