package org.example;

@java.lang.FunctionalInterface
interface BookAction{
    void perform();
}

interface Operation{
    int add(int a,int b);
}

public class FunctionalInterface {
    public static void main(String[] args) {

        // 01 step.

        BookAction bookAction1 = new BookAction() {
            @Override
            public void perform() {
                System.out.println("Action performed");
            }
        };
        bookAction1.perform();

        //02 step.

        BookAction bookAction2 = ()-> {
                System.out.println("Action performed");
        };
        bookAction2.perform();

        //03. step.

        BookAction bookAction3 = ()-> System.out.println("Action performed");
        bookAction3.perform();

        // Operation interface with parameter.

        //01.
        Operation operation1 = new Operation() {
            @Override
            public int add(int a, int b) {
                return a+b;
            }
        };
        operation1.add(10,8);

        //02.
        Operation operation2 = (a,b)->{
          return a+b;
        };
        operation2.add(12,45);

        //03
        Operation operation3 = (a,b)->{
            return a+b;
        };
        operation3.add(12,45);

        // Runnable fun inter
        new Thread(()-> System.out.println("New Thread Created")).start();


    }
}
