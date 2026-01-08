package org.example.yingaicodemother.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 删除请求包装类
 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * 根据id来进行删除
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}