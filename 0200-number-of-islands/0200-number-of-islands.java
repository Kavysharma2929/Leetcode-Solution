class Solution {
    static void dfs(char[][] grid,int r,int c){
        if(r<0 || c<0 || r>=grid.length || c>= grid[0].length || grid[r][c]=='0' ){
            return;
        }
        grid[r][c]='0';
        dfs(grid,r-1,c); //up
        dfs(grid,r+1,c); //down
        dfs(grid,r,c-1); //right
        dfs(grid,r,c+1); //left
    }
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]== '1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
   
}




// class Solution {
//     public int numIslands(char[][] grid) {
//         int m=grid.length;
//         int n=grid[0].length;
//         int count=0;
//         boolean[][] vis=new boolean[m][n];
//         for(int i=0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(grid[i][j]=='1' && vis[i][j]==false){
//                     // bfs(i,j,grid,vis);
//                     dfs(i,j,grid,vis);
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
//     class pair{
//         int row;
//         int col;
//         pair(int row,int col){
//             this.row=row;
//             this.col=col;
//         }
//     }
//     void dfs(int i,int j,char[][] grid,boolean[][] vis){
//         int m=grid.length;
//         int n=grid[0].length;
//         vis[i][j]=true;
//         if(i+1 <= m-1 && grid[i+1][j]=='1' && vis[i+1][j] == false) dfs(i+1,j,grid,vis);
//         if(i-1 >= 0 && grid[i-1][j]=='1' && vis[i-1][j] == false)dfs(i-1,j,grid,vis);
//         if(j+1 <= n-1 && grid[i][j+1]=='1' && vis[i][j+1] == false)dfs(i,j+1,grid,vis);
//         if(j-1 >= 0 && grid[i][j-1]=='1' && vis[i][j-1] == false)dfs(i,j-1,grid,vis);
//     }
// }






//     void bfs(int i,int j,char[][] grid,boolean[][] vis){
//         int m=grid.length;
//         int n=grid[0].length;
//         Queue<pair> q=new LinkedList<>();
//         q.add(new pair(i,j));
//         vis[i][j]=true;
//         while(q.size()>0){
//             pair front =q.remove();
//             int row=front.row;
//             int col=front.col;
//             //up
//             if((row-1)>=0){
//                 if(grid[row-1][col]=='1' && vis[row-1][col]==false){
//                     q.add(new pair(row-1,col));
//                     vis[row-1][col]=true;
//                 }
//             }
//             //down
//             if((row+1)<m){
//                 if(grid[row+1][col]=='1' && vis[row+1][col]==false){
//                     q.add(new pair(row+1,col));
//                     vis[row+1][col]=true;
//                 }
//             }
//             //right
//             if((col+1)<n){
//                 if(grid[row][col+1]=='1' && vis[row][col+1]==false){
//                     q.add(new pair(row,col+1));;
//                     vis[row][col+1]=true;
//                 }
//             }
//             //left
//             if((col-1)>=0){
//                 if(grid[row][col-1]=='1' && vis[row][col-1]==false){
//                     q.add(new pair(row,col-1));;
//                     vis[row][col-1]=true;
//                 }
//             }
//         }
//     }
// }