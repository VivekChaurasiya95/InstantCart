package com.moengage.campaigns.core.internal.repository.entity.ulink;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23901a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23904e;

    public a(int i2, long j2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f23901a = i2;
        this.b = str;
        this.f23902c = j2;
        this.f23903d = str2;
        this.f23904e = str3;
    }

    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.f23902c;
    }

    public final String c() {
        return this.f23903d;
    }

    public final int d() {
        return this.f23901a;
    }

    public final String e() {
        return this.f23904e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f23901a == aVar.f23901a && Intrinsics.e(this.b, aVar.b) && this.f23902c == aVar.f23902c && Intrinsics.e(this.f23903d, aVar.f23903d) && Intrinsics.e(this.f23904e, aVar.f23904e);
    }

    public final int hashCode() {
        return this.f23904e.hashCode() + w.b(l.c(w.b(Integer.hashCode(this.f23901a) * 31, 31, this.b), 31, this.f23902c), 31, this.f23903d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UniversalLinkClickMetaEntity(id=");
        sb.append(this.f23901a);
        sb.append(", campaignInfo=");
        sb.append(this.b);
        sb.append(", clickTimestamp=");
        sb.append(this.f23902c);
        sb.append(", debugMeta=");
        sb.append(this.f23903d);
        sb.append(", meta=");
        return l.t(sb, this.f23904e, ')');
    }
}
