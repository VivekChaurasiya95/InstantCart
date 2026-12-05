package in.swiggy.android.track.v4.repository;

import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66967a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f66969d;

    public /* synthetic */ f(String str, String str2, String str3, int i2) {
        this(System.currentTimeMillis(), (i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66967a, fVar.f66967a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f66968c, fVar.f66968c) && this.f66969d == fVar.f66969d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f66969d) + w.b(w.b(this.f66967a.hashCode() * 31, 31, this.b), 31, this.f66968c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackOrderState(lastSeenAdBannerId=", this.f66967a, ", lastSeenAdBannerPosition=", this.b, ", lastSeenView=");
        k.r(this.f66969d, this.f66968c, ", lastUpdateTimestamp=", sbW);
        sbW.append(")");
        return sbW.toString();
    }

    public f(long j2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f66967a = str;
        this.b = str2;
        this.f66968c = str3;
        this.f66969d = j2;
    }
}
