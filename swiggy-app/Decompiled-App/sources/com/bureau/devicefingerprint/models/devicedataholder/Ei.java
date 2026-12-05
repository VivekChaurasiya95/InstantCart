package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/Ei;", "", "q5", "", "q6", "q7", "q8", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getQ5", "()Ljava/lang/Boolean;", "setQ5", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getQ6", "setQ6", "getQ7", "setQ7", "getQ8", "setQ8", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Ei {
    private Boolean q5;
    private Boolean q6;
    private Boolean q7;
    private Boolean q8;

    public /* synthetic */ Ei(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : bool2, (i2 & 4) != 0 ? null : bool3, (i2 & 8) != 0 ? null : bool4);
    }

    public final Boolean getQ5() {
        return this.q5;
    }

    public final Boolean getQ6() {
        return this.q6;
    }

    public final Boolean getQ7() {
        return this.q7;
    }

    public final Boolean getQ8() {
        return this.q8;
    }

    public final void setQ5(Boolean bool) {
        this.q5 = bool;
    }

    public final void setQ6(Boolean bool) {
        this.q6 = bool;
    }

    public final void setQ7(Boolean bool) {
        this.q7 = bool;
    }

    public final void setQ8(Boolean bool) {
        this.q8 = bool;
    }

    public Ei(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.q5 = bool;
        this.q6 = bool2;
        this.q7 = bool3;
        this.q8 = bool4;
    }

    public Ei() {
        this(null, null, null, null, 15, null);
    }
}
