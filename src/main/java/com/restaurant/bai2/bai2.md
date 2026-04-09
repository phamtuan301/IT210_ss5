Cấu trúc đối tượng Dish
public class Dish {
    private Long id;
    private String name;
    private double price;
    private boolean isAvailable;
}
id: định danh món
name: tên món
price: giá tiền
isAvailable: trạng thái (true = còn hàng, false = hết hàng)


----------------
Client (Browser)|
----------------
↓ HTTP GET /bai2/dishes
---------------------------
Controller (DishController)|
---------------------------
↓ gọi
---------------------
Service (DishService)|
---------------------
↓ trả về List<Dish>
---------------------------------------
Controller addAttribute("dishes", list)|
---------------------------------------
↓
---------------------
View (dish-list.html)|
---------------------
↓ render bằng Thymeleaf
------------------
HTML trả về client|
------------------
