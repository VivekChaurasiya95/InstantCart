package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class th {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.b f35657a;
    public long b;

    public th(androidx.compose.animation.core.b bVar, long j2) {
        this.f35657a = bVar;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof th) {
            th thVar = (th) obj;
            if (this.f35657a == thVar.f35657a && androidx.compose.ui.unit.m.b(this.b, thVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f35657a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f35657a + ", startSize=" + androidx.compose.ui.unit.m.c(this.b) + ")";
    }
}
