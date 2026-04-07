package org.example.ex01;

//public class RechargeService {
//    private PaymentGateway gateway;
//
//    public RechargeService() {
//        // Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
//        this.gateway = new InternalPaymentGateway();
//    }
//
//    public void processRecharge(String username, double amount) {
//        gateway.pay(amount);
//        System.out.println("Nạp " + amount + " cho " + username);
//    }
//}

//  Sai vì:
// - Service tự tạo dependency → tight coupling
// - Không theo IoC (không cho container quản lý)
// - Muốn thêm Momo/ZaloPay phải sửa code → khó mở rộng

//  Đúng phải là:
// - Inject PaymentGateway từ bên ngoài (DI)
// - Giúp loose coupling, dễ mở rộng, dễ test

// Code sửa lại
//package org.example.ex01;
//
//public class RechargeService {
//    private PaymentGateway gateway;
//
//    //  DI
//    public RechargeService(PaymentGateway gateway) {
//        this.gateway = gateway;
//    }
//public void processRecharge(String username, double amount) {
//    gateway.pay(amount);
//    System.out.println("Nạp " + amount + " cho " + username);
//}
//}