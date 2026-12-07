public class IsPrime {
    public static void main(String[] args) {
        int num =1;
        

        System.out.println(primeCheckGarneyMachine(num));
      
    
    }

    static boolean primeCheckGarneyMachine(int num){
       boolean isPrime;

       if (num<=1) {
        isPrime = false;
        return isPrime;
        
       }

       else{
        for (int i = 2; i < num; i++) {
            if(num%i==0){
                isPrime = true;
                return isPrime; 
            }
            
        }
       }



        return true;
    }
}
