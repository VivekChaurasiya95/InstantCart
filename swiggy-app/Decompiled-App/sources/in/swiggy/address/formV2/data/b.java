package in.swiggy.address.formV2.data;

import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f27842a;
    public final AddressFromAnalyticsActions b;

    public b(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, AddressFromAnalyticsActions addressFromAnalyticsActions) {
        this.f27842a = gVar;
        this.b = addressFromAnalyticsActions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f27842a.equals(bVar.f27842a) && this.b == bVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.f27842a.hashCode() * 31;
        AddressFromAnalyticsActions addressFromAnalyticsActions = this.b;
        return iHashCode + (addressFromAnalyticsActions == null ? 0 : addressFromAnalyticsActions.hashCode());
    }

    public final String toString() {
        return "ShowSnackBar(snackbarDataModel=" + this.f27842a + ", subComponent=" + this.b + ")";
    }
}
