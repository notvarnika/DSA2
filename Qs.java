import java.util.Arrays;

public class Qs {
private static void sort(int []a, int low, int hi){
    if(low>=hi)return;
    int s = low;
    int e = hi;
    int m = s+(e-s)/2;
    int pivot = a[m];
while (s<=e){
while (a[s]<pivot){
    s++;
}
while (a[e]>pivot){
    e--;
}
if(s<=e){
    swap(a,s,e);
    s++;e--;
}
}
sort(a,low,e);
sort(a,s,hi);
}

static void swap(int[]a, int i, int k){
    int temp = a[i];
    a[i]=a[k];
    a[k]=temp;
}

public static void main (String[] args){
int [] a = {24,545,55466,676,3,43,454,87};
sort(a,0,a.length-1);
    System.out.println(Arrays.toString(a));

    }
}
