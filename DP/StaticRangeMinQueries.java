import java.util.*;
public class StaticRangeMinQueries{
    public static int find(int x, int y, int[] stree, int root, int st, int end){
        if(x>end || y<st){
            return Integer.MAX_VALUE;
        }
        if(x<=st && y>=end){
            return stree[root];
        }
        int mid = (end+st)/2;
        int lmin = find(x,y,stree,2*root,st,mid);
        int rmin = find(x,y,stree,(2*root)+1,mid+1,end);
        return Math.min(lmin,rmin);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int newN = 1;
        while(newN<n){
            newN*=2;
        }
        int[] stree = new int[newN*2];
        Arrays.fill(stree, Integer.MAX_VALUE);
        for(int i = 0; i<n; i++){
            stree[newN+i]=sc.nextInt();
        }
        for(int i = newN-1; i>0; i--){
            stree[i]=Math.min(stree[2*i],stree[(2*i)+1]);
        }
        for(int i = 0; i<q; i++){
            int x = sc.nextInt();
            int y = sc.nextInt();
            System.out.print(find(x,y,stree,1,1,newN));
        }
        sc.close();
    }
}
