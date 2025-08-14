package interview;

import java.util.Arrays;
import java.util.HashMap;

/**
 * 高德二面
 * 给定一个数组和一个目标数,返回两者和为目标数的下标.要求满足要求的两个数相邻最近
 * @author 齐军林
 * @date 2021/12/15 11:22 上午
 */
public class GaoDe {
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,5,5,5,5,5,5,5,5,2,6,8};
        int target=7;
        GaoDe g = new GaoDe();
        System.out.println(Arrays.toString(g.solution(arr, target)));
    }

    // arr = [1,2,3,5,5,5,5,5,5,5,5,5,2,6,8]  target=7

    public int[] solution(int[] arr,int target){
        int[] res=new int[2];
        HashMap<Integer,Integer> map=new HashMap();
        map.put(arr[0],0);
        int length=arr.length;
        for(int i=1;i<arr.length;i++){
            if(map.get(target-arr[i])!=null){
                if(i-map.get(target-arr[i])<length){
                    res[0]=map.get(target-arr[i]);
                    res[1]=i;
                    length=i-map.get(target-arr[i]);
                }
            }
            map.put(arr[i],i);
        }
        return res;


    }
}
