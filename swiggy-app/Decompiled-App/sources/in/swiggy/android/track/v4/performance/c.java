package in.swiggy.android.track.v4.performance;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66927a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66929d;

    public c(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f66927a = z;
        this.b = z2;
        this.f66928c = z3;
        this.f66929d = z4;
    }

    public final boolean a() {
        return this.f66927a && this.b;
    }

    public final boolean b() {
        return this.f66927a && this.f66928c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f66927a == cVar.f66927a && this.b == cVar.b && this.f66928c == cVar.f66928c && this.f66929d == cVar.f66929d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66929d) + w.c(w.c(Boolean.hashCode(this.f66927a) * 31, 31, this.b), 31, this.f66928c);
    }

    public final String toString() {
        return k.k(x0.q("TrackInitialLoadOptimizationConfig(enabled=", ", earlyApiEnabled=", ", reuseOrderStateEnabled=", this.f66927a, this.b), this.f66928c, ", singleEntityDecodeEnabled=", this.f66929d, ")");
    }
}
