public class ClockRotation {

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int p=-6;
        
        p = p%arr.length;
        if(p<0){
            p=p+arr.length;
        }

        for (int i = 0; i < p; i++) {
            int k = arr[0];
            for (int j = 0; j < arr.length - 1; j++) {
                arr[j] = arr[j + 1];
            }
            
            arr[arr.length - 1] = k;

        }
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + " ");
        }


    }
}

