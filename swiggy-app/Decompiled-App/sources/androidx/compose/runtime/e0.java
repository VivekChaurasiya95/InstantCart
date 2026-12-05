package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f6442a;

    public e0(h1 h1Var) {
        this.f6442a = h1Var;
    }

    @Override // androidx.compose.runtime.c3
    public final Object a(androidx.compose.runtime.internal.k kVar) {
        return ((w2) this.f6442a).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && this.f6442a == ((e0) obj).f6442a;
    }

    public final int hashCode() {
        return this.f6442a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f6442a + ')';
    }
}
