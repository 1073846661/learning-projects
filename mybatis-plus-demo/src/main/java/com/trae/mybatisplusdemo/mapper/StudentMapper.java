package com.trae.mybatisplusdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.trae.mybatisplusdemo.entity.Student;

/**
 * Mapper 接口 —— 继承 BaseMapper 就自动拥有 CRUD 方法
 *
 * 不需要写任何 SQL，也不需要 XML 映射文件。
 * 继承 BaseMapper<Student> 后，MP 自动给你提供：
 *   insert / deleteById / updateById / selectById / selectList / selectCount ...
 * 这些方法的底层就是你上周手写的 PreparedStatement。
 */
public interface StudentMapper extends BaseMapper<Student> {
}
