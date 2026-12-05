package com.wibmo.threeds2.sdk.pojo;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class AcsRenderingType implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("interface")
    private String deviceInterface;
    private String uiType;

    public String getInterface() {
        return this.deviceInterface;
    }

    public String getUiType() {
        return this.uiType;
    }

    public void setInterface(String str) {
        this.deviceInterface = str;
    }

    public void setUiType(String str) {
        this.uiType = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcsRenderingType{interface=");
        sb.append(this.deviceInterface);
        sb.append(", uiType=");
        return l.t(sb, this.uiType, '}');
    }
}
