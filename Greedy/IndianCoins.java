package Greedy;
import java.util.*;
public class IndianCoins {
    public static int change(Integer []coins,int amount){
        Arrays.sort(coins,Comparator.reverseOrder());
        int count=0;
        for(int i=0;i<coins.length;i++){
            // if(coins[i]<=amount){
                while(coins[i]<=amount){
                    count++;
                    amount-=coins[i];

                }
            // }

        }
        return count;
    }
    public static void main(String args[]){
        Integer coins[]={2000,500,100,50,20,10,5,2,1};
        int amount=590;
        int ans=change(coins, amount);
        System.out.println(ans);
    }
}
