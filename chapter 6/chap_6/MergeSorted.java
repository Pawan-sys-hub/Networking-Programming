import java.util.Arrays;

public class MergeSorted {
    public static void main(String[] args) {
        int[] arr1 = {1,3,5,7,9};
        int [] arr2 = {2,4,6,8,10};

        int total = arr1.length + arr2.length;

        int [] merged = new int[total];
        int index =0;   

        for(int i =0; i<arr1.length; i++ ){

            merged[index] = arr1[i];
            index++;
        }

        for(int i =0; i<arr2.length; i++ ){

            merged[index] = arr2[i];
            index++;
        }
               
        Arrays.sort(merged);
        System.out.println(Arrays.toString(merged));


        }
}
