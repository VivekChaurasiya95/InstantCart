package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w1 {

    @NotNull
    public static final v1 Companion = new v1();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final KSerializer[] f26500k = {null, null, null, null, null, null, null, null, null, new kotlinx.serialization.internal.e(a.f26384a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26501a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f26505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f26508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f26509j;

    public /* synthetic */ w1(int i2, String str, String str2, String str3, int i3, boolean z, long j2, String str4, String str5, String str6, List list) {
        if (639 != (i2 & 639)) {
            kotlinx.serialization.internal.a2.b(i2, 639, u1.f26496a.getDescriptor());
            throw null;
        }
        this.f26501a = str;
        this.b = str2;
        this.f26502c = str3;
        this.f26503d = i3;
        this.f26504e = z;
        this.f26505f = j2;
        this.f26506g = str4;
        if ((i2 & 128) == 0) {
            this.f26507h = null;
        } else {
            this.f26507h = str5;
        }
        if ((i2 & 256) == 0) {
            this.f26508i = null;
        } else {
            this.f26508i = str6;
        }
        this.f26509j = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return Intrinsics.e(this.f26501a, w1Var.f26501a) && Intrinsics.e(this.b, w1Var.b) && Intrinsics.e(this.f26502c, w1Var.f26502c) && this.f26503d == w1Var.f26503d && this.f26504e == w1Var.f26504e && this.f26505f == w1Var.f26505f && Intrinsics.e(this.f26506g, w1Var.f26506g) && Intrinsics.e(this.f26507h, w1Var.f26507h) && Intrinsics.e(this.f26508i, w1Var.f26508i) && Intrinsics.e(this.f26509j, w1Var.f26509j);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f26503d, defpackage.w.b(defpackage.w.b(this.f26501a.hashCode() * 31, 31, this.b), 31, this.f26502c), 31), 31, this.f26504e), 31, this.f26505f), 31, this.f26506g);
        String str = this.f26507h;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26508i;
        return this.f26509j.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PackageManagerInfo(clientAppName=", this.f26501a, ", clientAppPackage=", this.b, ", clientAppVersionName=");
        androidx.compose.ui.unit.a.y(sbW, this.f26502c, ", clientAppVersionCode=", this.f26503d, ", isPackageDebuggable=");
        sbW.append(this.f26504e);
        sbW.append(", clientAppInstallTime=");
        sbW.append(this.f26505f);
        androidx.compose.ui.unit.a.z(sbW, ", clientAppInstallPath=", this.f26506g, ", installSource=", this.f26507h);
        sbW.append(", signatureHashcode=");
        sbW.append(this.f26508i);
        sbW.append(", applicationList=");
        sbW.append(this.f26509j);
        sbW.append(")");
        return sbW.toString();
    }

    public w1(String str, String str2, String str3, int i2, boolean z, long j2, String str4, String str5, String str6, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f26501a = str;
        this.b = str2;
        this.f26502c = str3;
        this.f26503d = i2;
        this.f26504e = z;
        this.f26505f = j2;
        this.f26506g = str4;
        this.f26507h = str5;
        this.f26508i = str6;
        this.f26509j = list;
    }
}
