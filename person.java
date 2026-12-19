public class person {
int id;
 int y;
 String name;
public person(int i , int y , String n ){
    id=i;
    this.y=y;
    name=n;
}
 @Override
    public  String toString(){
        return(name+","+y);
    }

}