package in.swiggy.address.searchLocation.service.navigation;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f28529a;

    public o(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.f28529a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f28529a.equals(((o) obj).f28529a);
    }

    public final int hashCode() {
        return this.f28529a.hashCode();
    }

    public final String toString() {
        return "ShowSnackBar(snackbarDataModel=" + this.f28529a + ")";
    }
}
