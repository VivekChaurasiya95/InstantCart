package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r2 {

    @NotNull
    public static final q2 Companion = new q2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26478a;
    public final String b;

    public /* synthetic */ r2(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f26478a = null;
        } else {
            this.f26478a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return Intrinsics.e(this.f26478a, r2Var.f26478a) && Intrinsics.e(this.b, r2Var.b);
    }

    public final int hashCode() {
        String str = this.f26478a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("WifiInfo(bssid=", this.f26478a, ", ssid=", this.b, ")");
    }

    public r2(String str, String str2) {
        this.f26478a = str;
        this.b = str2;
    }
}
