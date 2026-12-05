package kotlinx.collections.immutable.internal;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87684a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f87684a == ((a) obj).f87684a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f87684a);
    }

    public final String toString() {
        return w.o(new StringBuilder("DeltaCounter(count="), this.f87684a, ')');
    }
}
