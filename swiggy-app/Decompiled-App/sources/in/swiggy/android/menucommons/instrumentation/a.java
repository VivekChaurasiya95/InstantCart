package in.swiggy.android.menucommons.instrumentation;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56128a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f56129c;

    public a(Long l2, String str, String str2) {
        this.f56128a = str;
        this.b = str2;
        this.f56129c = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f56128a.equals(aVar.f56128a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f56129c, aVar.f56129c);
    }

    public final int hashCode() {
        int iHashCode = this.f56128a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f56129c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuApiInstrumentationContext(menuApiSourceType=", this.f56128a, ", screenName=", this.b, ", timeToApiCallMs=");
        sbW.append(this.f56129c);
        sbW.append(")");
        return sbW.toString();
    }
}
