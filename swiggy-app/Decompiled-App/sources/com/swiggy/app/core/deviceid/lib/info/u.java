package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class u {

    @NotNull
    public static final t Companion = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26491a;
    public final String b;

    public /* synthetic */ u(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f26491a = null;
        } else {
            this.f26491a = str;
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
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f26491a, uVar.f26491a) && Intrinsics.e(this.b, uVar.b);
    }

    public final int hashCode() {
        String str = this.f26491a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CarrierInfo(name=", this.f26491a, ", country=", this.b, ")");
    }

    public u(String str, String str2) {
        this.f26491a = str;
        this.b = str2;
    }
}
