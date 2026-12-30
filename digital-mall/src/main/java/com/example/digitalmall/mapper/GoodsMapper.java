package com.example.digitalmall.mapper;

import com.example.digitalmall.entity.Goods;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface GoodsMapper {

    @Select("""
            <script>
                SELECT * FROM goods
                WHERE status = 1
                <if test="categoryId != null">
                    AND category_id = #{categoryId}
                </if>
                <if test="keyword != null and keyword != ''">
                    AND (
                        name LIKE CONCAT('%', #{keyword}, '%')
                        OR description LIKE CONCAT('%', #{keyword}, '%')
                    )
                </if>
                ORDER BY sales DESC
            </script>
            """)
    List<Goods> selectList(
            @Param("categoryId") Long categoryId,
            @Param("keyword") String keyword
    );

    @Select("SELECT * FROM goods WHERE id = #{id} AND status = 1")
    Goods selectById(@Param("id") Long id);
}