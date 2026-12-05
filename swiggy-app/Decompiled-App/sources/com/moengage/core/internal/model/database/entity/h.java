package com.moengage.core.internal.model.database.entity;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24335a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24336c;

    public h(int i2, String str, long j2) {
        str.getClass();
        this.f24335a = i2;
        this.b = str;
        this.f24336c = j2;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.f24335a;
    }

    public final long c() {
        return this.f24336c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f24335a == hVar.f24335a && Intrinsics.e(this.b, hVar.b) && this.f24336c == hVar.f24336c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24336c) + w.b(Integer.hashCode(this.f24335a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyncedCrashEntity(id=");
        sb.append(this.f24335a);
        sb.append(", hashedTrace=");
        sb.append(this.b);
        sb.append(", syncedTime=");
        return androidx.activity.a.n(sb, this.f24336c, ')');
    }
}
