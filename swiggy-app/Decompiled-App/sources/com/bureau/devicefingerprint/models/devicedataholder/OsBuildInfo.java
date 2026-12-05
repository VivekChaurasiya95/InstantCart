package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u0006'"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/OsBuildInfo;", "", "androidVersion_", "", "fingerprint_", "kernelVersion_", "manufacturerName_", "modelName_", "sdkVersion_", "board_", "device_", "host_", "product_", "brand_", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAndroidVersion_", "()Ljava/lang/String;", "setAndroidVersion_", "(Ljava/lang/String;)V", "getBoard_", "setBoard_", "getBrand_", "setBrand_", "getDevice_", "setDevice_", "getFingerprint_", "setFingerprint_", "getHost_", "setHost_", "getKernelVersion_", "setKernelVersion_", "getManufacturerName_", "setManufacturerName_", "getModelName_", "setModelName_", "getProduct_", "setProduct_", "getSdkVersion_", "setSdkVersion_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OsBuildInfo {
    private String androidVersion_;
    private String board_;
    private String brand_;
    private String device_;
    private String fingerprint_;
    private String host_;
    private String kernelVersion_;
    private String manufacturerName_;
    private String modelName_;
    private String product_;
    private String sdkVersion_;

    public /* synthetic */ OsBuildInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : str10, (i2 & 1024) != 0 ? null : str11);
    }

    public final String getAndroidVersion_() {
        return this.androidVersion_;
    }

    public final String getBoard_() {
        return this.board_;
    }

    public final String getBrand_() {
        return this.brand_;
    }

    public final String getDevice_() {
        return this.device_;
    }

    public final String getFingerprint_() {
        return this.fingerprint_;
    }

    public final String getHost_() {
        return this.host_;
    }

    public final String getKernelVersion_() {
        return this.kernelVersion_;
    }

    public final String getManufacturerName_() {
        return this.manufacturerName_;
    }

    public final String getModelName_() {
        return this.modelName_;
    }

    public final String getProduct_() {
        return this.product_;
    }

    public final String getSdkVersion_() {
        return this.sdkVersion_;
    }

    public final void setAndroidVersion_(String str) {
        this.androidVersion_ = str;
    }

    public final void setBoard_(String str) {
        this.board_ = str;
    }

    public final void setBrand_(String str) {
        this.brand_ = str;
    }

    public final void setDevice_(String str) {
        this.device_ = str;
    }

    public final void setFingerprint_(String str) {
        this.fingerprint_ = str;
    }

    public final void setHost_(String str) {
        this.host_ = str;
    }

    public final void setKernelVersion_(String str) {
        this.kernelVersion_ = str;
    }

    public final void setManufacturerName_(String str) {
        this.manufacturerName_ = str;
    }

    public final void setModelName_(String str) {
        this.modelName_ = str;
    }

    public final void setProduct_(String str) {
        this.product_ = str;
    }

    public final void setSdkVersion_(String str) {
        this.sdkVersion_ = str;
    }

    public OsBuildInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.androidVersion_ = str;
        this.fingerprint_ = str2;
        this.kernelVersion_ = str3;
        this.manufacturerName_ = str4;
        this.modelName_ = str5;
        this.sdkVersion_ = str6;
        this.board_ = str7;
        this.device_ = str8;
        this.host_ = str9;
        this.product_ = str10;
        this.brand_ = str11;
    }

    public OsBuildInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }
}
