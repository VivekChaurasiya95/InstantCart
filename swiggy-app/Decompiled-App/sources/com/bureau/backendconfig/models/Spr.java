package com.bureau.backendconfig.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bureau/backendconfig/models/Spr;", "", "_m", "Lcom/bureau/backendconfig/models/M;", "enabled", "", "(Lcom/bureau/backendconfig/models/M;Z)V", "get_m", "()Lcom/bureau/backendconfig/models/M;", "getEnabled", "()Z", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Spr {

    @NotNull
    private final M _m;
    private final boolean enabled;

    public Spr(@NotNull M m2, boolean z) {
        m2.getClass();
        this._m = m2;
        this.enabled = z;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final M get_m() {
        return this._m;
    }
}
