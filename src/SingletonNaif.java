public class SingletonNaif {

    private SingletonNaif(){}
    private static SingletonNaif instance;
    public static SingletonNaif getInstance(){
        if(instance == null){
            instance = new SingletonNaif();
        }
        return instance;
    }
}
