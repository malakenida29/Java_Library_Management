public class test2 {
    public static void main(String[] args) {
        person P1=new person(1, 2000, "Norz");
        person P2 =new person (2,2007,"MLK");
        person P3= new person(3,1987,"ERT");
        person[] t ={P1,P2};
        person[] m={P3};
        book b1 = new book(2008,500.4,"POO1",t);
        book b2 = new book(1235,88.09,"Java",m);
       System.out.println(b1);
        System.out.println("The number of auther :"+b1.nbauthor());
        b2.saleprice(P3);
        b2.saleprice(P2);
        b2.saleprice(P1);
        


    }
}
