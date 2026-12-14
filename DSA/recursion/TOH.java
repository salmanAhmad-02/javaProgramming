/**
 * TOH - Tower Of Hannoi (Exponential growth of steps : 2^n - 1)
 */
class TOH{
    public static void toh(int disks, char src,char aux, char dsn){
        if(disks == 1){
            System.out.println("Moving "+disks+" disk form "+src+" to "+dsn);
            return;
        }
        toh(disks-1,src, dsn, aux);
        System.out.println("Moving "+disks+" disk form "+src+" to "+dsn);
        toh(disks-1, aux, src,dsn);
    }
    public static void main(String[] args) {
        toh(4, 'A', 'B','C');
    }
}