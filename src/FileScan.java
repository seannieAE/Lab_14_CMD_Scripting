public class FileScan {
    public static void main(String[] args) {
        System.out.println("Run this on CMD");
        if (args.length>0);{
            for (int i=0;i<args.length;i++){
                System.out.println("Argument "+ i +" is "+ args[i]);
            }
        }
    }
}