import jdk.dynalink.linker.LinkerServices;

import java.util.Arrays;

public class Ms {
    private static class Node{
        int data; Node next;
        Node(int data){
            this.data= data;
            this.next=null;
        }
    }
    private static Node head;
   private static void sort(int []a){
       if(a.length<=1)return;
        int n = a.length;
        int m = n/2;
        int []a1 = Arrays.copyOfRange(a,0,m);
        int [] a2 = Arrays.copyOfRange(a,m,n);
        sort(a1);
       sort(a2);
        merge(a1,a2,a1.length,a2.length, a);
    }
    private static void merge(int[]a1, int[]a2, int l1, int l2, int [] a){
       int m =0, k=0,l=0;
        while(m<l1 && k<l2){
            if(a1[m]<a2[k]){
                a[l++]=a1[m++];
            } else {
                a[l++]= a2[k++];
            }
        }
        while (m<l1){
            a[l++]=a1[m++];
        }
        while (k<l2){
           a[l++]=a2[k++];
        }
   }
   Node mergeList(Node head1, Node head2){

        Node ans = new Node(-1);
        Node anstail = ans;
        while (head1!=null&& head2!=null){
            if(head1.data<=head2.data){
                anstail.next=new Node(head1.data);
                head1= head1.next;
            }else {
                anstail.next=new Node(head2.data);
                head2=head2.next;
            }
            anstail = anstail.next;
        }
        while (head1!=null){
            anstail.next=new Node(head1.data);
            head1= head1.next;
            anstail = anstail.next;
        }
        while (head2!=null){
            anstail.next=new Node(head2.data);
            head2=head2.next;
            anstail = anstail.next;
        }
        Node t1 = ans;
        ans = ans.next;
        t1.next=null;
        return ans;
   }
   Node sortList(Node head){
        return mergeSort(head);
   }
    Node mergeSort(Node head){
    if(head==null||head.next==null)return head;
    Node slow = head;
    Node fast = head;
    Node prev = null;
    while (fast!=null&& fast.next!=null){
        prev=slow;
        slow=slow.next;
        fast= fast.next.next;
    }
    prev.next=null;
    Node head1 = mergeSort(head);
    Node head2 = mergeSort(slow);
    Node ans = mergeList(head1, head2);
    return  ans;
    }


   public static void main(String[] args) {
       int [] a= {45,64,8,76,2,56,86,9};
        sort(a);
       System.out.println(Arrays.toString(a));;

          }
}
