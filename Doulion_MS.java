import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.StringTokenizer;


public class Doulion_MS {
	
	
	public static void sampleGraph(String filename, String new_graph, int shift, int colors, int[][] rndMatrix) throws Exception{
		
		File file = new File(filename);
		BufferedReader bufRdr = new BufferedReader(new FileReader(file));
		
		FileWriter fstream = new FileWriter(new_graph);
        BufferedWriter out = new BufferedWriter(fstream);
        
        
        String line = "";
      	StringTokenizer st;
      	
      	out.write("#Sparsified with ratio 1/" + colors);
      	out.newLine();
      	
      	int edges = 0;
      	
      	//int cnt = 0;
      	
      	while ((line = bufRdr.readLine()) != null){
      		
      		//cnt++;
      		
      		//if (cnt % 100000 == 0)
      			//System.out.println(cnt);
      		
      		if (line.startsWith("#") ){
      			out.write(line);
      			out.newLine();
      			continue;
      		}
        	
			st = new StringTokenizer(line, "	");
			
			if (st.countTokens() != 2)
				System.out.println(line + " : " + st.countTokens());
			
			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			
			if (TabulationHashing.sameColor(u, v, shift, colors, rndMatrix)){
				out.write(line);
				out.newLine();
				edges++;
			}
      	}
      	
      	System.out.println("Edges in the sparsified graph " + edges);
      	
      	bufRdr.close();
      	out.close();
      	
      	//System.out.println("#edges : " + cnt);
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
	
	
	public static void main(String[] args){
		
		try{
			
			String[] paths = {"C:/Users/probook/Dropbox/Graphs/", "C:/Users/konsta/Dropbox/Graphs/"};
			
			String[] random_paths = {"C:/Users/probook/Dropbox/Eclipse/workspace/Estimate/src/random_files/", "C:/Users/konsta/Dropbox/Eclipse/workspace/Estimate/src/random_files/"};
			
			
			File folder = new File(random_paths[0]);   //C:\Users\probook\Dropbox\Eclipse\workspace\Estimate
			TabulationHashing.listOfRandomFiles = folder.listFiles();
			
			int bits = 16;
			
			int rows = bits;
			
			int columns = (int)Math.pow(2, bits);
			
			int[][] rndMatrix = TabulationHashing.createRandomMatrix(rows, columns);
			
			int colors = 10;
			
			
			String[] graphs = {"as20000102", "Enron", "DBLP",  "CondMat", "Oregon", "CA-HepPh", "roadNet-CA", "test"};

			String fname = paths[0] + graphs[7];
			
			String sparse_graph = fname + "_sparse_" + colors + ".txt";
			
			sampleGraph(fname + "_undirected.txt", sparse_graph, bits, colors, rndMatrix);
			/*
			double[] ratios = getStatistics(100000,  bits, colors, rndMatrix);
			
			for (int i = 0; i < colors; i++)
				System.out.println(i + " : " + ratios[i]);
			*/
			System.out.println("Done!");
			
			
		}catch(Exception ex){ex.printStackTrace();}
	}

}
