package ProgramingLearning;

class AA {
    public void methodA() {
        System.out.println("Method of Class AA");
    }

    public void print() {
        System.out.println("print method of Class AA");
    }

    public void sum() {
        System.out.println("sum method of Class AA");
    }
}


class BB extends AA {
    public void methodB() {
        System.out.println("Method of Class BB");
    }

    public void input() {
        System.out.println("input method of Class BB");
    }

    public void sum() {
        System.out.println("sum method of Class BB");
        super.sum();
    }
}

public class oopsConcept {

    public static void main(String[] args) {

        /*Instantiate the object of class A and Class B*/
        AA aa = new AA();
        BB bb = new BB();

        aa.methodA();
        aa.print();
        aa.sum();

        bb.methodB();
        bb.input();
        bb.sum();

        System.out.println("--------Upcasting---------------------");
        AA ab = new BB();
        ab.methodA();
        ab.sum();
        // ab.input(); - This will give compile type error
 /* In upcasting compiler looks for methods/objects in Parent class first and then checks
  whether the method is overridden in Sub class and hence output of subclass is returned. This is called
  Dynamic Dispatch.
  But if the method is not present in parent class it will give compile type error
 */
        System.out.println("--------Down casting---------------------");
/*Now doing down casting - we can use reference of Parent class that is aa
 AA aa = new AA(); - here aa is used a reference
 In down casting you can access both parent as well as child clas methods*/
        BB ba = (BB) aa;
        ba.input();
        ba.methodB();
        ba.methodA();
        ba.sum();
        ba.print();
    }
}