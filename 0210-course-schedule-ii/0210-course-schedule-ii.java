class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int order[] = new int[numCourses];
        int indeg[] = new int[numCourses];
        int idx = topSort(prerequisites, order, indeg);
        if (idx != numCourses) {
            return new int[0];
        } else {
            return order;
        }
    }

    public void calcInDeg(int[][] prerequisites, int[] indeg) {
        for (int i = 0; i < prerequisites.length; i++) {
            indeg[prerequisites[i][0]]++;
        }
    }

    public int topSort(int[][] prerequisites, int order[], int indeg[]) {
        calcInDeg(prerequisites, indeg);
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        int idx = 0;
        while (!q.isEmpty()) {
            int curr = q.remove();
            order[idx++] = curr;

            for (int i = 0; i < prerequisites.length; i++) {
                if (prerequisites[i][1] == curr) {
                    indeg[prerequisites[i][0]]--;
                    if (indeg[prerequisites[i][0]] == 0) {
                        q.add(prerequisites[i][0]);
                    }
                }

            }
        }
        return idx;
    }
}