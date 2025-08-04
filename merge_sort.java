import java.util.*;

public class merge_sort {
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void mergeSort(int arr[],int low, int high){
        if(low>=high){
            return;
        }
        int mid = (low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    public static void merge(int arr[],int low,int mid,int high){
        int temp[] = new int[high-low+1];
        int i=low;
        int j=mid+1;
        int k=0;

         while(i<=mid && j<=high){
            if(arr[i]==arr[j]){
                temp[k]=arr[i];
                i++;
                k++;
            }
            else{
                temp[k]= arr[j];
                j++;
                k++;
                }
                
            }
            while(i<=mid){
                temp[k++]=arr[i++];

            }
            while(j<=high){
                temp[k++]=arr[j++];
            }
            //for original array
            for(k=0,i=low;i<temp.length;i++,k++){
                arr[i]=temp[k];

            }

     }
    

    public static void main(String[] args){
        int arr[]={2,4,5,3,6,4,8};
        mergeSort(arr,0,arr.length-1);
       printarr(arr);
    }

}