package com.moengage.core.internal.model.data;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24288a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f24289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f24290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f24291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f24293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f24294h;

    public x(int i2, String str, Integer num, Integer num2, Integer num3, String str2, Integer num4, String str3) {
        androidx.compose.ui.unit.a.w(Build.VERSION.RELEASE, Build.DEVICE, Build.MODEL, Build.PRODUCT, Build.MANUFACTURER);
        this.f24288a = i2;
        this.b = str;
        this.f24289c = num;
        this.f24290d = num2;
        this.f24291e = num3;
        this.f24292f = str2;
        this.f24293g = num4;
        this.f24294h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        String str = Build.VERSION.RELEASE;
        if (!Intrinsics.e(str, str) || this.f24288a != xVar.f24288a) {
            return false;
        }
        String str2 = Build.DEVICE;
        if (!Intrinsics.e(str2, str2)) {
            return false;
        }
        String str3 = Build.MODEL;
        if (!Intrinsics.e(str3, str3)) {
            return false;
        }
        String str4 = Build.PRODUCT;
        if (!Intrinsics.e(str4, str4)) {
            return false;
        }
        String str5 = Build.MANUFACTURER;
        return Intrinsics.e(str5, str5) && Intrinsics.e(this.b, xVar.b) && Intrinsics.e(this.f24289c, xVar.f24289c) && Intrinsics.e(this.f24290d, xVar.f24290d) && Intrinsics.e(this.f24291e, xVar.f24291e) && Intrinsics.e(this.f24292f, xVar.f24292f) && Intrinsics.e(this.f24293g, xVar.f24293g) && Intrinsics.e(this.f24294h, xVar.f24294h);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f24288a, Build.VERSION.RELEASE.hashCode() * 31, 31), 31, Build.DEVICE), 31, Build.MODEL), 31, Build.PRODUCT), 31, Build.MANUFACTURER);
        String str = this.b;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f24289c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f24290d;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f24291e;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.f24292f;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.f24293g;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.f24294h;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo(osVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append(", osApiLevel=");
        sb.append(this.f24288a);
        sb.append(", name=");
        sb.append(Build.DEVICE);
        sb.append(", model=");
        sb.append(Build.MODEL);
        sb.append(", product=");
        sb.append(Build.PRODUCT);
        sb.append(", manufacturer=");
        sb.append(Build.MANUFACTURER);
        sb.append(", carrier=");
        sb.append(this.b);
        sb.append(", densityDpi=");
        sb.append(this.f24289c);
        sb.append(", width=");
        sb.append(this.f24290d);
        sb.append(", height=");
        sb.append(this.f24291e);
        sb.append(", gaid=");
        sb.append(this.f24292f);
        sb.append(", isLimitedAdTracking=");
        sb.append(this.f24293g);
        sb.append(", androidId=");
        return androidx.camera.camera2.internal.l.t(sb, this.f24294h, ')');
    }
}
