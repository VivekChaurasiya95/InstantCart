package in.swiggy.dls.im.componentkit.items;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f84166a;
    public final in.swiggy.dls.im.componentkit.items.selectButton.c b;

    public u0(boolean z, in.swiggy.dls.im.componentkit.items.selectButton.c cVar) {
        this.f84166a = z;
        this.b = cVar;
    }

    public static u0 a(u0 u0Var, in.swiggy.dls.im.componentkit.items.selectButton.c cVar) {
        boolean z = u0Var.f84166a;
        u0Var.getClass();
        return new u0(z, cVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f84166a == u0Var.f84166a && this.b.equals(u0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f84166a) * 31);
    }

    public final String toString() {
        return "RSXStoreDataModel(showPreSelectBtn=" + this.f84166a + ", preSelectableDataModel=" + this.b + ")";
    }
}
