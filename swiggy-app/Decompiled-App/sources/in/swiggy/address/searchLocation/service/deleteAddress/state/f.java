package in.swiggy.address.searchLocation.service.deleteAddress.state;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f28512a;

    public f(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.f28512a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f28512a.equals(((f) obj).f28512a);
    }

    public final int hashCode() {
        return this.f28512a.hashCode();
    }

    public final String toString() {
        return "ShowSnackBar(snackbarDataModel=" + this.f28512a + ")";
    }
}
