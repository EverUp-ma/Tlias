package com.myb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 该实体类负责封装班级
 **/

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Clazz {
    /* 班级基本信息 */
    private Integer id;    // 班级id
    private String name;   // 班级名称
    private String room;   // 班级所在教室
    private LocalDate beginDate;    // 开班时间
    private LocalDate endDate;      // 结课时间
    private Integer masterId;      // 班主任id
    private Integer subject;      // 学科
    private LocalDateTime createTime;  // 创建时间
    private LocalDateTime updateTime;  // 修改时间

    /* 新添加项，用于封装查询结果 */
    private String masterName;   // 班主任姓名
    private String status;     // 班级状态 - 为开班，在读，已结课
}