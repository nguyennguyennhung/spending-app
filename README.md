Ứng dụng quản lý chi tiêu cá nhân trên Android, giúp người dùng ghi lại thu nhập, chi tiêu hằng ngày và xem thống kê phân bổ chi tiêu theo danh mục.
Tính năng:
- Trang chủ (Dashboard): hiển thị số dư hiện tại, tổng thu nhập, tổng chi tiêu và danh sách giao dịch gần đây
- Thêm giao dịch: nhập khoản chi tiêu hoặc thu nhập với số tiền, ngày, danh mục (Ăn uống, Di chuyển, Mua sắm, Nhà cửa, Tiện ích, Lương, Thưởng, Đầu tư...) và ghi chú
- Tìm kiếm: lọc giao dịch theo ghi chú hoặc danh mục
- Xoá giao dịch: xoá nhanh từng giao dịch khỏi danh sách
- Thống kê chi tiêu: tổng hợp chi tiêu theo danh mục kèm tỉ lệ phần trăm
Công nghệ sử dụng
- Ngôn ngữ: Kotlin
- UI: Jetpack Compose, Material 3
- Kiến trúc: MVVM (ViewModel + StateFlow/Flow)
- Lưu trữ dữ liệu: Room (SQLite)
 Điều hướng: Navigation Compose
  app/src/main/java/com/example/spendingapp/
├── data/                  # Entity, DAO, Room Database
│   ├── Transaction.kt
│   ├── TransactionDao.kt
│   └── AppDatabase.kt
├── navigation/            # Điều hướng giữa các màn hình
│   └── AppNavigation.kt
├── ui/
│   ├── screens/           # Dashboard, AddTransaction, Statistics
│   └── theme/             # Màu sắc, typography
├── viewmodel/             # SpendingViewModel
└── MainActivity.kt
Cài đặt & chạy thử

Yêu cầu
- Android Studio (phiên bản hỗ trợ Kotlin 2.0.21+)
- JDK 17+
- Android SDK, thiết bị/máy ảo Android API 24 trở lên
