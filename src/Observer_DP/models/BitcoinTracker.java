package Observer_DP.models;
import Observer_DP.Interfaces.Publisher;
import lombok.AllArgsConstructor;
//Step 3 Add concrete publishers
@AllArgsConstructor
public class BitcoinTracker extends Publisher{
    private BitCoin bitcoin;



    public void setPrice(Double value){
        bitcoin= bitcoin.toBuilder().value(value).build();
        publish();
    }

}
