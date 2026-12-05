package in.swiggy.android.compose.screen.host;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class r4 implements androidx.navigation3.scene.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.navigation3.runtime.g f35498a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f35499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f35501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f35502f = new androidx.compose.runtime.internal.f(new n0(this, 1), true, 827357598);

    public r4(androidx.navigation3.runtime.g gVar, List list) {
        this.f35498a = gVar;
        this.b = list;
        this.f35499c = gVar.b;
        this.f35500d = kotlin.collections.z.c(gVar);
        this.f35501e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return this.f35498a.equals(r4Var.f35498a) && this.b.equals(r4Var.b);
    }

    @Override // androidx.navigation3.scene.b
    public final androidx.compose.runtime.internal.f getContent() {
        return this.f35502f;
    }

    @Override // androidx.navigation3.scene.b
    public final Object getKey() {
        return this.f35499c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35498a.hashCode() * 31);
    }

    @Override // androidx.navigation3.scene.b
    public final List i() {
        return this.f35501e;
    }

    @Override // androidx.navigation3.scene.b
    public final List j() {
        return this.f35500d;
    }

    public final String toString() {
        return "HalfCardOverlayScene(overlayEntry=" + this.f35498a + ", overlaidEntries=" + this.b + ")";
    }
}
