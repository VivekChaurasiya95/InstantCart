package in.swiggy.android.widget.clustercard.itemwidget;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69356a;
    public final in.swiggy.android.dls.addbutton.g b;

    public b(int i2, in.swiggy.android.dls.addbutton.g gVar) {
        this.f69356a = i2;
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f69356a == bVar.f69356a && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f69356a) * 31);
    }

    public final String toString() {
        return "AddButton(quantity=" + this.f69356a + ", addButtonDataModel=" + this.b + ")";
    }
}
