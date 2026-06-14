/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchatapp;

import java.util.ArrayList;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;

/**
 *
 * @author Student
 */
public class Message {
    
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;
    
    private static int totalMessages = 0;
   
    private static ArrayList<Message> sentMessages = new ArrayList<>();
    private static ArrayList<Message> storedMessages = new ArrayList<>();
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();
    private static ArrayList<String> messageHashes =   new ArrayList<>();
    private static ArrayList<String> messageIDs = new ArrayList<>();
    private static ArrayList<String> recipients = new ArrayList<>();
    
    public Message (int messageNumber,
            String recipient,
            String message){
        
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;
        
        generateMessageID();
        this.messageHash = createMessageHash();
 }
    //Generate 10-digit ID
    private void generateMessageID(){
        
        Random random = new Random();
              
        long number = 1000000000L +
                (long)(random.nextDouble()*9000000000L);
        
        messageID = String.valueOf(number);
}
    //Check message ID
    public boolean checkMessageID(){
        return messageID.length()<=10;
}
    //Check recipient number
    public String checikRecipientCell(){
        if (recipient.startsWith("+")
                && recipient.length() <= 13){
            return "Cell phone number successfully captured";
        }else{
            return "Cellphone number is incorrectly formatted or does not contain an internal code. please correct the number and try again";
}
}
//Validate message length
public String validateMessagelength(){
    if (message.length() <= 250){
        return "Message ready to send";
   }else{
        int extra = message.length() - 250;
       return "Message exceeds 250 characters by" + extra + ", please reduce the size";   
}
}
//Create mesage hash
public String createMessageHash(){
    
   String[] words = message.split(" ");
   String firstWord = words[0].toUpperCase();
    String lastWord = words[words.length-1].toUpperCase();
    String firsttwo = messageID.substring(0,2);
    return firsttwo + ":" 
           + messageNumber + ":" 
            +  firstWord + lastWord;
}
//Send/Store/discard
public String sendMessage(String option){
    
    switch(option.toLowerCase()){
        case "send":
            totalMessages++;
            sentMessages.add(this);
            messageHashes.add(messageHash);
            messageIDs.add(messageID);
            recipients.add(recipient);
            
            return "Message successfully sent";
            
        case "store":
            storedMessages.add(this);
            messageHashes.add(messageHash);
            messageIDs.add(messageID);
            recipients.add(recipient);
            
            saveStoredMessagesToJSON();
            
            return "Message successfully stored";
            
        case "discard":
            
            disregardedMessages.add(this);
            return "Message discarded.";
        
        default:
            return "Invalid option";
}
}
//Display message
public String displayMessage(){
    return "Message ID: " + messageID 
            + "\nMessage Hash:" +messageHash + 
            "\nRecipient" + recipient +
            "\nMessage:" + message;
 }
//Display store messages
public static int returnTotalMessage(){
    
   return totalMessages; 
}
//longest message
public static String longestMessage(){
        
    if(storedMessages.isEmpty()){
    return "No stored messages";
}
    String longest;
        longest = storedMessages.get(0);
    for(Message msg : storedMessages){
        if(msg.message.length() > longest.message.length()){
            longest = msg;
        }
    }
    return longest.message;
}
//search message ID
public static String searchMessageID(String id){

    for(Message msg : sentMessages){
        if(msg.messageID.equals(id)){
            return msg.message;
        }
    }
    return "Message ID not found";
}
//search recipient
public static String searchRecipient(String number){
    
    String result = "";
    
    for(Message msg : storedMessages){
        if(msg.recipient.equals(number)){
            result += msg.message + "\n";
      }
    }
    if(result.isEmpty()){
    return "No message found";
}
    return result; 
}
//delete messagehash
public static String deleteMessage(String hash){
    
    
    for (int i = 0; i < storedMessages.size();  i++){
        if(storedMessages.get(i).messageHash.equals(hash)){
            
            String deleted = storedMessages.get(i).message;
            
            return "Message:\""+ deleted 
                    + "\"successfully deleted";
        }
    }
    return "Hash not found";
}
//display report
public static String displayReport(){
    
    String report = "";
    for(Message msg : storedMessages){
        
      report += "Message Hash: " 
              + msg.messageHash
              + "\nRecipient:" 
              + msg.recipients
              + "\nMessage :"
              + msg.message
              + "\n----------------------";
}
    return report;
}
//JSON SAVE
public static void saveStoredMessagesToJSON(){
    
    JSONArray array = new JSONArray();
    
    for(Message msg : storedMessages){
        JSONObject obj = new  JSONObject();
        
        obj.put("messageID", msg.messageID);
        obj.put("recipient", msg.recipient);
        obj.put("message", msg.message);
        obj.put("messageHash", msg.messageHash);
        
        array.put(obj);
    }
    try{
        FileWriter file = new FileWriter("storedMessages.json");
        
        file.write(array.toString(4));
        file.close();
      
    }
    catch(Exception e){
        e.printStackTrace();
}
   
        
}

}


    
