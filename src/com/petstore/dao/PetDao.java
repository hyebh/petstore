package com.petstore.dao;

import com.petstore.bean.Pet;
import com.petstore.util.JDBCTools;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PetDao {

    public List<Pet> findAll() {
        List<Pet> list = new ArrayList<>();
        String sql = "select * from pets order by category_id, id";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(toPet(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException("查询宠物失败", e);
        }
        return list;
    }

    public Pet findById(int id) {
        String sql = "select * from pets where id = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toPet(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException("按编号查询宠物失败", e);
        }
    }

    /** 查某个分类下的全部宠物，用于分类列表页 */
    public List<Pet> findByCategory(int categoryId) {
        List<Pet> list = new ArrayList<>();
        String sql = "select * from pets where category_id = ? order by id";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(toPet(rs));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("按分类查询宠物失败", e);
        }
        return list;
    }

    /** 按关键字模糊搜索：名称、大类、描述任意一项包含即可 */
    public List<Pet> findByKeyword(String keyword) {
        List<Pet> list = new ArrayList<>();
        String sql = "select * from pets where title like ? or tag like ? or descs like ? "
                + "order by category_id, id";
        String like = "%" + keyword + "%";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(toPet(rs));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("搜索宠物失败", e);
        }
        return list;
    }

    private Pet toPet(ResultSet rs) throws Exception {
        Pet p = new Pet();
        p.setId(rs.getInt("id"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setTitle(rs.getString("title"));
        p.setTag(rs.getString("tag"));
        p.setPhoto(rs.getString("photo"));
        p.setPrice(rs.getBigDecimal("price"));
        p.setStock(rs.getInt("stock"));
        p.setDescs(rs.getString("descs"));
        return p;
    }

    /** 新增宠物，返回新宠物编号 */
    public int save(Pet p) {
        String sql = "insert into pets(category_id, title, tag, photo, price, stock, descs) "
                + "values(?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getCategoryId());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getTag());
            ps.setString(4, p.getPhoto());
            ps.setBigDecimal(5, p.getPrice());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getDescs());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (Exception e) {
            throw new RuntimeException("新增宠物失败", e);
        }
    }

    public void update(Pet p) {
        String sql = "update pets set category_id = ?, title = ?, tag = ?, photo = ?, "
                + "price = ?, stock = ?, descs = ? where id = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getCategoryId());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getTag());
            ps.setString(4, p.getPhoto());
            ps.setBigDecimal(5, p.getPrice());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getDescs());
            ps.setInt(8, p.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("修改宠物失败", e);
        }
    }

    /** 删除宠物；若该宠物已被订单引用，数据库外键会阻止删除，异常抛给上层处理 */
    public void delete(int id) {
        String sql = "delete from pets where id = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除宠物失败", e);
        }
    }
}
