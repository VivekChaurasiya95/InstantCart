package androidx.compose.runtime.external.kotlinx.collections.immutable.internal;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6517a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f6517a == ((a) obj).f6517a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6517a);
    }

    public final String toString() {
        return w.o(new StringBuilder("DeltaCounter(count="), this.f6517a, ')');
    }
}
