package com.petstore.dao;

import com.petstore.bean.Category;
import com.petstore.util.JDBCTools;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategoryDao {

    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        String sql = "select category_id, name, description from category order by category_id";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Category c = new Category();
                c.setCategoryId(rs.getInt("category_id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询分类失败", e);
        }
        return list;
    }

    public Category findById(int categoryId) {
        String sql = "select category_id, name, description from category where category_id = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Category c = new Category();
                c.setCategoryId(rs.getInt("category_id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                return c;
            }
        } catch (Exception e) {
            throw new RuntimeException("按编号查询分类失败", e);
        }
    }

    /** 新增分类，返回自动生成的分类编号 */
    public int save(Category c) {
        String sql = "insert into category(name, description) values(?, ?)";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (Exception e) {
            throw new RuntimeException("新增分类失败", e);
        }
    }

    public void update(Category c) {
        String sql = "update category set name = ?, description = ? where category_id = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getCategoryId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("修改分类失败", e);
        }
    }

    /** 删除分类，调用前必须先确认该分类下没有宠物 */
    public void delete(int categoryId) {
        String sql = "delete from category where category_id = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除分类失败", e);
        }
    }
}
