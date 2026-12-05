package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class z2 implements androidx.compose.foundation.h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6109a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6110c;

    public z2(float f2, long j2, boolean z) {
        this.f6109a = z;
        this.b = f2;
        this.f6110c = j2;
    }

    @Override // androidx.compose.foundation.h1
    public final androidx.compose.ui.node.i a(androidx.compose.foundation.interaction.l lVar) {
        return new u0(lVar, this.f6109a, this.b, new t0(this, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        if (this.f6109a == z2Var.f6109a && androidx.compose.ui.unit.g.c(this.b, z2Var.b)) {
            return androidx.compose.ui.graphics.a0.d(this.f6110c, z2Var.f6110c);
        }
        return false;
    }

    @Override // androidx.compose.foundation.h1
    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.b, Boolean.hashCode(this.f6109a) * 31, 961);
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f6110c) + iC;
    }
}
