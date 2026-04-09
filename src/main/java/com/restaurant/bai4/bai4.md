| Tiêu chí                    | (A) Copy-paste Header/Footer | (B) Layout Dialect (`layout:decorate`) |
| --------------------------- | ---------------------------- | ---------------------------- |
| Tái sử dụng code            |  Không (lặp lại nhiều)       |  Cao (1 layout dùng cho nhiều trang) |
| Bảo trì                     |  Rất khó (sửa 1 chỗ → sửa N file)| Dễ (chỉ sửa layout)          |
| DRY (Don't Repeat Yourself) |  Vi phạm                     |  Tuân thủ                    |
| Độ rõ ràng                  |  HTML dài, khó đọc           | Tách rõ layout & content     |
| Khả năng mở rộng            |  Kém                         |  Tốt (scale project lớn)     |
| Hiệu suất dev               |  Chậm (copy nhiều)           |  Nhanh                       |
| Độ phức tạp ban đầu         |  Dễ (cho người mới)          |  Cao hơn (cần config)        |

Phải add LayoutDialect vì:
Thymeleaf mặc định chỉ hiểu:
th:*
Nhưng Layout Dialect dùng:
-layout:decorate
-layout:fragment
->Đây là custom dialect (mở rộng)

Nếu KHÔNG add thì:
Các attribute:
-layout:decorate
-layout:fragment

-> sẽ bị bỏ qua hoàn toàn

 Kết quả:
-Không apply layout
-Chỉ render nội dung trang con
-Header/footer biến mất