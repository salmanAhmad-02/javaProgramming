/**
 * TOH - Tower Of Hannoi (Exponential growth of steps : 2^n - 1)
 */
class TOH{
    public static void toh(int n, char src,char aux, char dsn){
        if(n == 1){
            System.out.println("Moving "+n+" disk form "+src+" to "+dsn);
            return;
        }
        toh(n-1,src, dsn, aux);
        System.out.println("Moving "+n+" disk form "+src+" to "+dsn);
        toh(n-1, aux, src,dsn);
    }
    public static void main(String[] args) {
        toh(4, 'A', 'B','C');
    }
}