package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.geometry.d f7216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f7217d;

    public q0(androidx.compose.ui.geometry.d dVar) {
        l lVarA;
        this.f7216c = dVar;
        if (com.bumptech.glide.d.f0(dVar)) {
            lVarA = null;
        } else {
            lVarA = p.a();
            l.d(lVarA, dVar);
        }
        this.f7217d = lVarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q0) {
            return this.f7216c.equals(((q0) obj).f7216c);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.i0
    public final androidx.compose.ui.geometry.c g() {
        androidx.compose.ui.geometry.d dVar = this.f7216c;
        return new androidx.compose.ui.geometry.c(dVar.f6996a, dVar.b, dVar.f6997c, dVar.f6998d);
    }

    public final int hashCode() {
        return this.f7216c.hashCode();
    }
}
