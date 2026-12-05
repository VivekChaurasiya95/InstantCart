package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public final class f3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f57271a;

    public f3(BusinessLine businessLine) {
        businessLine.getClass();
        this.f57271a = businessLine;
    }

    public final BusinessLine a() {
        return this.f57271a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f3) && this.f57271a == ((f3) obj).f57271a;
    }

    public final int hashCode() {
        return this.f57271a.hashCode();
    }

    public final String toString() {
        return "ShowDormantAddressNudge(businessLine=" + this.f57271a + ")";
    }
}
