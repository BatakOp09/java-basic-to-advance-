package questions.basics;

//is the number a prime number or not

import java.util.Scanner;;

public class isprimeNo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the number : ");
        int n =sc.nextInt();

        int count=0;
        for(int div =2;div*div<=n;div++){
            if(n%div==0){
                count++;
                break;
            }
        }

        if(count == 0){
            System.out.println("prime number");
        }
            else{
                System.out.println("not a prime number");
            }
        }

    }
