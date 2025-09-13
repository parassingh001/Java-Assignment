public class RightTriangle {
    public static void main(String[] args) {
        int i,j,k,l;
        for (i = 1; i <= 5; i++) {
            l = i;
            for (k = 1; k <= i; k++) {
                System.out.print( "*");
                l = l + 4 - (k - 1);
            }
            System.out.println();
        }}
}