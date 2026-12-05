package com.google.android.gms.time;

import com.google.android.gms.internal.time.zzav;
import defpackage.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzav f21823a;
    public final long b;

    public a(zzav zzavVar, long j2) {
        Objects.requireNonNull(zzavVar);
        this.f21823a = zzavVar;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && Objects.equals(this.f21823a, aVar.f21823a);
    }

    public final int hashCode() {
        return Objects.hash(this.f21823a, Long.valueOf(this.b));
    }

    public final String toString() {
        return w.i(this.b, "}", w.v("Ticks{originalTicker=", String.valueOf(this.f21823a), ", value="));
    }
}
