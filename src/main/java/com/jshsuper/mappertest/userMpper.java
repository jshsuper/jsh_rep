package com.jshsuper.mappertest;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface userMpper {
    @Select("select * from users")
    List<userEntity> findAll();

    @Select("select * from users where id = #{id}")
    userEntity findById(@Param("id") int id);
}
