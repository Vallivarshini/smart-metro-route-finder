import java.util.*;

class Dijkstra {

    static void shortestPath(Graph graph, String source, String destination) {

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        for (String station : graph.adjList.keySet()) {
            dist.put(station, Integer.MAX_VALUE);
        }

        dist.put(source, 0);

        PriorityQueue<String> pq =
                new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.add(source);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Graph.Edge edge : graph.adjList.get(current)) {
                int newDist = dist.get(current) + edge.weight;

                if (newDist < dist.get(edge.dest)) {
                    dist.put(edge.dest, newDist);
                    parent.put(edge.dest, current);
                    pq.add(edge.dest);
                }
            }
        }

        // Print result
        if (!dist.containsKey(destination) || dist.get(destination) == Integer.MAX_VALUE) {
            System.out.println("No route available.");
            return;
        }

        System.out.println("Shortest Distance: " + dist.get(destination));

        // Print path
        Stack<String> path = new Stack<>();
        String step = destination;
        while (step != null) {
            path.push(step);
            step = parent.get(step);
        }

        System.out.print("Path: ");
        while (!path.isEmpty()) {
            System.out.print(path.pop());
            if (!path.isEmpty()) System.out.print(" -> ");
        }
        System.out.println();
    }
}

