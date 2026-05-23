import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

/** Running the experiments for a given input.
 *
 */


public class RunExperiments {
	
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
				    return Math.abs(l);
				    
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
		long rnd = getRndInt();
		
		return rnd % range;
	}
		

	public static int getRndIntInRange(int range) throws Exception{
		int rnd = getRndInt();
		
		return rnd % range;
	}
	
	public static double runCoverCount(String graph, int capacity, double step, int K) throws Exception{
		

		String results =  "labeled/";
		
		System.out.println(graph);
		
		String filename = "Graphs/" + graph + "_undir.txt";
		
		filename = LabelGraph.writeLabels(filename, results + graph, capacity);
		String cover = results + graph + "_cover.txt"; 
		
		//System.out.println(filename);
		
		int shift = 8;
		
		File folder = new File(random_path);  
		TabulationHashing.listOfRandomFiles = folder.listFiles();
		
		
		LabelGraph.writeCover(filename, cover, step, shift);
		
		//System.out.println("Cover written.");
		
		VCLabeledTriangleCounting.setRndPaths(folder);
		
		long range2 = VCLabeledTriangleCounting.getNrOfTwoPaths(cover, 2);
		long range3 = VCLabeledTriangleCounting.getNrOfTwoPaths(cover, 3);
		
		//System.out.println(range2);
		//System.out.println(range3);
		
		ArrayList<TwoPathLong> altp2 = VCLabeledTriangleCounting.getRndTwoPathNumbers(cover, K, range2, 2);
		ArrayList<TwoPathLong> altp3 = VCLabeledTriangleCounting.getRndTwoPathNumbers(cover, K, range3, 3);
		
		
		String labeled_graph = "labeled/" + graph + "_labeled.txt";
		
		ArrayList<TwoPathLong> rtp2 = VCLabeledTriangleCounting.getRealTwoPaths2(labeled_graph, altp2);
		ArrayList<TwoPathLong> rtp3 = VCLabeledTriangleCounting.getRealTwoPaths3(labeled_graph, altp3);
		
		
		double T3C2 = 0.5*range2*VCLabeledTriangleCounting.countTriangles(labeled_graph, rtp2)/K;
		double T3C3 = 0.333*range3*VCLabeledTriangleCounting.countTriangles(labeled_graph, rtp3)/K;
		
		System.out.println("#Triangles " + (T3C2 + T3C3));
		
		return T3C2 + T3C3;
	}
	
	
	public static double runDoulionMS(String graph, int colors) throws Exception{
		
		String fname =  "Graphs/" + graph + "_undir.txt";
		String sparse_graph = "sparsified/" + graph + "_sparse_" + colors + ".txt";
		
		File folder = new File(random_path);  
		TabulationHashing.listOfRandomFiles = folder.listFiles();
		
		
		int shift = 8;
		
		int columns = (int)Math.pow(2, shift);
		
		int[][] rndMatrix = TabulationHashing.createRandomMatrix(shift, columns);
		
		Doulion_MS.sampleGraph(fname, sparse_graph, shift, colors, rndMatrix);
		
		HashSet<EdgeDir> edges = UndirectInMemory.loadEdgesInMemory(sparse_graph);
		
		
		ArrayList<EdgeDir> sorted_edges = UndirectInMemory.sortEdges(edges);

		
		double tr = Math.pow(colors, 2)*UndirectInMemory.countTriangles(sorted_edges, edges);
		System.out.println("Doulion #Triangles = " + tr);
		
		return tr;
	}
	

	public static double runJha_et_al(String graph, int s_e, int s_w) throws Exception{
		
		File folder = new File(random_path);
		listOfRandomFiles = folder.listFiles();
		Jha_et_al.setRndPaths(folder);
		
		String filename = "Graphs/" +  graph + "_undir.txt";
		
		return Jha_et_al.reservoirSamplingEdges(filename, s_e, s_w);
	}
	
	
	public static String random_path = "random_files/";
	
	
	
	public static void main(String[] args){
		
		try{
			
			String graph = args[0];
			double step = 0.1;
			
			
			int capacity = Integer.parseInt(args[1]);
			int K = capacity;
			
			int colors = Integer.parseInt(args[2]);
			
		
			
			for (int j = 0; j<10; j++){
				
				System.out.println("Round " + j);
				
				long t0 = System.currentTimeMillis();
				runCoverCount(graph,  capacity, step, K);
				
				long t1 = System.currentTimeMillis();
				
			        System.out.println("End Cover Count algorithm");
			    
				double elapsedTimeSeconds = (t1 - t0)/1000.0;
				System.out.println("Time in seconds = " + elapsedTimeSeconds + " s");
				
				
				
				t0 = System.currentTimeMillis();
				runDoulionMS(graph, colors);
				t1 = System.currentTimeMillis();
				System.out.println("End Doulion algorithm");
				elapsedTimeSeconds = (t1 - t0)/1000.0;
				System.out.println("Time in seconds = " + elapsedTimeSeconds + " s");
				
				
				int s_e = K;
				int s_w = K;
				
				t0 = System.currentTimeMillis();
				runJha_et_al(graph, s_e, s_w);
				t1 = System.currentTimeMillis();
				System.out.println("End Jha et al. algorithm");
				
				elapsedTimeSeconds = (t1 - t0)/1000.0;
				System.out.println("Time in seconds = " + elapsedTimeSeconds + " s");
				
				
				System.out.println("*****************************************************\n");

				}
			//}
		} catch(Exception ex){System.out.println("Usage: java RunExperiments <Graph name> <memory> <colors>");}
		
	}

}
