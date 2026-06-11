package com.opera.mapper;

import com.opera.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 用户Mapper接口
 */
@Mapper
public interface UserMapper {

    /**
     * 根据用户名查询用户
     */
    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(String username);

    /**
     * 根据ID查询用户
     */
    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Long id);

    /**
     * 插入用户
     */
    @Insert("INSERT INTO user(username, password, nickname, email, phone, role_type, points, status) " +
            "VALUES(#{username}, #{password}, #{nickname}, #{email}, #{phone}, #{roleType}, #{points}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    /**
     * 更新用户
     */
    @Update("UPDATE user SET nickname=#{nickname}, email=#{email}, phone=#{phone}, " +
            "avatar_url=#{avatarUrl}, points=#{points}, status=#{status} WHERE id=#{id}")
    int update(User user);

    /**
     * 更新用户积分
     */
    @Update("UPDATE user SET points = points + #{points} WHERE id = #{userId}")
    int updatePoints(@Param("userId") Long userId, @Param("points") Integer points);

    /**
     * 修改密码
     */
    @Update("UPDATE user SET password = #{password} WHERE id = #{userId}")
    int updatePassword(@Param("userId") Long userId, @Param("password") String password);

    /**
     * 查询所有用户(分页)
     */
    List<User> selectAll(@Param("offset") Integer offset, @Param("limit") Integer limit);

    /**
     * 查询用户总数
     */
    @Select("SELECT COUNT(*) FROM user")
    Long selectCount();

    /**
     * 删除用户
     */
    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);
}
