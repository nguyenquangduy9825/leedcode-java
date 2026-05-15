//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Scanner sc=new Scanner(System.in);
    System.out.println("mời nhập vào số nguyên a");
    int a=sc.nextInt();
    System.out.println("mời nhập vào số nguyên b");
    int b=sc.nextInt();
    System.out.println("mời nhập vào số nguyên c");
    int c=sc.nextInt();
    QuadraticEquation pt=new QuadraticEquation(a,b,c);
    double delta=pt.getDiscriminant();
    if (delta > 0) {

        System.out.println("Phương trình có 2 nghiệm:");

        System.out.println("x1 = " + pt.getRoot1());

        System.out.println("x2 = " + pt.getRoot2());

    } else if (delta == 0) {

        System.out.println("Phương trình có nghiệm kép:");

        System.out.println("x = " + pt.getRoot1());

    } else {

        System.out.println("The equation has no roots");
    }
}
