package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public final class g3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f57285a;

    public g3(BusinessLine businessLine) {
        businessLine.getClass();
        this.f57285a = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g3) && this.f57285a == ((g3) obj).f57285a;
    }

    public final int hashCode() {
        return this.f57285a.hashCode();
    }

    public final String toString() {
        return "ShowFtue(businessLine=" + this.f57285a + ")";
    }
}
