class Pair{
    int first;
    int second;
    Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public boolean isValid(int i, int j, int n, int m){
        if(i<0 || i >= n || j<0 || j >= m){
            return false;
        }
        return true;
    }

    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int time = 0, fresh = 0;
        Queue<Pair> q = new ArrayDeque<>();
        for(int i = 0; i<n ; i++){
            for(int j=0; j<m; j++ ){
                if(grid[i][j] == 2){
                    q.offer(new Pair(i, j));
                    grid[i][j] = 0;
                } else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        int x[] = {-1, 1, 0, 0};
        int y[] = {0, 0, -1, 1};
        while(!q.isEmpty() && fresh>0){
            int s = q.size();
            while(s-- > 0){
                Pair p = q.poll();
                int i = p.first;
                int j = p.second;
                for(int k = 0; k<4; k++){
                    int row = i + x[k];
                    int col = j + y[k];
                    if(isValid(row, col, n, m) && grid[row][col] == 1){
                        q.offer(new Pair(row, col));
                        grid[row][col] = 0;
                        fresh--;
                    }
                }
            }
            time++;
        }
        if(fresh>0){
            return -1;
        }
        return time;
    }
}