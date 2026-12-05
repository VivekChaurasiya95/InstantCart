package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/AppGuidInfo;", "", "appGuid", "", "isTampered", "", "(Ljava/lang/String;Z)V", "getAppGuid", "()Ljava/lang/String;", "()Z", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppGuidInfo {
    private final String appGuid;
    private final boolean isTampered;

    public /* synthetic */ AppGuidInfo(String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? false : z);
    }

    public final String getAppGuid() {
        return this.appGuid;
    }

    /* JADX INFO: renamed from: isTampered, reason: from getter */
    public final boolean getIsTampered() {
        return this.isTampered;
    }

    public AppGuidInfo(String str, boolean z) {
        this.appGuid = str;
        this.isTampered = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppGuidInfo() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
