import java.util.Scanner;
class HammingDistance {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int x = sc.nextInt();
int y = sc.nextInt();
int n = x ^ y;
int count = 0;
while (n > 0) {
count += n % 2;
n = n / 2;
}
System.out.println(count);
}
}
