package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p0 {

    @NotNull
    public static final o0 Companion = new o0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26466a;

    public /* synthetic */ p0(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f26466a = null;
        } else {
            this.f26466a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0) && Intrinsics.e(this.f26466a, ((p0) obj).f26466a);
    }

    public final int hashCode() {
        String str = this.f26466a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FingerPrintSensorInfo(sensorStatus=", this.f26466a, ")");
    }

    public p0(String str) {
        this.f26466a = str;
    }
}
