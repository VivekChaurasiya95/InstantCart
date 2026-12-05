package in.swiggy.android.perfkit.logging;

import defpackage.w;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61910a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PerfkitLogLevel f61911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f61913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Throwable f61914f;

    public /* synthetic */ a(String str, String str2, PerfkitLogLevel perfkitLogLevel, String str3, Map map, Throwable th, int i2) {
        this(str, str2, perfkitLogLevel, str3, (i2 & 16) != 0 ? p0.c() : map, (i2 & 32) != 0 ? null : th);
    }

    public final Map a() {
        return this.f61913e;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f61910a;
    }

    public final PerfkitLogLevel d() {
        return this.f61911c;
    }

    public final String e() {
        return this.f61912d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f61910a, aVar.f61910a) && Intrinsics.e(this.b, aVar.b) && this.f61911c == aVar.f61911c && Intrinsics.e(this.f61912d, aVar.f61912d) && Intrinsics.e(this.f61913e, aVar.f61913e) && Intrinsics.e(this.f61914f, aVar.f61914f);
    }

    public final Throwable f() {
        return this.f61914f;
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.f61913e, w.b((this.f61911c.hashCode() + w.b(this.f61910a.hashCode() * 31, 31, this.b)) * 31, 31, this.f61912d), 31);
        Throwable th = this.f61914f;
        return iD + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("PerfkitLogEvent(feature=", this.f61910a, ", code=", this.b, ", level=");
        sbW.append(this.f61911c);
        sbW.append(", message=");
        sbW.append(this.f61912d);
        sbW.append(", attributes=");
        sbW.append(this.f61913e);
        sbW.append(", throwable=");
        sbW.append(this.f61914f);
        sbW.append(")");
        return sbW.toString();
    }

    public a(String str, String str2, PerfkitLogLevel perfkitLogLevel, String str3, Map map, Throwable th) {
        perfkitLogLevel.getClass();
        map.getClass();
        this.f61910a = str;
        this.b = str2;
        this.f61911c = perfkitLogLevel;
        this.f61912d = str3;
        this.f61913e = map;
        this.f61914f = th;
    }
}
