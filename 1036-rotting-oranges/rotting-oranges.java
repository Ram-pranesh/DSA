public class Pair{
    int r, c;
    Pair(int r, int c){
        this.r = r;
        this.c = c;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        
        int n = 0;
        int r = grid.length, c = grid[0].length;
        int[][] vis = new int[r][c];
        int freshOranges = 0;
        Queue<Pair> q = new LinkedList<>();
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(grid[i][j] == 2) q.add(new Pair(i,j));
                if(grid[i][j] == 1) freshOranges++;
            }
        }
        if(freshOranges == 0) return 0;
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int s = q.size();
            n++;
            for(int i=0;i<s;i++){
                int row = q.peek().r;
                int col = q.peek().c;
                q.poll();
                for(int j=0; j<4; j++){
                    int nrow = drow[j]+row;
                    int ncol = dcol[j]+col;
                    if(nrow>=0 && nrow<=r-1 && ncol>=0 && ncol<=c-1 && grid[nrow][ncol] == 1 && vis[nrow][ncol] == 0){
                        q.offer(new Pair(nrow, ncol));
                        vis[nrow][ncol] = 1;
                        freshOranges--;
                    }
                }
            }
        }
        
    return (freshOranges == 0)? n-1: -1;
    
    }
}