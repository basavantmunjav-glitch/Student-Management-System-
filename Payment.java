class Payment {
    void makePayment(double amount) {
        if (amount <= 0)
            System.out.println("Invalid payment amount");
        else
            System.out.println("Payment of ₹" + amount);
    }

    void makePayment(double amount, String transactionId) {
        if (amount <= 0)
            System.out.println("Invalid payment amount");
        else if (transactionId == null || !transactionId.startsWith("TXN"))
            System.out.println("Invalid transaction ID");
        else
            System.out.println("Payment of ₹" + amount + " ID: " + transactionId);
    }
}

class CreditCardPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Credit Card Payment: ₹" + amount);
    }
}

class UPIPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("UPI Payment: ₹" + amount);
    }
}

class NetBankingPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Net Banking Payment: ₹" + amount);
    }
}

 class Main {
    public static void main(String[] args) {

        Payment p = new Payment();
        p.makePayment(2500, "TXN1001");

        p = new CreditCardPayment();
        p.makePayment(5000);

        p = new UPIPayment();
        p.makePayment(1200.50);

        p = new NetBankingPayment();
        p.makePayment(8500);

        p.makePayment(-1000);
        p.makePayment(0);

        Payment payment = null;
        if (payment == null)
            System.out.println("Payment object is null");

        p.makePayment(4500, "123");
    }
}