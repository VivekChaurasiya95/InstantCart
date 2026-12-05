package in.swiggy.address.requestAddress.navigation;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f28404a;

    public g(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.f28404a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f28404a.equals(((g) obj).f28404a);
    }

    public final int hashCode() {
        return this.f28404a.hashCode();
    }

    public final String toString() {
        return "ShowSnackBar(snackbarDataModel=" + this.f28404a + ")";
    }
}
