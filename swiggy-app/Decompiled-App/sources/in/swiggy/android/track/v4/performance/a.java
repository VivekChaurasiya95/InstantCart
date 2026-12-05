package in.swiggy.android.track.v4.performance;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.f f66923a;
    public final Long b;

    public a(in.swiggy.android.tejas.f fVar, Long l2) {
        fVar.getClass();
        this.f66923a = fVar;
        this.b = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66923a, aVar.f66923a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f66923a.hashCode() * 31;
        Long l2 = this.b;
        return iHashCode + (l2 == null ? 0 : l2.hashCode());
    }

    public final String toString() {
        return "TrackInitialApiLoadResult(response=" + this.f66923a + ", pageLoadStartToBeforeFetchDataMs=" + this.b + ")";
    }
}
