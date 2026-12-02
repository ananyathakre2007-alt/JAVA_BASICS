public class Dynamic_programming {
    public static void main() {
        System.out.println(Unique_paths(2,2));
    }

    static int Unique_paths(int m,int n){
        int[][] dp=new int[m][n];

        //Base case
        for(int i=0;i<m;i++){
            dp[i][0]=1;
        }
        for(int j=0;j<n;j++){
            dp[0][j]=1;
        }

        //fill the dp table
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){

                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[m-1][n-1];

    }


    static int Unique_paths_2(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        if (grid[0][0] == 1) {
            return 0;
        }

        dp[0][0] = 1;

       for(int i=0;i<m;i++){
           for(int j=0;j<n;j++){
               if(grid[i][j]==1){
                   dp[i][j]=0;
                   continue;
               }

               if(i>0){
                   dp[i][j]+=dp[i-1][j];
               }
               if(j>0){
                   dp[i][j]+=dp[i][j-1];
               }
           }
       }
        return dp[m-1][n-1];
    }

    static int min_paths(int[][] grid){
        int m=grid.length;
        int n=grid[0].length;

        int[][] dp=new int[m][n];

        dp[0][0]=grid[0][0];

        //first column
        for(int i=0;i<m;i++){
            dp[i][0]=dp[i-1][0]+grid[i][0];
        }

        //first row
        for(int j=0;j<n;j++){
            dp[0][j]=dp[0][j-1]+grid[0][j];
        }

        //Remaining cells
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){

                dp[i][j]=grid[i][j]+Math.min(dp[i-1][j],dp[i][j-1]);
            }
        }
        return dp[m-1][n-1];
    }




}
