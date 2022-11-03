package ngordnet.main;

import edu.princeton.cs.algs4.In;

import java.util.*;

public class WordNet {
    private Graph graph;

    public WordNet(String synsets, String hyponyms) {
        //parses through the first file, adds integer as a key string representation as value e.g 0 : action
        In line1 = new In(synsets);
        String readed1 = line1.readLine();
        graph = new Graph();
        while (readed1 != null) {
            String[] splitList = readed1.split(",");
            int intKey = Integer.parseInt(splitList[0]);
            String word = splitList[1];
            String[] words = splitList[1].split(" ");
            for (String name : words) {
                graph.createNode(intKey, name);
                //graph.printNode(name);
            }
            readed1 = line1.readLine();
        }

        In line2 = new In(hyponyms);
        String readed2 = line2.readLine();
        while (readed2 != null) {
            String[] splitList = readed2.split(",");
            int parentID = Integer.parseInt(splitList[0]);
            ArrayList<Graph.Node> parents = graph.getNodesbyID(parentID);
            ArrayList<Graph.Node> allChildren = new ArrayList<>();
            int childID;
            for (int i = 1; i < splitList.length; i++) {
                childID = Integer.parseInt(splitList[i]);
                ArrayList<Graph.Node> childIDList = graph.getNodesbyID(childID);
                allChildren.addAll(childIDList);
            }
            for (Graph.Node parent : parents) {
                parent.children.addAll(allChildren);
            }

            readed2 = line2.readLine();
        }


    }

    public String getHyponyms(List<String> words){
        HashSet<String> allWords = new HashSet<>();

        allWords.addAll(graph.findAllChildren(words.get(0)));

        HashSet<String> set;
        for (int i = 1; i < words.size(); i++){
            set = new HashSet<String>();
            set.addAll(graph.findAllChildren(words.get(i)));
            allWords.retainAll(set);
        }

        return formatList(allWords);
    }

    public String formatList(HashSet<String> wordSet) {
        ArrayList<String> wordList = new ArrayList<>(wordSet);
        wordList.sort(String::compareToIgnoreCase);

        String words = "";

        for (int i = 0; i < wordList.size() - 1; i++) {
            words += wordList.get(i) + ", ";
        }
        if (!wordList.isEmpty()) {
            words += wordList.get(wordList.size() - 1);
        }



        return "[" + words +"]";

    }
        /*
        HashMap wordToWord = new HashMap<Integer, Integer>();
        In line2 = new In(hyponyms);
        String readed2 = line2.readLine();
        while (readed2 != null) {
            String[] splitList = readed2.split(",");
            int parent = Integer.parseInt(splitList[0]);
            ArrayList<Integer> children = new ArrayList<>();
            for (int i = 1; i <= splitList.length; i++) {
                children.add(Integer.valueOf(splitList[i]));
            }
        }*/






/*



        HashMap intToKey = new HashMap<Integer, String>();
        In line1 = new In(synsets);
        String readed1 = line1.readLine();
        while (readed1 != null){
            String[] splitList = readed1.split(",");
            int intKey = Integer.parseInt(splitList[0]);
            String word = splitList[1];
            intToKey.put(intKey, word);
            graph.createNodeKV(word, );
            readed1 = line1.readLine();
        }
        //parses through the second file, adds integers as a key and LinkedList of integers as value e.g 5 : 6, 7
        HashMap wordToWord = new HashMap<Integer, Integer>();
        In line2 = new In(hyponyms);
        String readed2 = line2.readLine();
        while (readed2 != null){
            String[] splitList = readed2.split(",");
            int parent = Integer.parseInt(splitList[0]);
            LinkedList<Integer> children = new LinkedList<>();
            for (int i = 1; i <= splitList.length; i ++) {
                children.addLast(Integer.valueOf(splitList[i]));


            }
            wordToWord.put(parent, children);//access the value of the int parent in built hashMap
            graph.createNodeKV(parent, intToKey.get(parent));
            graph.createNodeKV(children, ); //acess the value of the int children in built hashMap
            graph.addEdge(parent, children);
            readed2 = line2.readLine();
            graph.createNodeKV(parent, (String) intToKey.get(parent));

            graph.addEdge2(parent, children);
        }*/




    //create adj
    //LinkedList<Integer> wn = new LinkedList<>();


    //graph helper functions
}
