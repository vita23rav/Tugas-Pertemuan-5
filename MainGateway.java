public class MainGateway {
    public static void main(String[] args) {

        // Array Payment (Upcasting)
        Payment[] payments = new Payment[2];
        payments[0] = new EWallet(); // UPCASTING: objek EWallet ke Payment
        payments[1] = new CreditCard(); // UPCASTING: objek CreditCard ke Payment
        

        // Looping
        for (Payment p : payments) {

            // Polymorphism (method yang dipanggil tergantung objek asli)
            p.process(100000);

            // Cek apakah objek adalah EWallet
            if (p instanceof EWallet) {
                // Downcasting
                EWallet ew = (EWallet) p; // DOWNCASTING: dari Payment ke EWallet
                ew.inputPin();
            }

            System.out.println("----------------------");
        }
    }
}
