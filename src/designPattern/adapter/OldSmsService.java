package designPattern.adapter;

public class OldSmsService implements SmsService{
    @Override
    public void sendSms(String mobile, String message) {
        System.out.println("Sending SMS using Old Provider");
    }
}
