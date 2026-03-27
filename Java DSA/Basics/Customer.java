public class Customer {
    int customerId;
    int customerDep;
    
    public Customer(int customerId, int customerDep){
        this.customerId = customerId;
        this.customerDep = customerDep;
        System.out.println("Customer Id is: " +this.customerId);
        System.out.println("Customer Department No. is: " +this.customerDep);
    }
}
