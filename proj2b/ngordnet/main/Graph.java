package ngordnet.main;

import java.util.*;

public class Graph<T>{

    private HashMap graph = new HashMap<Node, TreeMap<Integer, String>>();
    private HashMap graphStr = new HashMap<String, Node>();
    private HashMap graphID = new HashMap<Integer, ArrayList<Node>>();

    protected class Node {
        //int key;
        ArrayList<Integer> idList;
        String value;

        ArrayList<Node> children;

        private Node (int k, String v) {
            //key = k;
            children = new ArrayList<Node>();
            idList = new ArrayList<Integer>();
            idList.add(k);
            value = v;
        }


    }

    public void Graph(){ //constructor
        this.graph = new HashMap<Node, TreeMap<Integer, String>>();
        this.graphStr = new HashMap<String, Node>();
        this.graphID = new HashMap<Integer, ArrayList<Node>>();
    }

    public void printChildList(ArrayList<Node> list){
        for (Node node: list){
            System.out.println(node.value);
        }
    }

    public ArrayList<Node> getNodesbyID(int ID){
        return (ArrayList<Node>) this.graphID.get(ID);
    }

    public ArrayList<String> findAllChildren(String key){
        Node word = (Node) this.graphStr.get(key);
        ArrayList<String> children = new ArrayList<>();
        DFS(word, children);
        return children;
    }

    public void DFS(Node node, ArrayList<String> list){
        list.add(node.value);
        for (Node child: node.children){
            DFS(child, list);
        }

    }
    public void createNodeKV(int key, String value){ //creates Node with k-v as param
        Node n = new Node(key, value);
        graph.put(n, new TreeMap<Integer, String>());

    }

    public void createNode(Node node){ //creates Node as the whole node (which is a k-v) as a param
        graph.put(node, new TreeMap<Integer, String>());

    }

    public void createNode(int ID, String word){
        Node node;
        if (!nodeExists(word)) {
            node = new Node(ID, word);
            graphStr.put(word, node);
        }
        else {
            node = (Node) graphStr.get(word);
            node.idList.add(ID);

        }

        if (graphID.containsKey(ID)){
            ArrayList<Node> list =  (ArrayList<Node>) graphID.get(ID);
            list.add(node);
        } else {
            ArrayList<Node> lst = new ArrayList<>();
            lst.add(node);
            graphID.put(ID, lst);
        }
    }

    public boolean nodeExists(String key){
        return graphStr.containsKey(key);
    }

    public Node getNode(String word){
        return (Node) graphStr.get(word);
    }

    public void printNode(String word){
        if (nodeExists(word)){
            Node node = getNode(word);
            printNode(node);
        }
    }

    public void printNode(Node node){
        System.out.println();
        System.out.println("Name: " + node.value);
        System.out.println("IDs: ");
        for (Integer id: node.idList) {
            System.out.print(id + " ");
        }
        /*System.out.println("Children: ");
        for (Node child: node.children) {
            System.out.print(child. + " ");
        }*/
        System.out.println();

    }

    /*
    public void addEdge(Node src, Node des){
        if (!graph.containsKey(src)){
            createNode(src);
        }
        if (graph.containsKey(src) && !graph.containsKey(des)){
            createNode(des);
        }
        if (graph.containsKey(src) && graph.containsKey(des)){
            graph.put(src, des); //want to find a method of treeset that inserts des node
        }

     */























    public void addEdge2(T source, T destination){
       LinkedList<T> list = new LinkedList<>();
        if (!graph.containsKey(source)){ //creates source if doesnt exist
            createVertex(source);
        }
        if (graph.containsKey(source) && graph.containsKey(destination)){//connects existing source with destination if both exist
            LinkedList<T> l = (LinkedList<T>) graph.get(source);
            l.addLast(destination);
        }
        if (graph.containsKey(source) && !graph.containsKey(destination)){ //creates destination and connects source with destination
            createVertex(destination);
            LinkedList<T> ll = (LinkedList<T>) graph.get(source);
            ll.addLast(destination);
        }

    }

    public void createVertex(T vertex){
        graph.put(vertex, new LinkedList<T>());

    }


}
