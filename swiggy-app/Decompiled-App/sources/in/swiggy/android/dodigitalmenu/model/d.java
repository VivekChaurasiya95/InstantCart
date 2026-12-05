package in.swiggy.android.dodigitalmenu.model;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.itemcategory.models.d f45975a;

    public d(in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar) {
        this.f45975a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f45975a.equals(((d) obj).f45975a);
    }

    public final int hashCode() {
        return this.f45975a.hashCode();
    }

    public final String toString() {
        return "Flat(entity=" + this.f45975a + ")";
    }
}
