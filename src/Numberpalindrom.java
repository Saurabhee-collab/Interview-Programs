public class Numberpalindrom {
    public static void main(String[] args) {
        int num=121;

        int original=num;

        int reverse=0;

        while(num>0){
           int reminder= num%10;
            reverse=reverse*10+reminder;
            num=num/10;
        }

        if(original==reverse){
            System.out.println("palindrom");
        }else{
            System.out.println("not palindrom");
        }

    }
}
