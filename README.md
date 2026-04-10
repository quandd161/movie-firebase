# Movie Ticket App - Firebase Integration

Ứng dụng đặt vé xem phim sử dụng Android Java và Firebase. Dự án bao gồm các chức năng backend mạnh mẽ mà không cần tự viết server.

## 🚀 Tính năng chính
*   **Authentication**: Đăng nhập và Đăng ký bằng Email/Password qua Firebase Auth.
*   **Firestore Database**: Lưu trữ và đồng bộ dữ liệu phim, người dùng và vé đã đặt theo thời gian thực.
*   **Movie List**: Hiển thị danh sách phim chuyên nghiệp với RecyclerView và CardView.
*   **Ticket Booking**: Cho phép người dùng chọn phim và đặt vé ngay lập tức.
*   **Push Notifications**: 
    *   **Local Notification**: Thông báo popup ngay trên điện thoại khi đặt vé thành công.
    *   **Firebase Cloud Messaging (FCM)**: Sẵn sàng nhận thông báo nhắc nhở giờ chiếu từ server.
*   **Auto-seed Data**: Tự động tạo dữ liệu phim mẫu nếu database trống để dễ dàng dùng thử.

## 🛠 Công nghệ sử dụng
*   **Ngôn ngữ**: Java
*   **Backend**: Firebase (Auth, Firestore, Messaging, Analytics)
*   **Android SDK**: Target 36 (Android 15)
*   **UI Components**: Material Design, ConstraintLayout, RecyclerView, CardView.

## 📸 Hình ảnh minh họa

### 1. Quản lý dữ liệu trên Firebase Console
Dữ liệu vé (tickets) và phim (movies) được quản lý trực quan trên Firestore.
![Firebase Firestore](screenshot/Ảnh%20chụp%20màn%20hình%202026-04-10%20111845.png)

### 2. Giao diện ứng dụng và Firebase Setup
![App UI 1](screenshot/Ảnh%20chụp%20màn%20hình%202026-04-10%20111829.png)
![App UI 2](screenshot/z7710453545598_0b048b6c5660b9ce29f96b27f2230c22.jpg)
![App UI 3](screenshot/z7710453561074_80f2671c30f86f172b0cf80ae5ca396c.jpg)
![App UI 4](screenshot/z7710467789488_9f05a12f27ec5b47d1d2b052ef9c1e7d.jpg)

## ⚙️ Cài đặt
1.  Clone project về Android Studio.
2.  Tạo project trên [Firebase Console](https://console.firebase.google.com/).
3.  Tải file `google-services.json` và bỏ vào thư mục `app/`.
4.  Bật **Email/Password Auth** và **Firestore** (Test mode).
5.  Nhấn **Sync Project with Gradle Files** và chạy app.

---
*Phát triển bởi [Tên của bạn/Team]*