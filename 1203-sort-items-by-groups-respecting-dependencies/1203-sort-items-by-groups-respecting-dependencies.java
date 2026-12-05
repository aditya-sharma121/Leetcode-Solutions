class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Assign separate groups to -1 items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        int total = m;

        List<Integer>[] groupGraph = new ArrayList[total];
        List<Integer>[] itemGraph = new ArrayList[n];

        List<Integer>[] groupItems = new ArrayList[total];

        int[] groupIndegree = new int[total];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < total; i++) {
            groupGraph[i] = new ArrayList<>();
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
            groupItems[group[i]].add(i);
        }

        // Step 2: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int j : beforeItems.get(i)) {

                if (group[i] == group[j]) {

                    itemGraph[j].add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph[group[j]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 3: Sort groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, total);

        if (groupOrder.size() != total) {
            return new int[0];
        }

        // Step 4: Sort items inside each group
        List<Integer> ans = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems[g];

            List<Integer> itemOrder =
                topoSort(itemGraph, itemIndegree, n, items);

            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            ans.addAll(itemOrder);
        }

        // Step 5: Convert ArrayList to array
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }

    // Topological Sort for all nodes
    public List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int size) {

        List<Integer> result = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        return result;
    }

    // Topological Sort for selected items of a group
    public List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree,
        int size, List<Integer> items) {

        List<Integer> result = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int node : items) {
            if (indegree[node] == 0) {
                q.add(node);
            }
        }

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        return result;
    }
}