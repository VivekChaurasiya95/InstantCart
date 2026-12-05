package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class y0 {

    @NotNull
    public static final x0 Companion = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26514a;

    public /* synthetic */ y0(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f26514a = null;
        } else {
            this.f26514a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && Intrinsics.e(this.f26514a, ((y0) obj).f26514a);
    }

    public final int hashCode() {
        String str = this.f26514a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("GpuInfo(glesVersion=", this.f26514a, ")");
    }

    public y0(String str) {
        this.f26514a = str;
    }
}
