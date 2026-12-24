

import java.util.Scanner;
class SuperPow {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
int len = sc.nextInt();
int[] b = new int[len];
for (int i = 0; i < len; i++) {
b[i] = sc.nextInt();
}
int result = 1;
a = a % 1337;
for (int i = 0; i < len; i++) {
result = (pow(result, 10) * pow(a, b[i])) % 1337;
}
System.out.println(result);
}
static int pow(int a, int b) {
int result = 1;
while (b > 0) {
result = (result * a) % 1337;
b--;
}
return result;
}
}
