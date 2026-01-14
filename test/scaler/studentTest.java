package scaler;

import org.junit.jupiter.api.Test;
import scaler.Users.mentor;
import scaler.Users.student;

class studentTest {

   @Test
   public void studentctor() {
       new student("sam","abc.com","jun20",20.00);

   }
}

class mentorTest {
   @Test
   public void mentorctor() {
       new mentor("ashok","lajsh@gkal","2 years");
   }
}