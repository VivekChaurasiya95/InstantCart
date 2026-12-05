package in.swiggy.android.widget.cart.crouton.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69190a;
    public final f b;

    public j(String str, f fVar) {
        this.f69190a = str;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f69190a.equals(jVar.f69190a) && this.b.equals(jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f69190a.hashCode() * 31);
    }

    public final String toString() {
        return "CartCroutonStackedItem(id=" + this.f69190a + ", image=" + this.b + ")";
    }
}
