public class sumavg {
    public static void main(String[] args){
        int a[] ={10,20,30,40,50};
        int sum = 0;
        for(int x:a){
            sum = sum+x;
        }
        double avg = (double)sum/a.length;
        System.out.println("Sum =" +sum);
        System.out.println("AVG = " +avg);
    }
}
