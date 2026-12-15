package org.sqa.music_online.common;

public class SuccessResponseData extends ResponseData {
    public SuccessResponseData(String msg, Object data) {
        super(200, msg, data);
    }
}
