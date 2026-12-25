package CircularlyLinkedList;

import CircularyLinkedList.CircularlyLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> clist=new CircularlyLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(2);
        clist.addFirst(3);
        clist.addLast(5);
        clist.addFirst(6);
        clist.addLast(4);  //   6 3 2 1 5 4
        System.out.println(clist.getFirst());//6
        System.out.println(clist.getLast());//4
        clist.removeFirst();
        clist.removelast(); //3 2 1 5
        clist.display();  //3-->2-->1-->5--> go first 3
        clist.rotate();
        clist.display();//2-->1-->5-->3--> go first 2






    }
}