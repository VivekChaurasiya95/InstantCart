package in.swiggy.address.searchLocation.sources.searchAddress.state;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f28629a;

    public i(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.f28629a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f28629a.equals(((i) obj).f28629a);
    }

    public final int hashCode() {
        return this.f28629a.hashCode();
    }

    public final String toString() {
        return "SnackBar(snackbarDataModel=" + this.f28629a + ")";
    }
}
