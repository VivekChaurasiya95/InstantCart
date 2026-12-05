package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h1 {

    @NotNull
    public static final g1 Companion = new g1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26412a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26416f;

    public /* synthetic */ h1(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if ((i2 & 1) == 0) {
            this.f26412a = null;
        } else {
            this.f26412a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f26413c = null;
        } else {
            this.f26413c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f26414d = null;
        } else {
            this.f26414d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f26415e = null;
        } else {
            this.f26415e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f26416f = null;
        } else {
            this.f26416f = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.e(this.f26412a, h1Var.f26412a) && Intrinsics.e(this.b, h1Var.b) && Intrinsics.e(this.f26413c, h1Var.f26413c) && Intrinsics.e(this.f26414d, h1Var.f26414d) && Intrinsics.e(this.f26415e, h1Var.f26415e) && Intrinsics.e(this.f26416f, h1Var.f26416f);
    }

    public final int hashCode() {
        String str = this.f26412a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26413c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26414d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26415e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26416f;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Location(latitude=", this.f26412a, ", longitude=", this.b, ", accuracy=");
        androidx.compose.ui.unit.a.z(sbW, this.f26413c, ", city=", this.f26414d, ", region=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f26415e, ", country=", this.f26416f, ")");
    }

    public h1(String str, String str2, String str3) {
        this.f26412a = str;
        this.b = str2;
        this.f26413c = str3;
        this.f26414d = null;
        this.f26415e = null;
        this.f26416f = null;
    }
}
