import java.util.*;
public class armstrong {
public static void main(String[] args){

System.out.println("armstrong numbers between 1 to 1000");
for(int num = 1;num<=1000;num++){
int original = num;

int sum =0;

while(original>0){

int digit = original%10;
sum += digit*digit*digit;
original /= 10;
}
if(num == sum){
System.out.println(num);
}
}
}
}