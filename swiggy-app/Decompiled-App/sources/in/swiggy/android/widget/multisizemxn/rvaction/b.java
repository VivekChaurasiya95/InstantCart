package in.swiggy.android.widget.multisizemxn.rvaction;

import in.swiggy.android.listingkit.actions.c;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f75993a;

    public b(g gVar) {
        this.f75993a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f75993a.equals(((b) obj).f75993a);
    }

    public final int hashCode() {
        return this.f75993a.hashCode();
    }

    public final String toString() {
        return "ShowSnackBarAction(snackbarDataModel=" + this.f75993a + ")";
    }
}
