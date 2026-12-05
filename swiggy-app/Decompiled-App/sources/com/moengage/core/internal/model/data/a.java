package com.moengage.core.internal.model.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24220a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f24222d;

    public a(long j2, a0 a0Var, int i2, String str) {
        a0Var.getClass();
        this.f24220a = j2;
        this.b = a0Var;
        this.f24221c = i2;
        this.f24222d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24220a == aVar.f24220a && Intrinsics.e(this.b, aVar.b) && this.f24221c == aVar.f24221c && this.f24222d.equals(aVar.f24222d);
    }

    public final int hashCode() {
        return this.f24222d.hashCode() + androidx.camera.camera2.internal.l.b(this.f24221c, (this.b.hashCode() + (Long.hashCode(this.f24220a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchData(id=");
        sb.append(this.f24220a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", retryCount=");
        sb.append(this.f24221c);
        sb.append(", retryReason=");
        return androidx.camera.camera2.internal.l.t(sb, this.f24222d, ')');
    }
}
