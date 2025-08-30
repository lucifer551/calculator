import java.util.*;
class A{
public static void main(String args[]){
Double a,b,result;
char operator;
Scanner sc =new Scanner(System.in);
System.out.println("enter first number");
a=sc.nextDouble();
System.out.println("enter second number");
b=sc.nextDouble();
System.out.println("choose an operator");
operator=sc.next().charAt(0);
switch(operator){
case'+':
result=a+b;
System.out.println("result="+result);
break;
case'-':
result=a-b;
System.out.println("result="+result);
break;

case'*':
result=a*b;
System.out.println("result="+result);
break;

case'/':
if(b!=0){
result=a/b;
System.out.println("result="+result);
}
else if(a==0&&b==0)
{
System.out.println("invalid");
}
else
{
System.out.println("result= 0");
}
break;
}
}
}