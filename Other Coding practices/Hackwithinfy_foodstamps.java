import java.util.*;
public class Hackwithinfy_foodstamps {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        long[] v=new long[n];
        long[] d=new long[n];
        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b) -> Long.compare(b[0],a[0]));
        for(int i=0;i<n;i++){
            v[i]=sc.nextLong();
        }
        for(int i=0;i<n;i++){
            d[i]=sc.nextLong();
        }
        for(int i=0;i<n;i++){
            pq.add(new long[]{v[i],d[i]});
        }
        long ans=0;
        while(m>0 && !pq.isEmpty()){
            long[] arr=pq.poll();
            long points=arr[0];
            long reduction=arr[1];
            if(points<=0){
                break;
            }
            ans+=points;
            m--;
            points-=reduction;
            if(points>0){
                pq.add(new long[]{points,reduction});
            }
        }
        System.out.print(ans);

    }
    
}
