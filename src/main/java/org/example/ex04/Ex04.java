package org.example.ex04;

//Constructor Injection
//public class NotificationService {
//    private final EmailSender email;
//    private final SmsSender sms;
//
//    public NotificationService(EmailSender email, SmsSender sms) {
//        this.email = email;
//        this.sms = sms;
//    }
//}
//✔ Field Injection
//public class NotificationService {
//
//    @Autowired
//    private EmailSender email;
//
//    @Autowired
//    private SmsSender sms;
//}
// 2. Bảng so sánh
//Tiêu chí	          Constructor Injection	     Field Injection
//Rõ ràng dependency  Rõ ràng	                 Bị ẩn
//Dễ test (mock)	  Rất dễ	                 Khó
//Null safety	      An toàn (final)	         Có thể null
//Tuân IoC chuẩn	  Tốt	                     Kém hơn
//Code ngắn gọn	      Dài hơn	                 Ngắn
//Linh hoạt runtime	  Ít hơn	                     Không rõ ràng