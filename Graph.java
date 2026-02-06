import java.util.*;

class Graph {
    Map<String, List<Edge>> adjList = new HashMap<>();

    static class Edge {
        String dest;
        int weight;

        Edge(String dest, int weight) {
            this.dest = dest;
            this.weight = weight;
        }
    }

    void addStation(String station) {
        adjList.putIfAbsent(station, new ArrayList<>());
    }

    void addRoute(String src, String dest, int weight) {
        adjList.get(src).add(new Edge(dest, weight));
        adjList.get(dest).add(new Edge(src, weight)); // undirected
    }
}
