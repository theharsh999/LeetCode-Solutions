class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }
        int indeg[] = new int[numCourses];
        int order[] = new int[numCourses];

        for(int p[]: prerequisites){
            adj.get(p[1]).add(p[0]);
            indeg[p[0]]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i=0; i<indeg.length; i++){
            if(indeg[i] == 0){
                q.add(i);
            }
        }

        int idx = 0;
        while(!q.isEmpty()){
            int curr = q.remove();
            order[idx++] = curr;

            for(int next: adj.get(curr)){
                if(--indeg[next] == 0){
                    q.add(next);
                }
            }
        }
        return (idx != numCourses) ? new int[0] : order;
    }
}