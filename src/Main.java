/*This program will print the following pattern

X  X  X  X  X  X  X  X  X  X
X  X  X  X  X  X  X  X  X
X  X  X  X  X  X  X  X
X  X  X  X  X  X  X
X  X  X  X  X  X
X  X  X  X  X
X  X  X  X
X  X  X
X  X
X*/

public class Main {
    public static void main(String[] args) {

        int n=10;

        for (int i=0;i<n;i++){
            for (int j=n;j>i;j--){
                System.out.print(" X ");
            }
            System.out.println();
        }
    }
}