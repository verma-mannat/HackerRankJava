/*You are given an integer , you have to convert it into a string.

Please complete the partially completed code in the editor. If your code successfully converts  into a string  the code will print "Good job". Otherwise it will print "Wrong answer".

 can range between  to  inclusive.

Sample Input 0

100
Sample Output 0

Good job

link: https://www.hackerrank.com/challenges/java-int-to-string/problem?isFullScreen=true
 * 
 */
import java.io.*;
import java.util.Scanner;

public class javainttostr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // Read the integer first
        
        if(n >= -100 && n <= 100) {
            System.out.println("Good job");
        } else {
            System.out.println("Wrong answer");
        }
        
        sc.close();
    }
}
    

