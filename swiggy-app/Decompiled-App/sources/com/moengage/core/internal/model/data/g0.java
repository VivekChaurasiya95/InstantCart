package com.moengage.core.internal.model.data;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g0 {

    @NotNull
    public static final f0 Companion = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24257a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f24261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f24262g;

    public /* synthetic */ g0(int i2, String str, String str2, String str3, String str4, String str5, Integer num, Boolean bool) {
        if (25 != (i2 & 25)) {
            a2.b(i2, 25, e0.f24247a.getDescriptor());
            throw null;
        }
        this.f24257a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f24258c = null;
        } else {
            this.f24258c = str3;
        }
        this.f24259d = str4;
        this.f24260e = str5;
        if ((i2 & 32) == 0) {
            this.f24261f = null;
        } else {
            this.f24261f = num;
        }
        if ((i2 & 64) == 0) {
            this.f24262g = null;
        } else {
            this.f24262g = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f24257a, g0Var.f24257a) && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f24258c, g0Var.f24258c) && Intrinsics.e(this.f24259d, g0Var.f24259d) && Intrinsics.e(this.f24260e, g0Var.f24260e) && Intrinsics.e(this.f24261f, g0Var.f24261f) && Intrinsics.e(this.f24262g, g0Var.f24262g);
    }

    public final int hashCode() {
        int iHashCode = this.f24257a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f24258c;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f24259d), 31, this.f24260e);
        Integer num = this.f24261f;
        int iHashCode3 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f24262g;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "ViewInfo(eventAction=" + this.f24257a + ", eventAttributes=" + this.b + ", eventCustomAttributes=" + this.f24258c + ", eventGTime=" + this.f24259d + ", eventLTime=" + this.f24260e + ", nonInteractiveEvent=" + this.f24261f + ", isPortfolioAttr=" + this.f24262g + ')';
    }
}
