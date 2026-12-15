package org.sqa.music_online.common;

public class ErrorResponseData extends ResponseData {
    public ErrorResponseData(Integer code, String msg) {
        super(code, msg, null);
    }
}
