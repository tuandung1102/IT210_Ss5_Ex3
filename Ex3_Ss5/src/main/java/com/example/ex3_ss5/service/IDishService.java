package com.example.ex3_ss5.service;

import com.example.ex3_ss5.model.Dish;
import java.util.List;

public interface IDishService {
    // Lấy danh sách tất cả món ăn
    List<Dish> findAll();

    // Tìm một món ăn cụ thể theo ID (Dùng cho tính năng Chỉnh sửa)
    Dish findById(int id);

    // Cập nhật thông tin món ăn sau khi sửa
    void update(Dish dish);
}