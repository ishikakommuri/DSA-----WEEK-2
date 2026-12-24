
import java.util.Scanner;
class DivideTwo {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int dividend = sc.nextInt();
int divisor = sc.nextInt();
if (dividend == Integer.MIN_VALUE && divisor == -1) {
System.out.println(Integer.MAX_VALUE);
return;
}
long a = Math.abs((long) dividend);
long b = Math.abs((long) divisor);
long result = 0;
while (a >= b) {
long temp = b;
long count = 1;
while (a >= (temp << 1)) {
temp = temp << 1;
count = count << 1;
}
a = a - temp;
result = result + count;
}
if ((dividend < 0) ^ (divisor < 0)) {
result = -result;
}
System.out.println((int) result);
}
}
