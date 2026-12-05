package in.swiggy.android.splashcommon.usecase;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.c f64569a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f64570c;

    public c(in.swiggy.koordinates.core.c cVar, int i2, boolean z) {
        this.f64569a = cVar;
        this.b = i2;
        this.f64570c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f64569a, cVar.f64569a) && this.b == cVar.b && this.f64570c == cVar.f64570c;
    }

    public final int hashCode() {
        in.swiggy.koordinates.core.c cVar = this.f64569a;
        return Boolean.hashCode(this.f64570c) + l.b(this.b, (cVar == null ? 0 : cVar.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReverseGeocodeLocalCacheLookup(geocodedAddress=");
        sb.append(this.f64569a);
        sb.append(", cacheEntryCount=");
        sb.append(this.b);
        sb.append(", cacheLookupAttempted=");
        return w.q(sb, this.f64570c, ")");
    }
}
