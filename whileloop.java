import java.util.Scanner;


public class whileloop {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);

        System.out.println("Welcome to the SHOPPING CART :");
        int sum=0;
        int p=1;
        while(p!=0){
            

            System.out.println("enter the price of product :");
            p=sc.nextInt();

             if(p==0){
                break;
            }

            System.out.println("enter the product name:");
            String s=sc.next();
            sum=sum+p;
           

        }
        System.out.println("total price of products is : "+sum);
    }
}
