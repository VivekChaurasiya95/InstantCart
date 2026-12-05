package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/BApplicationInfo;", "", "packageName_", "", "installTime", "", "(Ljava/lang/String;J)V", "getInstallTime", "()J", "getPackageName_", "()Ljava/lang/String;", "setPackageName_", "(Ljava/lang/String;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BApplicationInfo {
    private final long installTime;
    private String packageName_;

    public /* synthetic */ BApplicationInfo(String str, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? -1L : j2);
    }

    public final long getInstallTime() {
        return this.installTime;
    }

    public final String getPackageName_() {
        return this.packageName_;
    }

    public final void setPackageName_(String str) {
        this.packageName_ = str;
    }

    public BApplicationInfo(String str, long j2) {
        this.packageName_ = str;
        this.installTime = j2;
    }

    public BApplicationInfo() {
        this(null, 0L, 3, null);
    }
}
