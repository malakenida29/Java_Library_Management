import java.time.LocalDate;

public class book extends document {
    int isbn;
    double price;
     public book (int i, double p,String t, person[] a){
        super(t,a);
        isbn=i;
        price=p;
     }
      @Override
    public String toString(){
        return(super.toString()+","+isbn);
    }
    public void saleprice(person b){
        boolean v=false;
        for(int i=0;i<auther.length;i++){
            if(auther[i].id==b.id){v=true;}
        }
        if (v==true){
          System.out.println("The book is Free");
        }
        else{
            if(LocalDate.now().getYear()-b.y<20){
                System.out.println("The price is :"+price*0.08);
            }
            else{
                System.out.println("The price is :"+price);
            }
        }
    }
}
