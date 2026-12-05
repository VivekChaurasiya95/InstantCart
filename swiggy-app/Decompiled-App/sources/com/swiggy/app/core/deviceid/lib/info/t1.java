package com.swiggy.app.core.deviceid.lib.info;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class t1 {

    @NotNull
    public static final s1 Companion = new s1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26481a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f26488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f26489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f26490k;

    public /* synthetic */ t1(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if ((i2 & 1) == 0) {
            this.f26481a = null;
        } else {
            this.f26481a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f26482c = null;
        } else {
            this.f26482c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f26483d = null;
        } else {
            this.f26483d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f26484e = null;
        } else {
            this.f26484e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f26485f = null;
        } else {
            this.f26485f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f26486g = null;
        } else {
            this.f26486g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f26487h = null;
        } else {
            this.f26487h = str8;
        }
        if ((i2 & 256) == 0) {
            this.f26488i = null;
        } else {
            this.f26488i = str9;
        }
        if ((i2 & 512) == 0) {
            this.f26489j = null;
        } else {
            this.f26489j = str10;
        }
        if ((i2 & 1024) == 0) {
            this.f26490k = null;
        } else {
            this.f26490k = str11;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return Intrinsics.e(this.f26481a, t1Var.f26481a) && Intrinsics.e(this.b, t1Var.b) && Intrinsics.e(this.f26482c, t1Var.f26482c) && Intrinsics.e(this.f26483d, t1Var.f26483d) && Intrinsics.e(this.f26484e, t1Var.f26484e) && Intrinsics.e(this.f26485f, t1Var.f26485f) && Intrinsics.e(this.f26486g, t1Var.f26486g) && Intrinsics.e(this.f26487h, t1Var.f26487h) && Intrinsics.e(this.f26488i, t1Var.f26488i) && Intrinsics.e(this.f26489j, t1Var.f26489j) && Intrinsics.e(this.f26490k, t1Var.f26490k);
    }

    public final int hashCode() {
        String str = this.f26481a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26482c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26483d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26484e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26485f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f26486g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f26487h;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f26488i;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f26489j;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f26490k;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OsBuildInfo(manufacturerName=", this.f26481a, ", modelName=", this.b, ", product=");
        androidx.compose.ui.unit.a.z(sbW, this.f26482c, ", brand=", this.f26483d, ", osVersion=");
        androidx.compose.ui.unit.a.z(sbW, this.f26484e, ", sdkVersion=", this.f26485f, ", board=");
        androidx.compose.ui.unit.a.z(sbW, this.f26486g, ", device=", this.f26487h, ", fingerprint=");
        androidx.compose.ui.unit.a.z(sbW, this.f26488i, ", kernelVersion=", this.f26489j, ", buildId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f26490k, ")");
    }

    public t1(String str, String str2, String str3, String str4, String str5) {
        String str6 = Build.PRODUCT;
        String str7 = Build.BRAND;
        String str8 = Build.BOARD;
        String str9 = Build.DEVICE;
        String str10 = Build.FINGERPRINT;
        String str11 = Build.ID;
        this.f26481a = str;
        this.b = str2;
        this.f26482c = str6;
        this.f26483d = str7;
        this.f26484e = str3;
        this.f26485f = str4;
        this.f26486g = str8;
        this.f26487h = str9;
        this.f26488i = str10;
        this.f26489j = str5;
        this.f26490k = str11;
    }
}
