package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class y implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f6835a;

    public y(Function1 function1) {
        this.f6835a = function1;
    }

    @Override // androidx.compose.runtime.c3
    public final Object a(androidx.compose.runtime.internal.k kVar) {
        return this.f6835a.invoke(kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f6835a.equals(((y) obj).f6835a);
    }

    public final int hashCode() {
        return this.f6835a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f6835a + ')';
    }
}
