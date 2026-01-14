package Builder_DP;

import lombok.Getter;
import lombok.Setter;
@Getter
public class Datastore {
    private String host;
    private Integer port;
    private String username ;
    private String password;
    private Long id;
    private Databasetype type;

    //Step 1 hide ctor
    private Datastore(){}
    //Add a static method to create builder instance
    //Static initializer
    public static DatastoreBuilder builder(){
        return new DatastoreBuilder();
    }
    //Step 2 create static class

    public static class DatastoreBuilder {
        //Step 3 copy all fields from outer class
        private String host;
        private Integer port;
        private String username;
        private String password;
        private Long id;
        private Databasetype type;
        //step 4 add fluent initializers
        public DatastoreBuilder host(String host){
            this.host = host;
            return this;
        }
        public DatastoreBuilder ofType(Databasetype type){
            this.type = type;
            return this;
        }
        //step 5 create build method
        public Datastore build(){
            //validation
            boolean isValid = validate();
            if(!isValid){
                throw new RuntimeException("Invalid Datastore");
            }
            Datastore datastore = new Datastore();
            datastore.host = host;
            datastore.port = port;
            datastore.type = type;
            return datastore;
        }
        private boolean validate(){
            if(type == null){
                return false;
            }
            return true;
        }
    }
}
