package Greedy;
import java.util.*;

public class FractionalKnapsack {
    public static void main(String args[]){
        int[]value={60,100,120};
        int wt[]={10,20,30};
        double arr[][]=new double[value.length][2];
        for(int i=0;i<value.length;i++){
            arr[i][0]=i;
            arr[i][1]=(double)value[i]/wt[i];
        }
        int capacity=50;
        int maxVal=0;
        Arrays.sort(arr,Comparator.comparingDouble(o->o[1]));
        for(int i=value.length-1;i>=0;i--){
            int idx=(int)arr[i][0];
            if(wt[idx]<=capacity){
                maxVal+=arr[i][1]*wt[idx];
                capacity-=wt[idx];
                System.out.println(maxVal);
            }else{
                maxVal+=capacity*arr[i][1];
                System.out.println(maxVal);
                break;
            }

            
        }
        System.out.println(maxVal);

    }
    
}
