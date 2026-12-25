package Array;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Arrayss {
    Scanner scanner = new Scanner(System.in);

    public void traversal(int[] a) {
        for (int i = 0; i < a.length; i++)
            System.out.println("Index[" + i + "] = " + a[i]);


    }

    public void reverse_traversal(int[] a) {
        for (int i = a.length - 1; i >= 0; i--)
            System.out.println("Index[" + i + "] = " + a[i]);
    }

    public void input(int[] c) {
        System.out.println("Enter " + c.length + "elemnts:");

        for (int i = 0; i < c.length; i++) {
            c[i] = scanner.nextInt();
        }

    }

    public void update(int[] d, int index, int nvalue) {
        if (index < 0 || index >= d.length)
            System.out.println("index not found");
        else
            d[index] = nvalue;
    }

    public void updar(int[] d, int index, int nvalue) {
        if (index < 0 || index >= d.length)
            System.out.println("index not found");
        else
            d[index] = nvalue;

    }

    public void delet(int[] e, int index) {
        if (index < 0 || index >= e.length)
            System.out.println("index not found");
        else
            e[index] = 0;
    }

    public void shift_left_delet(int[] f, int index) {
        if (index < 0 || index >= f.length) {
            System.out.println("index not found");
            return;
        }
        for (int i = index; i < f.length - 1; i++) {
            f[i] = f[i + 1];
        }
        f[f.length - 1] = Integer.MIN_VALUE;

    }

    //***********************************************
    //a={4,6,8,9,7,1} s=7
    public int linearSearch(int[] a, int svalue) {
        for (int i = 0; i < a.length; i++) {
            if (svalue == a[i])
                return i;
        }
        return -1;
    }

    public int binarySearch(int[] a, int svalue, int findex, int lindex) {
            while (findex<=lindex) {
            int mid = (findex + lindex) / 2;
            if (svalue == a[mid])
                return mid;
            if (svalue > a[mid])
                findex = mid + 1;
            if (svalue < a[mid])
                lindex = mid - 1;
        }

        return -1;

    }
}

