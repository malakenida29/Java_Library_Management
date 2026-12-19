import java.util.Arrays;
public class document {
    String title;
    person[] auther;
    public document(String t, person[] a){
        title=t;
        auther=a;
    }
    public int nbauthor(){
         int co=0;
         for(int i=0;i<auther.length;i++){
           if(auther[i]!=null){
            co++;
           }
         }
      return(co);
    }
    @Override
    public String toString(){
        return(title+","+Arrays.toString(auther));
    }
}
