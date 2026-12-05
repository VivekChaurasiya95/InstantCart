package in.swiggy.android.perfmetrics.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62136a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f62137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f62138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f62139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f62140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f62141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f62142h;

    public a(long j2, String str, String str2, boolean z, long j3, Map map) {
        str.getClass();
        str2.getClass();
        map.getClass();
        this.f62136a = str;
        this.b = str2;
        this.f62137c = map;
        this.f62138d = j2;
        this.f62139e = j3;
        this.f62140f = z;
        this.f62141g = str2.concat(str);
        this.f62142h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f62136a, aVar.f62136a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f62137c, aVar.f62137c) && this.f62138d == aVar.f62138d && this.f62139e == aVar.f62139e && this.f62140f == aVar.f62140f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f62140f) + l.c(l.c(androidx.activity.a.d(this.f62137c, w.b(this.f62136a.hashCode() * 31, 31, this.b), 31), 31, this.f62138d), 31, this.f62139e);
    }

    public final String toString() {
        long j2 = this.f62139e;
        StringBuilder sbW = w.w("PerfTrace(eventName=", this.f62136a, ", screenName=", this.b, ", attrs=");
        sbW.append(this.f62137c);
        sbW.append(", startTimeMillis=");
        sbW.append(this.f62138d);
        l.C(j2, ", endTimeMillis=", ", isUnique=", sbW);
        return w.q(sbW, this.f62140f, ")");
    }

    public /* synthetic */ a(String str, HashMap map, long j2, long j3, int i2) {
        this(j2, str, "screen-global", (i2 & 32) == 0, (i2 & 16) != 0 ? -1L : j3, map);
    }
}
