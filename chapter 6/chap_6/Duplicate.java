import java.lang.reflect.Array;
import java.util.Arrays;

public class Duplicate {
    public static void main(String[] args) {
        int [] originalArray = {4,4,5,5,4,3,2,1};
        int length = originalArray.length;

        int [] temp = new int[length];
        int newIndex =0;

        for(int i=0; i<length;i++){
            boolean isDuplicate = false;
            for(int j =0; j<newIndex; j++){
                if(originalArray[i] == temp[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(isDuplicate){
                continue;
            }else{
                temp[newIndex] = originalArray[i];
                newIndex++;
            }
        }

        System.out.println(Arrays.toString(temp));

        // System.out.println(
        //     Arrays.toString(
        //         Arrays.copyOf(temp, newIndex)
        //     )
        // );
    }
}
