import java.util.Arrays;

class main{

    public static int[] selectionsort(int[] a){
      
        int n = a.length;

        for(int i=0 ; i<n-1 ; i++){
            int min = i;
        for(int j=i+1 ; j<n ; j++){
             if(a[j] < a[min]){
                min = j;
             }
        }    
         
        if(min != i){
         int temp = a[i];
         a[i] = a[min];
         a[min] = temp;
        }
       }
       return a;
    }

    public static void main(String[] args) {

        int[] a = {7,1,5,4,3,2};


        System.out.println(Arrays.toString(selectionsort(a)));
    }
}