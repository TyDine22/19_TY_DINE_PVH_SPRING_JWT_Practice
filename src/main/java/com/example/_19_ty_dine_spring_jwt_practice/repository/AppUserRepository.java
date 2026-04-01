package com.example._19_ty_dine_spring_jwt_practice.repository;

import com.example._19_ty_dine_spring_jwt_practice.model.entity.AppUser;
import com.example._19_ty_dine_spring_jwt_practice.model.request.AppUserRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AppUserRepository {

    @Results(id = "userMapper", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "fullName", column = "full_name"),
            @Result(property = "roles", column = "user_id", many = @Many(select = "getAllRolesByUserId"))
    })
    @Select("""
        SELECT * FROM app_users WHERE email = #{email}
    """)
    AppUser getUserByEmail(String email);

    @Select("""
        SELECT name FROM app_user_role aur
        INNER JOIN app_roles ar
        ON aur.role_id = ar.role_id
        WHERE user_id = #{userId}
    """)
    List<String> getAllRolesByUserId(Long userId);

    @ResultMap("userMapper")
    @Select("""
        INSERT INTO app_users VALUES (default, #{req.username}, #{req.email}, #{req.password}) RETURNING *;
    """)
    AppUser register(@Param("req") AppUserRequest request);

    @Insert("""
        INSERT INTO app_user_role (user_id, role_id) VALUES (#{userId}, #{l});
    """)
    void insertUserAndRole(Long userId, long l);
}