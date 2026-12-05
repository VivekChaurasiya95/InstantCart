package in.swiggy.android.compose.search.contract;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchBackSource f36042a;
    public final SearchAnalyticsScreen b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36045e;

    public a(SearchBackSource searchBackSource, SearchAnalyticsScreen searchAnalyticsScreen, String str, String str2, String str3) {
        searchBackSource.getClass();
        searchAnalyticsScreen.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f36042a = searchBackSource;
        this.b = searchAnalyticsScreen;
        this.f36043c = str;
        this.f36044d = str2;
        this.f36045e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f36042a == aVar.f36042a && this.b == aVar.b && Intrinsics.e(this.f36043c, aVar.f36043c) && Intrinsics.e(this.f36044d, aVar.f36044d) && Intrinsics.e(this.f36045e, aVar.f36045e);
    }

    public final int hashCode() {
        return this.f36045e.hashCode() + w.b(w.b((this.b.hashCode() + (this.f36042a.hashCode() * 31)) * 31, 31, this.f36043c), 31, this.f36044d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Back(source=");
        sb.append(this.f36042a);
        sb.append(", screen=");
        sb.append(this.b);
        sb.append(", query=");
        androidx.compose.ui.unit.a.z(sb, this.f36043c, ", trackingId=", this.f36044d, ", categoryPage=");
        return androidx.camera.camera2.internal.l.v(sb, this.f36045e, ")");
    }
}
