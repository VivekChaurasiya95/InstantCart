package com.wibmo.threeds2.sdk.pojo;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class ErrorDetail implements Serializable {
    private static final long serialVersionUID = 1;
    private String errorCode;
    private String errorDescription;
    private String errorDetail;
    private String messageType;
    private String messageVersion;

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public String getErrorDetail() {
        return this.errorDetail;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getMessageVersion() {
        return this.messageVersion;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    public void setErrorDetail(String str) {
        this.errorDetail = str;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setMessageVersion(String str) {
        this.messageVersion = str;
    }
}
