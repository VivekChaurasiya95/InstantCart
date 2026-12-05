package in.swiggy.android.track.v4.instrumentation;

import android.os.SystemClock;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66845a;
    public final TrackM2Instrumentation$Source b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f66848e;

    public d(String str, TrackM2Instrumentation$Source trackM2Instrumentation$Source, String str2, String str3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        str.getClass();
        trackM2Instrumentation$Source.getClass();
        this.f66845a = str;
        this.b = trackM2Instrumentation$Source;
        this.f66846c = str2;
        this.f66847d = str3;
        this.f66848e = jElapsedRealtime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66845a, dVar.f66845a) && this.b == dVar.b && Intrinsics.e(this.f66846c, dVar.f66846c) && Intrinsics.e(this.f66847d, dVar.f66847d) && this.f66848e == dVar.f66848e;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f66845a.hashCode() * 31)) * 31;
        String str = this.f66846c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66847d;
        return Long.hashCode(this.f66848e) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RefreshRequest(orderId=");
        sb.append(this.f66845a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", trackPageState=");
        androidx.compose.ui.unit.a.z(sb, this.f66846c, ", requestId=", this.f66847d, ", startedAtElapsedMs=");
        return w.i(this.f66848e, ")", sb);
    }
}
