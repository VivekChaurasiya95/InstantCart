package com.fingerprintjs.android.fingerprint;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16424a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16426d;

    public a(String str, String str2, String str3, String str4) {
        str.getClass();
        str3.getClass();
        this.f16424a = str;
        this.b = str2;
        this.f16425c = str3;
        this.f16426d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f16424a, aVar.f16424a) && this.b.equals(aVar.b) && Intrinsics.e(this.f16425c, aVar.f16425c) && this.f16426d.equals(aVar.f16426d);
    }

    public final int hashCode() {
        return this.f16426d.hashCode() + w.b(w.b(this.f16424a.hashCode() * 31, 31, this.b), 31, this.f16425c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceIdResult(deviceId=");
        sb.append(this.f16424a);
        sb.append(", gsfId=");
        sb.append(this.b);
        sb.append(", androidId=");
        sb.append(this.f16425c);
        sb.append(", mediaDrmId=");
        return l.t(sb, this.f16426d, ')');
    }
}
