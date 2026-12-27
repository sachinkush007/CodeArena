package designPattern.adapter;

public class NewSmsService {
    public void send(String mobile, String countryCode, String message) {
        System.out.println(
                "Sending SMS to " + countryCode + mobile
                        + " Message: " + message
        );
    }
}
