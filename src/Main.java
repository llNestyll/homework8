//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("");
        int[] weight = new int[]{1, 2, 3};
        double[] lent = {1.57, 7.654, 9.986};
        char[] thirh = {'E', 'C', 'D'};
        /// №2
        for (int i = 0; i < weight.length; i++) {
            System.out.print(weight[i]);
            if (i < weight.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println("");
        System.out.println();
        for (int i = 0; i < lent.length; i++) {
            System.out.print(lent[i]);
            if (i < lent.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println("");
        System.out.println();
        for (int i = 0; i < thirh.length; i++) {
            System.out.print(thirh[i]);
            if (i < thirh.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println("");
        System.out.println("");
        /// №3
        for (int i = weight.length - 1; i >= 0; i--) {
            System.out.print(weight[i]);
            if (i != 0)
                System.out.print(",");
        }

        System.out.println("");
        System.out.println();
        for (int i = lent.length - 1; i >= 0; i--) {
            System.out.print(lent[i]);
            if (i != 0)
                System.out.print(",");
        }

        System.out.println("");
        System.out.println();
        for (int i = thirh.length - 1; i >= 0; i--) {
            System.out.print(thirh[i]);
            if (i != 0)
                System.out.print(",");
        }

        /// 4
        System.out.println("");
        System.out.println("");
        for (int q = 0; q < weight.length; q++) {
            weight[q] = q + 1;
            if (q % 2 != 0) {
                System.out.print(weight[q]);
            } else {
                System.out.print(weight[q] + 1);
            }
            if (q < weight.length - 1) System.out.print(",");
        }
    }
}