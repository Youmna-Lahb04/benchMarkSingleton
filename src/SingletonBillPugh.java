public class SingletonBillPugh {
    private SingletonBillPugh(){}
    private static class helper {
        private static final SingletonBillPugh instance = new SingletonBillPugh();
    }
    public static SingletonBillPugh getInstance(){
        return helper.instance;
    }
}
