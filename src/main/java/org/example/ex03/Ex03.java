package org.example.ex03;

//1. Input / Output
//
//Input:
//
//username
//foodName (vd: "Mì xào bò")
//quantity
//
//Output:
//
//Thành công: "Đặt món thành công"
//Thất bại:
//"Hết hàng"
//"Không đủ tiền"
//  Luồng xử lý
//Kiểm tra kho (InventoryRepository)
//Nếu số lượng = 0 → dừng → "Hết hàng"
//Kiểm tra tiền (UserAccountRepository)
//Nếu số dư < giá tiền →  dừng → "Không đủ tiền"
//Nếu ok:
//Trừ tiền user
//Trừ số lượng kho
//Trả về "Đặt món thành công"
// 3. Thiết kế (DI - loose coupling)
//public class OrderFoodService {
//    private InventoryRepository inventoryRepo;
//    private UserAccountRepository userRepo;
//
//    // DI qua constructor
//    public OrderFoodService(InventoryRepository inventoryRepo,
//                            UserAccountRepository userRepo) {
//        this.inventoryRepo = inventoryRepo;
//        this.userRepo = userRepo;
//    }
//}