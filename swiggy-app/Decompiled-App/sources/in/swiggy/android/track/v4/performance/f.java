package in.swiggy.android.track.v4.performance;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66935a;
    public final TrackOrderType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66939f;

    public f(String str, TrackOrderType trackOrderType, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f66935a = str;
        this.b = trackOrderType;
        this.f66936c = str2;
        this.f66937d = str3;
        this.f66938e = str4;
        this.f66939f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66935a, fVar.f66935a) && this.b == fVar.b && Intrinsics.e(this.f66936c, fVar.f66936c) && Intrinsics.e(this.f66937d, fVar.f66937d) && Intrinsics.e(this.f66938e, fVar.f66938e) && Intrinsics.e(this.f66939f, fVar.f66939f);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b((this.b.hashCode() + (this.f66935a.hashCode() * 31)) * 31, 31, this.f66936c), 31, this.f66937d), 31, this.f66938e);
        String str = this.f66939f;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackInitialLoadRequestKey(orderId=");
        sb.append(this.f66935a);
        sb.append(", orderType=");
        sb.append(this.b);
        sb.append(", lastSeenAdBannerId=");
        androidx.compose.ui.unit.a.z(sb, this.f66936c, ", lastSeenAdBannerPosition=", this.f66937d, ", lastSeenView=");
        return l.w(sb, this.f66938e, ", returnId=", this.f66939f, ")");
    }
}
