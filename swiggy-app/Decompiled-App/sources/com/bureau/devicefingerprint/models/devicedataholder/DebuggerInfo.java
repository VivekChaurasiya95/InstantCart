package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/DebuggerInfo;", "", "isDebuggerAttached_", "", "isRooted_", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "setDebuggerAttached_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setRooted_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DebuggerInfo {
    private Boolean isDebuggerAttached_;
    private Boolean isRooted_;

    public /* synthetic */ DebuggerInfo(Boolean bool, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : bool2);
    }

    /* JADX INFO: renamed from: isDebuggerAttached_, reason: from getter */
    public final Boolean getIsDebuggerAttached_() {
        return this.isDebuggerAttached_;
    }

    /* JADX INFO: renamed from: isRooted_, reason: from getter */
    public final Boolean getIsRooted_() {
        return this.isRooted_;
    }

    public final void setDebuggerAttached_(Boolean bool) {
        this.isDebuggerAttached_ = bool;
    }

    public final void setRooted_(Boolean bool) {
        this.isRooted_ = bool;
    }

    public DebuggerInfo(Boolean bool, Boolean bool2) {
        this.isDebuggerAttached_ = bool;
        this.isRooted_ = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DebuggerInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
