public class Smallarge {
    public static void main(String[] args){
        int a[] = {10,20,30,40,50};
        int max = a[0],min = a[0];
        for(int x : a){
            if(x>max)
                max = x;
            if(x<min)
                min = x;
        }
        System.out.println("largest " +max + " smallest " +min);
    }
}
