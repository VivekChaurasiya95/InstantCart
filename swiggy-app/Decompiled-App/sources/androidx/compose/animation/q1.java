package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.b f2825a;
    public long b;

    public q1(androidx.compose.animation.core.b bVar, long j2) {
        this.f2825a = bVar;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q1) {
            q1 q1Var = (q1) obj;
            if (this.f2825a == q1Var.f2825a && androidx.compose.ui.unit.m.b(this.b, q1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f2825a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f2825a + ", startSize=" + ((Object) androidx.compose.ui.unit.m.c(this.b)) + ')';
    }
}
