package org.sqa.music_online.common;

import java.io.Serializable;

public class ResponseData implements Serializable {

    private static final long serialVersionUID = -201431611453203891L;

    private Integer code;

    private String msg;

    private Object data;

    public ResponseData(Integer code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public static SuccessResponseData success() {
        return new SuccessResponseData("success", null);
    }

    public static SuccessResponseData success(Object data) {
        return new SuccessResponseData("success", data);
    }

    public static SuccessResponseData success(String msg, Object data) {
        return new SuccessResponseData(msg, data);
    }

    public static ErrorResponseData error(Integer code, String msg) {
        return new ErrorResponseData(code, msg);
    }
}
