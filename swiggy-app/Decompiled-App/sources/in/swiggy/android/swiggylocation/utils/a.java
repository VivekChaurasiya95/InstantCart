package in.swiggy.android.swiggylocation.utils;

import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f64817a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f64818c;

    public a(long j2, boolean z, boolean z2) {
        this.f64817a = j2;
        this.b = z;
        this.f64818c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f64817a == aVar.f64817a && this.b == aVar.b && this.f64818c == aVar.f64818c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f64818c) + w.c(Long.hashCode(this.f64817a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GpsFailedData(timeTakenInMilliSecs=");
        sb.append(this.f64817a);
        sb.append(", isTimedOut=");
        sb.append(this.b);
        return com.airbnb.lottie.compose.a.q(sb, ", isFromPN=", this.f64818c, ")");
    }
}
