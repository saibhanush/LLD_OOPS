package Singleton_DP;

public class ConnectionPool {
   //Step 1 - Hide the Ctor
    private ConnectionPool() {}
    //Step 3 - Instance variable
    private static ConnectionPool instance = new ConnectionPool();//eager loading , creating instance after declaring it
    //Step 2 - Global access point
    public static ConnectionPool getInstance() {
        //Step 4 create new instance if not present
        if (instance == null) {
             synchronized (ConnectionPool.class) {

        if (instance == null) {
            instance = new ConnectionPool();
        }}
        }
        return instance;
    }

}
