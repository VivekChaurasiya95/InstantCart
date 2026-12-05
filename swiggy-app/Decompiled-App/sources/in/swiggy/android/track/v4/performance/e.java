package in.swiggy.android.track.v4.performance;

import in.swiggy.android.track.v4.repository.TrackOrderType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66931a;
    public final TrackOrderType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.f f66932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f66934e;

    public e(String str, TrackOrderType trackOrderType, in.swiggy.android.track.v4.repository.f fVar, String str2) {
        str.getClass();
        this.f66931a = str;
        this.b = trackOrderType;
        this.f66932c = fVar;
        this.f66933d = str2;
        this.f66934e = new f(str, trackOrderType, fVar.f66967a, fVar.b, fVar.f66968c, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f66931a, eVar.f66931a) && this.b == eVar.b && this.f66932c.equals(eVar.f66932c) && Intrinsics.e(this.f66933d, eVar.f66933d);
    }

    public final int hashCode() {
        int iHashCode = (this.f66932c.hashCode() + ((this.b.hashCode() + (this.f66931a.hashCode() * 31)) * 31)) * 31;
        String str = this.f66933d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "TrackInitialLoadRequest(orderId=" + this.f66931a + ", orderType=" + this.b + ", orderState=" + this.f66932c + ", returnId=" + this.f66933d + ")";
    }
}
