package org.example.yingaicodemother.common;

import lombok.Data;
import org.example.yingaicodemother.exception.ErrorCode;

import java.io.Serializable;

@Data
public class BaseResponse<T> implements Serializable { //      继承该类的作用主要目的
//    序列化支持：使 BaseResponse 对象能够被序列化，转换为字节流进行传输或存储
//    网络传输：在分布式系统中通过网络传递响应对象
//    持久化存储：将响应对象保存到文件或数据库中
    private int code;
    private T data;//由于不知道数据的类型就使用泛型
    private String message;//为非业务内容，用以生成本次操作的情况

    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public BaseResponse(int code, T data) {
        this.code = code;
        this.data = data;
        message="";
    }

    public BaseResponse(ErrorCode errorCode){
        this(errorCode.getCode(),null,errorCode.getMessage());
    }
}
