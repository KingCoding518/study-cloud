package com.atguigu.storage.bean;

import lombok.Data;

import java.io.Serializable;

/**
 * @TableName storage_tbl
 */
@Data
public class StorageTbl implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String commodityCode;
    private Integer count;
}