package in.swiggy.android.feature.collection.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f48133a;
    public final boolean b;

    public x(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, boolean z) {
        this.f48133a = gVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f48133a.equals(xVar.f48133a) && this.b == xVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f48133a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowSnackbar(snackbarDataModel=" + this.f48133a + ", anchorAbovePartialCart=" + this.b + ")";
    }
}
