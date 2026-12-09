public class question3{
  public static boolean rev(int n){
  int m=n;
  int rev=0;
  while(n!=0){
    int LD=n%10;
    rev=rev*10+LD;
    n=n/10; 
  }
  if(rev==m){
    return true;
  }
  else{
    return false;
  }
  }
  public static void main(String args[]){
    int n=122;
    System.out.println(rev(n));

  }
}