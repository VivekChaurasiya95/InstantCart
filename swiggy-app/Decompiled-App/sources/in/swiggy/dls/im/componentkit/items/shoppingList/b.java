package in.swiggy.dls.im.componentkit.items.shoppingList;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84010a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.addbutton.g f84011c;

    public b(int i2, boolean z, in.swiggy.android.dls.addbutton.g gVar) {
        this.f84010a = i2;
        this.b = z;
        this.f84011c = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f84010a == bVar.f84010a && this.b == bVar.b && this.f84011c.equals(bVar.f84011c);
    }

    public final int hashCode() {
        return this.f84011c.hashCode() + w.c(Integer.hashCode(this.f84010a) * 31, 31, this.b);
    }

    public final String toString() {
        return "AddButton(quantity=" + this.f84010a + ", enabled=" + this.b + ", addButtonDataModel=" + this.f84011c + ")";
    }
}
