package com.atguigu.order.bean;

import lombok.Data;

import java.io.Serializable;

/**
 * @TableName order_tbl
 */
@Data
public class OrderTbl implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String userId;
    private String commodityCode;
    private Integer count;
    private Integer money;
}