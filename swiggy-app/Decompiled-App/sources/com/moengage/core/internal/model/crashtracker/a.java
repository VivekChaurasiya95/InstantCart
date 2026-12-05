package com.moengage.core.internal.model.crashtracker;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24213a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24215d;

    public a(String str, String str2, int i2, long j2) {
        str.getClass();
        str2.getClass();
        this.f24213a = i2;
        this.b = str;
        this.f24214c = j2;
        this.f24215d = str2;
    }

    public final String a() {
        return this.f24215d;
    }

    public final int b() {
        return this.f24213a;
    }

    public final long c() {
        return this.f24214c;
    }

    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24213a == aVar.f24213a && Intrinsics.e(this.b, aVar.b) && this.f24214c == aVar.f24214c && Intrinsics.e(this.f24215d, aVar.f24215d);
    }

    public final int hashCode() {
        return this.f24215d.hashCode() + l.c(w.b(Integer.hashCode(this.f24213a) * 31, 31, this.b), 31, this.f24214c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashData(id=");
        sb.append(this.f24213a);
        sb.append(", trace=");
        sb.append(this.b);
        sb.append(", time=");
        sb.append(this.f24214c);
        sb.append(", crashId=");
        return l.t(sb, this.f24215d, ')');
    }
}
