package in.swiggy.address.searchLocation.service.shareAddress.state;

import in.swiggy.dls.componentkit.snackbar.datamodels.g;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f28558a;
    public final in.swiggy.android.foodcartcommons.services.c b;

    public d(g gVar, in.swiggy.android.foodcartcommons.services.c cVar) {
        this.f28558a = gVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f28558a.equals(dVar.f28558a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f28558a.hashCode() * 31);
    }

    public final String toString() {
        return "ShareAddressSnackBar(snackbarDataModel=" + this.f28558a + ", state=" + this.b + ")";
    }
}
