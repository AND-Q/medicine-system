package com.ruoyi.medicine.common;

import lombok.Data;
import java.io.Serializable;

/**
 * 通用响应对象
 * @param <T> 数据类型
 */
@Data
public class R<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 成功
     */
    public static final int SUCCESS = 200;

    /**
     * 失败
     */
    public static final int FAIL = 500;

    /**
     * 状态码
     */
    private int code;

    /**
     * 消息
     */
    private String msg;

    /**
     * 数据
     */
    private T data;

    /**
     * 初始化一个新创建的 R 对象
     */
    public R() {
    }

    /**
     * 初始化一个新创建的 R 对象
     * 
     * @param code 状态码
     * @param msg 返回内容
     */
    public R(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    /**
     * 初始化一个新创建的 R 对象
     * 
     * @param code 状态码
     * @param msg 返回内容
     * @param data 数据对象
     */
    public R(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    /**
     * 返回成功消息
     * 
     * @return 成功消息
     */
    public static <T> R<T> ok() {
        return new R<>(SUCCESS, "操作成功");
    }

    /**
     * 返回成功数据
     * 
     * @param data 数据
     * @return 成功消息
     */
    public static <T> R<T> ok(T data) {
        return new R<>(SUCCESS, "操作成功", data);
    }

    /**
     * 返回成功消息
     * 
     * @param msg 返回内容
     * @return 成功消息
     */
    public static <T> R<T> ok(String msg) {
        return new R<>(SUCCESS, msg);
    }

    /**
     * 返回成功消息
     * 
     * @param msg 返回内容
     * @param data 数据
     * @return 成功消息
     */
    public static <T> R<T> ok(String msg, T data) {
        return new R<>(SUCCESS, msg, data);
    }

    /**
     * 返回错误消息
     * 
     * @return 错误消息
     */
    public static <T> R<T> fail() {
        return new R<>(FAIL, "操作失败");
    }

    /**
     * 返回错误消息
     * 
     * @param msg 返回内容
     * @return 错误消息
     */
    public static <T> R<T> fail(String msg) {
        return new R<>(FAIL, msg);
    }

    /**
     * 返回错误消息
     * 
     * @param code 状态码
     * @param msg 返回内容
     * @return 错误消息
     */
    public static <T> R<T> fail(int code, String msg) {
        return new R<>(code, msg);
    }
} 