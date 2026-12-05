package in.swiggy.android.dls.compose.minorActionButton;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f44453a;
    public final String b;

    public i(in.swiggy.android.dls.icon.compose.b bVar, String str) {
        this.f44453a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f44453a == iVar.f44453a && this.b.equals(iVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f44453a.hashCode() * 961);
    }

    public final String toString() {
        return "MinorActionIcon(icon=" + this.f44453a + ", tint=null, contentDescription=" + this.b + ")";
    }
}
