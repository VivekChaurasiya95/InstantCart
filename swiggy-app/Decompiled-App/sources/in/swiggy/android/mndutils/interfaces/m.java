package in.swiggy.android.mndutils.interfaces;

import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutletTimingData f57151a;

    public m(OutletTimingData outletTimingData) {
        this.f57151a = outletTimingData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f57151a.equals(((m) obj).f57151a);
    }

    public final int hashCode() {
        return this.f57151a.hashCode();
    }

    public final String toString() {
        return "LaunchOutletTiming(outletTimingData=" + this.f57151a + ")";
    }
}
