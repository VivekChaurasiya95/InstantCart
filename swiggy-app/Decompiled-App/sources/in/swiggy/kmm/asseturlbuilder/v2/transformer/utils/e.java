package in.swiggy.kmm.asseturlbuilder.v2.transformer.utils;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84769a;
    public final int b;

    public e(int i2, int i3) {
        this.f84769a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f84769a == eVar.f84769a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f84769a) * 31);
    }

    public final String toString() {
        return w.l("Interval(low=", ", high=", this.f84769a, this.b, ")");
    }
}
