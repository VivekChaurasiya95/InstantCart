package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j8 extends k8 {

    @NotNull
    public static final i8 Companion = new i8();
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f26201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f26202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f26204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f26205h;

    public /* synthetic */ j8(int i2, float f2, float f3, Float f4, Float f5, boolean z, boolean z2, float f6) {
        if (115 != (i2 & 115)) {
            kotlinx.serialization.internal.a2.b(i2, 115, h8.f26178a.getDescriptor());
            throw null;
        }
        this.b = f2;
        this.f26200c = f3;
        if ((i2 & 4) == 0) {
            this.f26201d = null;
        } else {
            this.f26201d = f4;
        }
        if ((i2 & 8) == 0) {
            this.f26202e = null;
        } else {
            this.f26202e = f5;
        }
        this.f26203f = z;
        this.f26204g = z2;
        this.f26205h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j8)) {
            return false;
        }
        j8 j8Var = (j8) obj;
        return Float.compare(this.b, j8Var.b) == 0 && Float.compare(this.f26200c, j8Var.f26200c) == 0 && Intrinsics.e(this.f26201d, j8Var.f26201d) && Intrinsics.e(this.f26202e, j8Var.f26202e) && this.f26203f == j8Var.f26203f && this.f26204g == j8Var.f26204g && Float.compare(this.f26205h, j8Var.f26205h) == 0;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.f26200c, Float.hashCode(this.b) * 31, 31);
        Float f2 = this.f26201d;
        int iHashCode = (iC + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f26202e;
        return Float.hashCode(this.f26205h) + defpackage.w.c(defpackage.w.c((iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31, 31, this.f26203f), 31, this.f26204g);
    }

    public final String toString() {
        StringBuilder sbT = defpackage.w.t("TiltEffect(intensity=", this.b, ", sensitivity=", this.f26200c, ", sensitivityX=");
        sbT.append(this.f26201d);
        sbT.append(", sensitivityY=");
        sbT.append(this.f26202e);
        sbT.append(", enableX=");
        com.airbnb.lottie.compose.a.A(sbT, this.f26203f, ", enableY=", this.f26204g, ", smoothing=");
        return androidx.activity.a.h(this.f26205h, ")", sbT);
    }
}
