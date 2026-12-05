package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class u0 {

    @NotNull
    public static final t0 Companion = new t0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26492a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26495e;

    public /* synthetic */ u0(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            kotlinx.serialization.internal.a2.b(i2, 31, s0.f26480a.getDescriptor());
            throw null;
        }
        this.f26492a = str;
        this.b = str2;
        this.f26493c = str3;
        this.f26494d = str4;
        this.f26495e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.e(this.f26492a, u0Var.f26492a) && Intrinsics.e(this.b, u0Var.b) && Intrinsics.e(this.f26493c, u0Var.f26493c) && Intrinsics.e(this.f26494d, u0Var.f26494d) && Intrinsics.e(this.f26495e, u0Var.f26495e);
    }

    public final int hashCode() {
        return this.f26495e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f26492a.hashCode() * 31, 31, this.b), 31, this.f26493c), 31, this.f26494d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("FjsSignal(signalName=", this.f26492a, ", signalValue=", this.b, ", stabilityLevel=");
        androidx.compose.ui.unit.a.z(sbW, this.f26493c, ", versionStart=", this.f26494d, ", versionEnd=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f26495e, ")");
    }

    public u0(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.D(str2, str3, str4, str5);
        this.f26492a = str;
        this.b = str2;
        this.f26493c = str3;
        this.f26494d = str4;
        this.f26495e = str5;
    }
}
