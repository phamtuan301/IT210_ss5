Luồng dữ liệu:
------------------------------------------------
User click "Chỉnh sửa" (View A - dish-list.html)|
------------------------------------------------
↓
------------------------
HTTP GET /bai3/edit/{id}|
------------------------
↓
----------------------------
AdminDishController nhận id|
----------------------------
↓
-----------------------------
AdminDishService.findById(id)|
-----------------------------
↓
-----------------------------
IF tồn tại:                  |
addAttribute("dish", object) |
→ return "edit-dish"         |
ELSE:                        |
addAttribute("error", "...") |
→ redirect:/bai2/dishes      |
-----------------------------
↓
-----------------------
View B (edit-dish.html)|
-----------------------
↓
-----------------------------------------------
th:object + th:field → binding dữ liệu vào form|
-----------------------------------------------
↓
------------------------------------
HTML hiển thị form đã có sẵn dữ liệu|
------------------------------------

Các biểu thức Thymeleaf sử dụng
| Mục đích       | Cú pháp                             |                       
| -------------- | ----------------------------------- | 
| Binding object | `th:object="${dish}"`               |                       
| Binding field  | `th:field="*{name}"`                |                      
| URL động       | `@{/bai3/edit/{id}(id=${dish.id})}` |                       
| Literal URL    | `@{                                 | 
