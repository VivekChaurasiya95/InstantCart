package in.swiggy.android.mxn.feature.container.model;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f58457a;
    public final long b;

    public a(long j2, long j3) {
        this.f58457a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f58457a == aVar.f58457a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f58457a) * 31);
    }

    public final String toString() {
        return w.i(this.b, ")", w.s(this.f58457a, "AnimationConfig(duration=", ", startDelay="));
    }
}
