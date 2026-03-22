@FunctionalInterface
interface BookAction{     //func _ Interface have only one Abstract method;
    void perform();
}

//lambda expression:-we can provide implementation to the functional interface;
// parameter -> expression body.
// () ->{}

//functional interface with paramters
@FunctionalInterface
interface Addition{
    int sum(int a,int b);
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class functionalInterface {
    public static void main(String[] args) {

        BookAction action1=new BookAction() {
            @Override
            public void perform() {
                System.out.println("Action performed 1.");
            }
        };

        action1.perform();

        // lambda expression;
        BookAction action2=()->{
            System.out.println("Function Performed with the help of lambda exp 2.");
        };

        action2.perform();

        BookAction action3=()-> System.out.println("Function Performed with the help of lambda exp 3.");

        action3.perform();

        // my paramterized func interface;
        Addition addition=(int a,int b)->{
            return a+b;
        };
        System.out.println("The addition of it is :-"+ addition.sum(10,20));


        // Thread Interface.
        new Thread(()-> System.out.println("New Thread Created")).start();
    }
}