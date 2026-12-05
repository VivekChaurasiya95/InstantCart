package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77844a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77845c;

    public x0(String str, e eVar, String str2) {
        this.f77844a = str;
        this.b = eVar;
        this.f77845c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f77844a.equals(x0Var.f77844a) && this.b.equals(x0Var.b) && this.f77845c.equals(x0Var.f77845c);
    }

    public final int hashCode() {
        return this.f77845c.hashCode() + ((this.b.hashCode() + (this.f77844a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardPersonalizationUiModel(text=");
        sb.append(this.f77844a);
        sb.append(", image=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f77845c, ")");
    }
}
