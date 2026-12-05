package androidx.compose.runtime;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements androidx.compose.runtime.tooling.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f6597a;

    public k0(p pVar) {
        this.f6597a = pVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k0) {
            return this.f6597a.equals(((k0) obj).f6597a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6597a.hashCode() * 31;
    }
}
