package org.cfs.BootP01;

public class Notification {
    private MessageService messageService;
    public Notification(){

    }
    public Notification(MessageService messageService){
        this.messageService=messageService;
    }

    public MessageService getMessageService() {
        return messageService;
    }

    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }

    public void notifyUser(){
        System.out.println(messageService.getMessage());
    }
}
