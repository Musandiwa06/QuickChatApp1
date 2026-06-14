package quickchatapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest{
    
    @Test
    public void testLongestMessage(){
        Message msg1 = new Message(1,
        "+27834557896",
        "Did you get the cake?");
         
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time");
              
        msg1.sendMessage("store");
         msg2.sendMessage("store");  
         
         assertEquals("Where are you? You are late! I have asked you to be on time", Message.longestMessage());
    }
    }

    @Test
    public void testSearchMessageID() {

        Message msg = new Message(
                1,
                "+27838884567",
                "It is dinner time!"
        );

        msg.sendMessage("store");

        String result =
                Message.searchMessageID(
                        msg.getMessageID()
                );

        assertTrue(
                result.contains("It is dinner time!")
        );
    }

    @Test
    public void testSearchRecipient() {

        Message msg1 = new Message(
                1,
                "+27838884567",
                "Hello"
        );

        Message msg2 = new Message(
                2,
                "+27838884567",
                "How are you?"
        );

        msg1.sendMessage("store");
        msg2.sendMessage("store");

        String result =
                Message.searchRecipient(
                        "+27838884567"
                );

        assertTrue(result.contains("Hello"));
        assertTrue(result.contains("How are you?"));
    }

    @Test
    public void testDeleteMessage() {

        Message msg = new Message(
                1,
                "+27838884567",
                "Delete me"
        );

        msg.sendMessage("store");

        String result =
                Message.deleteByHash(
                        msg.getMessageHash()
                );

        assertTrue(
                result.contains(
                        "successfully deleted"
                )
        );
    }

    @Test
    public void testTotalMessages() {

        Message msg = new Message(
                1,
                "+27838884567",
                "Test Message"
        );

        msg.sendMessage("send");

        assertTrue(
                Message.returnTotalMessage() > 0
        );
    }
}
}