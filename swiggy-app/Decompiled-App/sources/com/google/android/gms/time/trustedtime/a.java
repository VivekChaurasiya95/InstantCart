package com.google.android.gms.time.trustedtime;

import defpackage.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f21825a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f21826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.time.a f21827d;

    public a(c cVar, long j2, Long l2, com.google.android.gms.time.a aVar) {
        this.f21825a = cVar;
        this.b = j2;
        this.f21826c = l2;
        Objects.requireNonNull(aVar);
        this.f21827d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && Objects.equals(this.f21826c, aVar.f21826c) && this.f21825a.equals(aVar.f21825a) && this.f21827d.equals(aVar.f21827d);
    }

    public final int hashCode() {
        return Objects.hash(this.f21825a, Long.valueOf(this.b), this.f21826c, this.f21827d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21825a);
        String strValueOf2 = String.valueOf(this.f21827d);
        StringBuilder sbV = w.v("ComputedInstant{originalTimeSignal=", strValueOf, ", instantUnixMillis=");
        sbV.append(this.b);
        sbV.append(", estimatedErrorUnixMillis=");
        sbV.append(this.f21826c);
        sbV.append(", ticks=");
        sbV.append(strValueOf2);
        sbV.append("}");
        return sbV.toString();
    }
}
