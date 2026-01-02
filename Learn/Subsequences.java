import java.util.ArrayList;

class Subseq {
    public void print(int idx, ArrayList<Integer> ds, int arr[], int n){
        if(idx == n){
            for(int i = 0; i < ds.size(); i++){
                System.out.print(ds.get(i) + " ");
            }
            System.out.println();
            return;
        }

        ds.add(arr[idx]);
        print(idx+1, ds, arr, n);
        ds.removeLast();
        print(idx+1, ds, arr, n);
    }
}

public class Subsequences{
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};

        Subseq obj = new Subseq();
        ArrayList<Integer> ds = new ArrayList<>();
        obj.print(0, ds, arr, 5);
    }
}