package JavaConcepPrograms;
class Bank
{
    private int AccountNumber=12356;
    private String password;
    private String address;

    public int getAccountNumber()
    {
        return AccountNumber;
    }
    public String getpassword()
    {
        return password;
    }

    public String getaddress()
    {
        return address;
    }
    public void setPassword(String password)
    {
        this.password=password;
    }
    public void setAddress(String address)
    {
        this.address=address;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Bank b1=new Bank();
        System.out.println(b1.getAccountNumber());
        b1.setPassword("12367");
        b1.setAddress("Banglore");
        System.out.println(b1.getaddress());
    }

}
