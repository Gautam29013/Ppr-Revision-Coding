public class try_catch {
    public static void main(String[] args) {
        int a = 1000;
        int b = 0;
        
        try{
            int c = a/b;
            System.out.println("Result: " + c);
        }
        catch(Exception e){
            System.out.println("we failed to divide.reson: " + e);
            System.out.println(e);
        }
        System.out.println("End of the program");
    }
}