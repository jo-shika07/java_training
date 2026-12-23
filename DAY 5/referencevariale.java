lass Emp {
    int empno = 1001;
    String ename = "XYZ";
}

class Main {
    public static void main(String args[]){
        Emp e = new Emp();
        System.out.println(e);
        System.out.println(e.empno);
        System.out.println(e.ename);
        System.out.println(e);
        System.out.println(new Emp().empno);
        System.out.println(new Emp().ename);
        System.out.println(new Emp());
        System.out.println(new Emp());
    }
}
