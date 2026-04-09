package com.example.ex3_ss5.service;

import com.example.ex3_ss5.model.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishServiceImpl implements IDishService {

    // Tạo danh sách giả lập dữ liệu (Mock data)
    private static List<Dish> dishes = new ArrayList<>();

    static {
        dishes.add(new Dish(1, "Phở Bò", 50000));
        dishes.add(new Dish(2, "Bún Chả", 45000));
        dishes.add(new Dish(3, "Bánh Mì", 20000));
    }

    @Override
    public List<Dish> findAll() {
        return dishes;
    }

    @Override
    public Dish findById(int id) {
        // Duyệt danh sách để tìm món ăn có ID khớp
        return dishes.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null); // Trả về null nếu không tìm thấy (để Controller bắt lỗi)
    }

    @Override
    public void update(Dish dish) {
        // Tìm vị trí món ăn cũ và thay thế bằng thông tin mới
        for (int i = 0; i < dishes.size(); i++) {
            if (dishes.get(i).getId() == dish.getId()) {
                dishes.set(i, dish);
                break;
            }
        }
    }
}