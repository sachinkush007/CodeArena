package designPattern.adapter;

public class SmsAdapter implements SmsService{

    NewSmsService newSmsService;

    SmsAdapter(NewSmsService newSmsService){
        this.newSmsService=newSmsService;
    }

    @Override
    public void sendSms(String mobile, String message) {
        newSmsService.send(mobile,"+91" ,message);
    }

    static void main() {
        NewSmsService provider = new NewSmsService();

        SmsService smsService = new SmsAdapter(provider);

        // Existing method call remains unchanged
        smsService.sendSms("9876543210", "Hello Sachin!");
    }
}
