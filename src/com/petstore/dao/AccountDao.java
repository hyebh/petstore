package com.petstore.dao;

import com.petstore.bean.Account;
import com.petstore.util.JDBCTools;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDao {

    /** 按用户名查账户，登录和注册查重都用它 */
    public Account findByUsername(String username) {
        String sql = "select * from account where username = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toAccount(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException("按用户名查询账户失败", e);
        }
    }

    public boolean exists(String username) {
        return findByUsername(username) != null;
    }

    /** 后台统计用：全部账户 */
    public java.util.List<Account> findAll() {
        java.util.List<Account> list = new java.util.ArrayList<Account>();
        String sql = "select * from account order by userid";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(toAccount(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException("查询账户列表失败", e);
        }
        return list;
    }

    /** 新增账户，密码必须是已经加密过的摘要 */
    public void save(Account account) {
        String sql = "insert into account(username, password, email, phone, addr) values(?, ?, ?, ?, ?)";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, account.getUsername());
            ps.setString(2, account.getPassword());
            ps.setString(3, account.getEmail());
            ps.setString(4, account.getPhone());
            ps.setString(5, account.getAddr());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("注册账户失败", e);
        }
    }

    /** 下单时如果还没填过收货地址，就顺手补到账户里 */
    public void updateAddr(int userId, String addr) {
        String sql = "update account set addr = ? where userid = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, addr);
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("保存收货地址失败", e);
        }
    }

    private Account toAccount(ResultSet rs) throws Exception {
        Account a = new Account();
        a.setUserId(rs.getInt("userid"));
        a.setUsername(rs.getString("username"));
        a.setPassword(rs.getString("password"));
        a.setEmail(rs.getString("email"));
        a.setPhone(rs.getString("phone"));
        a.setAddr(rs.getString("addr"));
        a.setRole(rs.getInt("role"));
        return a;
    }
}
