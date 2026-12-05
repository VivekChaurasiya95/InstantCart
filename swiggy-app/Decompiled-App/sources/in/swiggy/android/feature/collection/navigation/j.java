package in.swiggy.android.feature.collection.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f48099a;
    public final String b;

    public j(BusinessLine businessLine, String str) {
        businessLine.getClass();
        this.f48099a = businessLine;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f48099a == jVar.f48099a && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f48099a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "LaunchFilter(businessLine=" + this.f48099a + ", theme=" + this.b + ")";
    }
}
