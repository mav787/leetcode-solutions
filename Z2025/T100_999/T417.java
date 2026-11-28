package Z2025.T100_999;

import java.util.*;

public class T417 {
    class Solution {
        public List<List<Integer>> pacificAtlantic(int[][] heights) {
            int m = heights.length, n = heights[0].length;

            Queue<int[]> pacific = new LinkedList<>();
            Queue<int[]> atlantic = new LinkedList<>();



            for(int i = 0; i < m; i++){
                pacific.offer(new int[]{i, 0});
                atlantic.offer(new int[]{i, n - 1});
            }

            for(int j = 1; j < n; j++){
                pacific.offer(new int[]{0, j});
                atlantic.offer(new int[]{m - 1, j - 1});
            }

            int[][] res = new int[m][n];
            bfs(pacific, heights, res);
            bfs(atlantic, heights, res);

            List<List<Integer>> ret = new ArrayList<>();
            for(int i = 0; i < m; i++){
                for(int j = 0; j < n; j++){
                    if(res[i][j] == 2){
                        ret.add(Arrays.asList(i, j));
                    }
                }
            }
            return ret;
        }

        private void bfs(Queue<int[]> queue, int[][] heights, int[][] res){
            int m = heights.length, n = heights[0].length;
            boolean[][] visited = new boolean[m][n];
            int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

            // Mark all starting cells as visited.
            for (int[] point : queue) {
                visited[point[0]][point[1]] = true;
            }

            while(!queue.isEmpty()){
                int[] curr = queue.poll();
                int x = curr[0], y = curr[1];

                res[x][y]++;

                for(int[] dir : dirs){
                    int newx = x + dir[0];
                    int newy = y + dir[1];

                    if(newx < 0 || newx >= m || newy < 0 || newy >= n || visited[newx][newy] || heights[newx][newy] < heights[x][y]){
                        continue;
                    }

                    visited[newx][newy] = true;
                    queue.offer(new int[]{newx, newy});
                }
            }
        }
    }
}
