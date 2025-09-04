package se.jensen.meiying.oop;

// Email-klass

public class Email {
    private String to;
    private String from;
    private String subject;
    private String message;
    private String cc;

    public Email() {

    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getTo() {
        return to;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getFrom() {
        return from;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }

    public String getCc() {
        return cc;
    }

    public void send() {
        if (to != null && from != null && subject != null && message != null) {
            System.out.println("Sending email...");
            System.out.println("To: " + to);
            System.out.println("From: " + from);
            System.out.println("Subject: " + subject);
            System.out.println("Message: " + message);

            if (cc != null) {
                System.out.println("Cc: " + cc);
            }
        } else {
            System.out.println("Mejlet inte kan skickas");
        }
    }

    public static void main(String[] args) {
        Email email = new Email();
        email.setTo("mary@example.com");
        // String to = email.getTo();
        email.setFrom("john@example.com");
        // String from = email.getFrom();
        email.setSubject("Test");
        // String subject = email.getSubject();
        email.setMessage("Hi, Mary!");
        // String message = email.getMessage();
        email.setCc("test@example.com");
        // String cc = email.getCc();

        email.send();

    }
}
