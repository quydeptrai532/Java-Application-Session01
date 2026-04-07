package org.example.ex02;

//@Component
//public class PlaySession {
//    private double playTime = 0;
//
//    public void addTime(double time) {
//        this.playTime += time;
//    }
//}


// Vấn đề :
//@Component
//public class PlaySession {
//    private double playTime = 0;
//}

// Vì là Singleton nên:
//
//Spring chỉ tạo 1 instance duy nhất
//Tất cả máy trạm (user) đều dùng chung object này
//Máy 01 cộng thời gian → playTime tăng
//Máy 02 cũng dùng cùng object → bị ảnh hưởng
// tính tiền sai do dùng chung bộ đếm
//Bean Singleton → dùng chung toàn hệ thống
// Không phù hợp cho dữ liệu riêng từng user/session