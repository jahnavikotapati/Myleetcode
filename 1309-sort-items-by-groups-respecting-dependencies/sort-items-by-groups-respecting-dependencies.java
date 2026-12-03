
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign a unique group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create group and item graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 3: Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: create item dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: create group dependency
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Group items by their group ID
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Step 5: Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Topological sort items within each group
        List<Integer> result = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems.get(g);

            Queue<Integer> queue = new LinkedList<>();

            for (int item : items) {
                if (itemIndegree[item] == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {

                int curr = queue.poll();

                result.add(curr);
                count++;

                for (int next : itemGraph.get(curr)) {

                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            // Cycle detected inside this group
            if (count != items.size()) {
                return new int[0];
            }
        }

        // Convert result to int[]
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {

            int curr = queue.poll();

            order.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}
