package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/NdkInfo;", "", "applicationId_", "", "installPath_", "(Ljava/lang/String;Ljava/lang/String;)V", "getApplicationId_", "()Ljava/lang/String;", "setApplicationId_", "(Ljava/lang/String;)V", "getInstallPath_", "setInstallPath_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NdkInfo {
    private String applicationId_;
    private String installPath_;

    public /* synthetic */ NdkInfo(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public final String getApplicationId_() {
        return this.applicationId_;
    }

    public final String getInstallPath_() {
        return this.installPath_;
    }

    public final void setApplicationId_(String str) {
        this.applicationId_ = str;
    }

    public final void setInstallPath_(String str) {
        this.installPath_ = str;
    }

    public NdkInfo(String str, String str2) {
        this.applicationId_ = str;
        this.installPath_ = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NdkInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
