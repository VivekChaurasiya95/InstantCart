package com.moengage.core.internal.model.database.entity;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24319a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24321d;

    public c(String str, String str2, int i2, long j2) {
        str.getClass();
        str2.getClass();
        this.f24319a = i2;
        this.b = str;
        this.f24320c = j2;
        this.f24321d = str2;
    }

    public final String a() {
        return this.f24321d;
    }

    public final int b() {
        return this.f24319a;
    }

    public final long c() {
        return this.f24320c;
    }

    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24319a == cVar.f24319a && Intrinsics.e(this.b, cVar.b) && this.f24320c == cVar.f24320c && Intrinsics.e(this.f24321d, cVar.f24321d);
    }

    public final int hashCode() {
        return this.f24321d.hashCode() + l.c(w.b(Integer.hashCode(this.f24319a) * 31, 31, this.b), 31, this.f24320c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashDataEntity(id=");
        sb.append(this.f24319a);
        sb.append(", trace=");
        sb.append(this.b);
        sb.append(", time=");
        sb.append(this.f24320c);
        sb.append(", crashId=");
        return l.t(sb, this.f24321d, ')');
    }
}
