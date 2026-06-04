public class exception {
    static void checkNumber() throws Exception { // tell that chances of error is possible
        System.out.println("Inside checkNumber()");
        // int n=5/0;
        throw new Exception("Manually thrown exception!");// custom error msg passed
    }

    public static void main(String[] args) {
        try {
            checkNumber();   // Exception propagated to main()
        }
        catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage()); // dusplay the custom error message
        }

        System.out.println("Program continues...");
    }
}


