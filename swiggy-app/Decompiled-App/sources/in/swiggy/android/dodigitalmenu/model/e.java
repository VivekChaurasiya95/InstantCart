package in.swiggy.android.dodigitalmenu.model;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.nestedCategory.model.a f45976a;

    public e(in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar) {
        this.f45976a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f45976a.equals(((e) obj).f45976a);
    }

    public final int hashCode() {
        return this.f45976a.hashCode();
    }

    public final String toString() {
        return "Nested(entity=" + this.f45976a + ")";
    }
}
