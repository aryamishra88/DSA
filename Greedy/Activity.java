
package Greedy;
import java.util.*;
//O(n)

public class Activity {
    public static void main(String args[]){
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};
        // end time basis sorted
        int maxAct=1;
        ArrayList<Integer> ans=new ArrayList<>();
        ans.add(0);
        int lastend=end[0];
        for(int i=1;i<end.length;i++){
            if(start[i]>=lastend){
                //select activity
                maxAct++;
                lastend=end[i];
                ans.add(i);
            }
        }
        System.out.println("Maximum activites "+maxAct);
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");
        }


    }
    
}
