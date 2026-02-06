import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Graph graph = new Graph();

       // Add real metro stations
        graph.addStation("RajivChowk");
        graph.addStation("KashmereGate");
        graph.addStation("CentralSecretariat");
        graph.addStation("MandiHouse");
        graph.addStation("NewDelhi");

// Add routes with distance/time as weights
        graph.addRoute("RajivChowk", "NewDelhi", 2);
        graph.addRoute("RajivChowk", "MandiHouse", 1);
        graph.addRoute("MandiHouse", "CentralSecretariat", 2);
        graph.addRoute("CentralSecretariat", "KashmereGate", 4);
        graph.addRoute("NewDelhi", "KashmereGate", 5);


        System.out.print("Enter Source Station: ");
        String source = sc.next();

        System.out.print("Enter Destination Station: ");
        String destination = sc.next();

        Dijkstra.shortestPath(graph, source, destination);
    }
}
