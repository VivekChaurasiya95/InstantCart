package androidx.work.impl.constraints;

import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12531a;

    public b(int i2) {
        this.f12531a = i2;
    }

    public final int a() {
        return this.f12531a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f12531a == ((b) obj).f12531a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12531a);
    }

    public final String toString() {
        return w.o(new StringBuilder("ConstraintsNotMet(reason="), this.f12531a, ')');
    }
}
