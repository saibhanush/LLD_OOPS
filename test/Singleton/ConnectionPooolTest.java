package Singleton;

import Singleton_DP.ConnectionPool;
import org.junit.jupiter.api.Test;

public class ConnectionPooolTest {
    @Test
    public void testConnectionPoool() {
        ConnectionPool connectionPool = ConnectionPool.getInstance();
        assert(connectionPool != null);

    }
    @Test
    public void testConnectionPool2() {
        ConnectionPool connectionPool = null;
        assert(connectionPool != null);
    }
}
