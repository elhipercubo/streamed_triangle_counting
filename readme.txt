This repository contains the research code, written by Konstantin Kutzkov, for the algorithm presented in

David García-Soriano and Konstantin Kutzkov. "Triangle counting in streamed graphs via small vertex covers", in Proceedings of the 2014 SIAM International Conference on Data Mining (SDM), pages 352-360, 2014.

The following code is provided without any guarantee. 

The folder TriangleCounting contains several java files and subfolders.

The main files are:

-- Doulion_MS.java: an implementation of the Doulion algorithm with monochromatic sampling as presented in Rasmus Pagh, Charalampos E. Tsourakakis: Colorful triangle counting and a MapReduce implementation. Inf. Process. Lett. 112(7): 277-281 (2012)

-- Jha_et_al.java: an implementation of the algorithm from Madhav Jha, C. Seshadhri, Ali Pinar: A space efficient streaming algorithm for triangle counting using the birthday paradox. KDD 2013: 589-597

-- LabelGraph.java and VCLabeledTriangleCounting.java: an implementation of the multi-pass version of the CoverCount algorithm from David Garcia-Soriano, Konstantin Kutzkov: Triangle counting in streamed graphs via small vertex covers, submitted to SDM 2014.

The subforlders are:
-- Graphs: contains the datasets. The name format is <name>_undir.txt.
-- labeled: contains the graph labeled with the vertex cover by CoverCount and the vertex cover together together with the number of neighbors (see "Triangle counting in streamed graphs via small vertex covers" for details.)
-- sparsified: the sparsified graph computed by Doulion.
-- random_files: files containing random bits. Note that for really large graphs more random files may be needed in order to run the algorithm by Jha et al. These can be downloaded from http://www.stat.fsu.edu/pub/diehard/cdrom/.


Data format: We assume undirected graphs. The code works with graphs where for each edge (u, v) there also exists the edge (v, u). The undirected SNAP graphs (http://snap.stanford.edu/data/index.html) are in this format. The Java code can be easily adjusted to work only with the alternative format where edges are not duplicated.

Experiments are run from the console by the line 
 
java RunExperiments <Graph name> <memory> <colors>

<Graph name> is the name of the graph, graphs are stored in the folder Graphs.

<memory> is the maximum number of vertices/edgee/wedges that can be kept in main memory, see Triangle counting in streamed graphs via small vertex covers for details.

<colors> is the number of colors for running Doulion, i.e., the sparsification ratio is 1/colors, see "Colorful triangle counting and a MapReduce implementation" for more details.
