package com.payu.threedsbase.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25254a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f25258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f25259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25260h;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.u(str6, str7, str8);
        this.f25254a = str;
        this.b = str2;
        this.f25255c = str3;
        this.f25256d = str4;
        this.f25257e = str5;
        this.f25258f = str6;
        this.f25259g = str7;
        this.f25260h = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f25254a, cVar.f25254a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f25255c, cVar.f25255c) && Intrinsics.e(this.f25256d, cVar.f25256d) && Intrinsics.e(this.f25257e, cVar.f25257e) && Intrinsics.e(this.f25258f, cVar.f25258f) && Intrinsics.e(this.f25259g, cVar.f25259g) && Intrinsics.e(this.f25260h, cVar.f25260h);
    }

    public final int hashCode() {
        return this.f25260h.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(this.f25254a.hashCode() * 31, 31, this.b), 31, this.f25255c), 31, this.f25256d), 31, this.f25257e), 31, this.f25258f), 31, this.f25259g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PArqResponse(sdkAppID=");
        sb.append(this.f25254a);
        sb.append(", sdkEncData=");
        sb.append(this.b);
        sb.append(", crv=");
        sb.append(this.f25255c);
        sb.append(", kty=");
        sb.append(this.f25256d);
        sb.append(", x=");
        sb.append(this.f25257e);
        sb.append(", y=");
        sb.append(this.f25258f);
        sb.append(", sdkTransID=");
        sb.append(this.f25259g);
        sb.append(", sdkReferenceNumber=");
        return l.t(sb, this.f25260h, ')');
    }
}
