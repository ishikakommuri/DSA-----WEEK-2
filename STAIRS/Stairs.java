import java.util.Scanner;
class Stairs {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int a = 1;
int b = 2;
if (n == 1) {
System.out.println(1);
}
else if (n == 2) {
System.out.println(2);
}
else {
for (int i = 3; i <= n; i++) {
int c = a + b;
a = b;
b = c;
}
System.out.println(b);
}
}
}