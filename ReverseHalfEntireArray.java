class ReverseHalfEntireArray {

    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5};
        int k = 4;
        int temp;

        // Reverse first half (0 to k-1)
        int i = 0;
        int j = k - 1;
        while(i < j)
        {
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        // Reverse second half (k to end)
        i = k;
        j = arr.length - 1;
        while(i < j)
        {
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        // Reverse entire array
        i = 0;
        j = arr.length - 1;
        while(i < j)
        {
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        // Print array
        for(int x=0; x<arr.length; x++)
        {
            System.out.print(arr[x] + " ");
        }
    }
}