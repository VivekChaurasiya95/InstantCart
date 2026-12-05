package androidx.compose.foundation.shape;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4508a;

    public c(float f2) {
        this.f4508a = f2;
    }

    @Override // androidx.compose.foundation.shape.a
    public final float a(long j2, androidx.compose.ui.unit.d dVar) {
        return dVar.v0(this.f4508a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && androidx.compose.ui.unit.g.c(this.f4508a, ((c) obj).f4508a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4508a);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f4508a, ".dp)", new StringBuilder("CornerSize(size = "));
    }
}
