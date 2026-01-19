package dengandi.messagesender;

class MessageSender {

    private Messenger messenger;

    public MessageSender(Messenger messenger) {
        this.messenger = messenger;
    }

    public void sendMessage(String message) {
        messenger.send(message);
    }
}
