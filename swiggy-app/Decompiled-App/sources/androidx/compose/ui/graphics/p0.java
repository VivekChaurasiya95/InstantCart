package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.geometry.c f7200c;

    public p0(androidx.compose.ui.geometry.c cVar) {
        this.f7200c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p0) {
            return this.f7200c.equals(((p0) obj).f7200c);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.i0
    public final androidx.compose.ui.geometry.c g() {
        return this.f7200c;
    }

    public final int hashCode() {
        return this.f7200c.hashCode();
    }
}
