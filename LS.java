public class LS {
    public static void main(String[] args){
        int[] a = {5,8,2,9,1};

        int key = 9, index = -1;
        for(int i =0;i<a.length;i++){
            if(a[i] == key){
                index = i;
                break;
            }
        }
        System.out.println(index == -1 ? "Not found" : "found at index " + index );
    }
}
