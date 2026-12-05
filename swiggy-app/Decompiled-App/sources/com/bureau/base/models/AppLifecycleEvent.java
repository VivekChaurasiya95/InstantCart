package com.bureau.base.models;

import androidx.annotation.Keep;
import androidx.compose.ui.unit.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bureau/base/models/AppLifecycleEvent;", "", "status", "", "ts", "", "(Ljava/lang/String;J)V", "getStatus", "()Ljava/lang/String;", "getTs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AppLifecycleEvent {

    @NotNull
    private final String status;
    private final long ts;

    public AppLifecycleEvent(@NotNull String str, long j2) {
        str.getClass();
        this.status = str;
        this.ts = j2;
    }

    public static /* synthetic */ AppLifecycleEvent copy$default(AppLifecycleEvent appLifecycleEvent, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appLifecycleEvent.status;
        }
        if ((i2 & 2) != 0) {
            j2 = appLifecycleEvent.ts;
        }
        return appLifecycleEvent.copy(str, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTs() {
        return this.ts;
    }

    @NotNull
    public final AppLifecycleEvent copy(@NotNull String status, long ts) {
        status.getClass();
        return new AppLifecycleEvent(status, ts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppLifecycleEvent)) {
            return false;
        }
        AppLifecycleEvent appLifecycleEvent = (AppLifecycleEvent) other;
        return Intrinsics.e(this.status, appLifecycleEvent.status) && this.ts == appLifecycleEvent.ts;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final long getTs() {
        return this.ts;
    }

    public int hashCode() {
        return Long.hashCode(this.ts) + (this.status.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sbO = a.o(this.ts, "AppLifecycleEvent(status=", this.status, ", ts=");
        sbO.append(")");
        return sbO.toString();
    }
}
