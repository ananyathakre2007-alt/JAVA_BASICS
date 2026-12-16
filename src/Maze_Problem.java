import java.util.*;
public class Maze_Problem {
    public static void main(String[] args) {
        ArrayList<String> ans =MazePathDiagonal("",3,3);
        System.out.println(ans);


    }

    static int Maze(int r,int c){
        if(r==1 || c==1){
            return 1;
        }
        int left = Maze(r-1,c);
        int right= Maze(r,c-1);
        return left+right;
    }

    static void MazePath(String s,int r,int c){
        if(r==1 && c==1){
            System.out.println(s);;
        }
        if(r>1){
              MazePath(s +'D',r-1,c);
        }
        if(c>1){
             MazePath(s+'R',r,c-1);
        }
    }

    static ArrayList<String> MazePath2(String s,int r ,int c){
        if(r==1 || c==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(s);
            return list;
        }

        ArrayList<String> left=new ArrayList<>();
        ArrayList<String> right = new ArrayList<>();

        if(r>1){
            left = MazePath2(s +'D',r-1,c);
        }
        if(c>1){
           right = MazePath2(s+'R',r,c-1);
        }
        left.addAll(right);
        return left;
    }

    static ArrayList<String> MazePath3(String s,int r ,int c){
        if(r==1 || c==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(s);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if(r>1){
            ans.addAll( MazePath3(s +'D',r-1,c));
        }
        if(c>1){
            ans.addAll(MazePath3(s+'R',r,c-1));
        }
        return ans;
    }

    static ArrayList<String> MazePathDiagonal(String s,int r ,int c){
        if(r==1 && c==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(s);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if(r>1){
            ans.addAll( MazePathDiagonal(s +'V',r-1,c));
        }
        if(r>1 && c>1){
            ans.addAll(MazePathDiagonal(s+"D",r-1,c-1));
        }
        if(c>1){
            ans.addAll(MazePathDiagonal(s+'H',r,c-1));
        }
        return ans;
    }


}
