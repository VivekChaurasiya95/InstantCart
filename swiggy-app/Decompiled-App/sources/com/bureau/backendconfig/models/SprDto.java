package com.bureau.backendconfig.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/bureau/backendconfig/models/SprDto;", "", "_m", "Lcom/bureau/backendconfig/models/MDto;", "enabled", "", "(Lcom/bureau/backendconfig/models/MDto;Ljava/lang/Boolean;)V", "get_m", "()Lcom/bureau/backendconfig/models/MDto;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SprDto {
    private final MDto _m;
    private final Boolean enabled;

    public SprDto(MDto mDto, Boolean bool) {
        this._m = mDto;
        this.enabled = bool;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final MDto get_m() {
        return this._m;
    }
}
