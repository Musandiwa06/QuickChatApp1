/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchatapp;

import javax.swing.JOptionPane;

/**
 *
 * @author Student
 */
public class Main {
public static void main(String[] args){
        
        JOptionPane.showMessageDialog(null,"Welcome to Quickchat");
        
        int numMessages = Integer.parseInt(JOptionPane.showInputDialog("How many messages would you like to send"));
        
        int sentCount = 0;
        
        while(true){
           String menu = "1. Send Messages\n"
                   + "2. show recently sent messages\n"
                    + "3. Stored Messages\n"
                   + "4. Quit";
                  
           
           int  option = Integer.parseInt(JOptionPane.showInputDialog(menu));
           
           switch(option){
               
               case 1:
                   if (messageCount >= numMessages) {
                       JOptionPane.showMessageDialog(null,"Message limit reached");
                       break;
                   }
                   
                   String recipient = JOptionPane.showInputDialog("Enter recipient number:");
                   
                   String message = JOptionPane.showInputDialog("Enter message");
                   
                   Message msg = new Message(messageCount + 1, recipient, message);
                   
                   JOptionPane.showMessageDialog(null,msg.checikRecipientCell());
                   
                   JOptionPane.showMessageDialog(null, msg.validateMessagelength()
                   );
                   
                   if (message.length()<=250){
                       
                       String choice = JOptionPane.showInputDialog(
                               "Choose:\n" 
                               + "send\n" 
                               + "store\n"
                               + "discsrd");
                       
                       JOptionPane.showMessageDialog(null,msg.sendMessage(choice));
                       
                       JOptionPane.showMessageDialog(null,msg.displayMessage());
                       
                       sentCount++;
                   }
        
                   break;
                   
               case 2:
                JOptionPane.showMessageDialog(null,"Coming soon");
                   break;
                   
               case 3:
                   String storedMenu = "1. Display Longest Message\n"+ "2.Search Message ID\n " + "3. Search Recipient\n" + "4.Delete By Hash\n "+ "5. Display Report";
                   
                   int storedOption = Integer.parseInt(JOptionPane.showInputDialog(storedMenu));
                
               
                   
                   switch (storedOption){
                   
                    case 1:
                   
                        JOptionPane.showMessageDialog(
                            null,Message.longestMessage());
                    
                    break;
                    
                    case 2:
                    String id = JOptionPane.showInputDialog("Enter5 Message ID");
                     JOptionPane.showInputDialog(
                             null,
                             Message.searchMessageID(id));
                     
                     break;
                     
                    case 3:
                        String searchRecipient = JOptionPane.showInputDialog("Enter recipient number");
                         JOptionPane.showMessageDialog(
                                 null, 
                                 Message.searchRecipient(searchRecipient));
                         
                         break;
                         
                    case 4:
                     String hash =  JOptionPane.InputDialog("Enter message hash")   
                    break:
                    
                    case 5:
                         JOptionPane.showMessageDialog(null, Message.displayReport());
                         break;
                    default:
                         JOptionPane.showMessageDialog(null, "Invalid option");
                           
               }
                   break;
               case 4:
                    JOptionPane.showMessageDialog(null, "Total messages sent:" + Message.returnTotalMessage());
                   System.exit(0);
                   break;
                
               default:
                   JOptionPane.showMessageDialog(
                           null,
                           "Invalid option"); 
           }
        }
}
}

    

