package in.swiggy.android.widget.instamart.item.component;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f73892a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.addbutton.g f73894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.e f73895e;

    public b1(in.swiggy.android.dls.imageloading.e eVar, String str, String str2, in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar2) {
        this.f73892a = eVar;
        this.b = str;
        this.f73893c = str2;
        this.f73894d = gVar;
        this.f73895e = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b1) {
            b1 b1Var = (b1) obj;
            return this.f73892a.equals(b1Var.f73892a) && this.b.equals(b1Var.b) && this.f73893c.equals(b1Var.f73893c) && this.f73894d.equals(b1Var.f73894d) && this.f73895e == b1Var.f73895e;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f73895e.hashCode() + ((this.f73894d.hashCode() + defpackage.w.b(defpackage.w.b(this.f73892a.hashCode() * 31, 31, this.b), 31, this.f73893c)) * 31)) * 31;
    }

    public final String toString() {
        return "TopPicksDataModel(imageData=" + this.f73892a + ", strikePrice=" + this.b + ", finalPrice=" + this.f73893c + ", addItemButtonDataModelV2=" + this.f73894d + ", onItemClick=" + this.f73895e + ", favoriteInfo=null)";
    }
}
