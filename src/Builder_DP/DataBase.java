package Builder_DP;

import lombok.Builder;

@Builder
public class DataBase {
    private String host;
    private Integer port;
    private String username ;
    private Long id;
    private String password;
}
