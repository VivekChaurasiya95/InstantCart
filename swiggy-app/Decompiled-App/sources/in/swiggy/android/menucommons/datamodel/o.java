package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56085a;
    public final in.swiggy.android.menupage.viewmodel.i b;

    public o(String str, in.swiggy.android.menupage.viewmodel.i iVar) {
        this.f56085a = str;
        this.b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return this.f56085a.equals(oVar.f56085a) && this.b == oVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f56085a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchCartToGroupOrder(restaurantId=" + this.f56085a + ", refreshMenu=" + this.b + ")";
    }
}
