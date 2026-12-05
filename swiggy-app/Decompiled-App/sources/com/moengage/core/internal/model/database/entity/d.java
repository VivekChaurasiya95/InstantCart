package com.moengage.core.internal.model.database.entity;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24322a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24323c;

    public d(long j2, long j3, String str) {
        str.getClass();
        this.f24322a = j2;
        this.b = j3;
        this.f24323c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f24322a == dVar.f24322a && this.b == dVar.b && Intrinsics.e(this.f24323c, dVar.f24323c);
    }

    public final int hashCode() {
        return this.f24323c.hashCode() + l.c(Long.hashCode(this.f24322a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointEntity(id=");
        sb.append(this.f24322a);
        sb.append(", time=");
        sb.append(this.b);
        sb.append(", details=");
        return l.t(sb, this.f24323c, ')');
    }
}
