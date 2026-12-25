package Array;

import javax.xml.transform.sax.SAXSource;
import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Arrayss arr = new Arrayss();
        int[] num = {3, 7, 9, 8 ,4, 2, 12};
        // int []nums = new int[5];
    Arrays.sort(num);
    arr.traversal(num);

        int result = arr.binarySearch(num, 12, 0,num.length-1);

        if(result !=-1)
            System.out.println("Value dound at index:"+ result);
        else
        System.out.println("Value not found");
    }
}

        //arr.traversal(num);
       // System.out.println("..........................");
      //  arr.reverse_traversal(num);


/*arr.input(nums);
arr.traversal(nums);

arr.update(num,3,77);
arr.traversal(num);

arr.delet(num,1);
arr.traversal(num);

arr.shift_left_delet(num, index:7);
arr.traversal(num);


        /*  System.out.println("test");*/
       /* int[] num = {3, 7, 8, 4, 9};
        int[] nums = new int[5];
        arr.traversal(num);
        arr.reverse_traversal(num);
       // System.out.println(Arrays.toString(num));
*/
       /* for(int e : num)
            System.out.println(e);*/
/*int [] a = {2,4,10,5};
for(int i = 0 ;i<a.length;i++){
    System.out.println(a[i]);
}
for(int i = a.length-1;i>=0;i--){
    System.out.println(a[i]);
}
    }
}
*/









