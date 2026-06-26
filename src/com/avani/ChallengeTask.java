package com.avani;

//abstract class Notification {
//	abstract void sendMessage();
//}
//class EmailNotification {
//	void sendMessage() {
//		System.out.println("Email sent!");
//	}
//}
//class SMSNotification{
//	void sendMessage() {
//		System.out.println("SMS sent!");
//	}
//}
//
//public class ChallengeTask {
// public static void main(String[] args) {
//	EmailNotification emailNotification =new EmailNotification();
//	emailNotification.sendMessage();
//	SMSNotification smsNotification = new SMSNotification();
//	smsNotification.sendMessage();
//}
//}

abstract class Notification{
	abstract void sendMessage();
}
class EMailNotification extends Notification{
	void sendMessage() {
		System.out.println("Email sent!");
	}
}
class SMSNotification extends Notification{
	void sendMessage() {
		System.out.println("SMS sent!");
	}
}
public class ChallengeTask{
	public static void main(String[] args) {
		Notification notification = new EMailNotification();
		notification.sendMessage();
		Notification notification2 = new SMSNotification();
		notification2.sendMessage();
	}
}
