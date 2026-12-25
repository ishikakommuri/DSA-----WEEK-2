
import java.util.Scanner;
class PowerThree {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
if (n <= 0) {
System.out.println(false);
}
else {
while (n % 3 == 0) {
n = n / 3;
}
System.out.println(n == 1);
}
}
}
