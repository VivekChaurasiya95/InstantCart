package in.swiggy.android.perfkit.jankstats;

import defpackage.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61874a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61875c;

    public h(String str, long j2, Map map) {
        str.getClass();
        this.f61874a = str;
        this.b = map;
        this.f61875c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f61874a, hVar.f61874a) && Intrinsics.e(this.b, hVar.b) && this.f61875c == hVar.f61875c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f61875c) + androidx.activity.a.d(this.b, this.f61874a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PerformanceAnalyticsData(screenName=");
        sb.append(this.f61874a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return w.i(this.f61875c, ")", sb);
    }

    public /* synthetic */ h(String str, LinkedHashMap linkedHashMap) {
        this(str, System.currentTimeMillis(), linkedHashMap);
    }
}
