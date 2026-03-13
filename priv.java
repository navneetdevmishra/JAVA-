class bcs {
    void funcshow(){
        System.out.println("5");
    }
    void acess(){
        bcs k = new bcs();
        k.funcshow();
    }
    
}

public class priv {
    public static void main(String[] args) {
      bcs m = new bcs();
      m.acess();
    }
}
