package com.swiggy.app.core.deviceid.lib.info;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i2 {

    @NotNull
    public static final h2 Companion = new h2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26418a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f26424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f26425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f26426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Float f26427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f26428l;

    public /* synthetic */ i2(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Float f2, Long l2, String str8, Float f3, Float f4) {
        if ((i2 & 1) == 0) {
            this.f26418a = null;
        } else {
            this.f26418a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f26419c = null;
        } else {
            this.f26419c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f26420d = null;
        } else {
            this.f26420d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f26421e = null;
        } else {
            this.f26421e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f26422f = null;
        } else {
            this.f26422f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f26423g = null;
        } else {
            this.f26423g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f26424h = null;
        } else {
            this.f26424h = f2;
        }
        if ((i2 & 256) == 0) {
            this.f26425i = null;
        } else {
            this.f26425i = l2;
        }
        if ((i2 & 512) == 0) {
            this.f26426j = null;
        } else {
            this.f26426j = str8;
        }
        if ((i2 & 1024) == 0) {
            this.f26427k = null;
        } else {
            this.f26427k = f3;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f26428l = null;
        } else {
            this.f26428l = f4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return Intrinsics.e(this.f26418a, i2Var.f26418a) && Intrinsics.e(this.b, i2Var.b) && Intrinsics.e(this.f26419c, i2Var.f26419c) && Intrinsics.e(this.f26420d, i2Var.f26420d) && Intrinsics.e(this.f26421e, i2Var.f26421e) && Intrinsics.e(this.f26422f, i2Var.f26422f) && Intrinsics.e(this.f26423g, i2Var.f26423g) && Intrinsics.e(this.f26424h, i2Var.f26424h) && Intrinsics.e(this.f26425i, i2Var.f26425i) && Intrinsics.e(this.f26426j, i2Var.f26426j) && Intrinsics.e(this.f26427k, i2Var.f26427k) && Intrinsics.e(this.f26428l, i2Var.f26428l);
    }

    public final int hashCode() {
        String str = this.f26418a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26419c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26420d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26421e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26422f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f26423g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f2 = this.f26424h;
        int iHashCode8 = (iHashCode7 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l2 = this.f26425i;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str8 = this.f26426j;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f3 = this.f26427k;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f26428l;
        return iHashCode11 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SettingsInfo(isAccessibilityEnabled=", this.f26418a, ", isAdbEnabled=", this.b, ", alarmAlertPath=");
        androidx.compose.ui.unit.a.z(sbW, this.f26419c, ", dateFormat=", this.f26420d, ", defaultInputMethod=");
        androidx.compose.ui.unit.a.z(sbW, this.f26421e, ", isDevelopmentSettingsEnabled=", this.f26422f, ", endButtonBehaviour=");
        sbW.append(this.f26423g);
        sbW.append(", fontScale=");
        sbW.append(this.f26424h);
        sbW.append(", screenOffTimeout=");
        sbW.append(this.f26425i);
        sbW.append(", isTouchExplorationEnabled=");
        sbW.append(this.f26426j);
        sbW.append(", transitionAnimationScale=");
        sbW.append(this.f26427k);
        sbW.append(", windowAnimationScale=");
        sbW.append(this.f26428l);
        sbW.append(")");
        return sbW.toString();
    }

    public i2(String str, String str2, String str3, String str4, String str5, String str6, String str7, Float f2, Long l2, String str8, Float f3, Float f4) {
        this.f26418a = str;
        this.b = str2;
        this.f26419c = str3;
        this.f26420d = str4;
        this.f26421e = str5;
        this.f26422f = str6;
        this.f26423g = str7;
        this.f26424h = f2;
        this.f26425i = l2;
        this.f26426j = str8;
        this.f26427k = f3;
        this.f26428l = f4;
    }
}
