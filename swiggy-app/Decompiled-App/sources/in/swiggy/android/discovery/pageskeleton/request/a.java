package in.swiggy.android.discovery.pageskeleton.request;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42044a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f42048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f42049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f42050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f42051i;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
        this.f42044a = str;
        this.b = str2;
        this.f42045c = str3;
        this.f42046d = str4;
        this.f42047e = str5;
        this.f42048f = str6;
        this.f42049g = str7;
        this.f42050h = str8;
        this.f42051i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f42044a.equals(aVar.f42044a) && this.b.equals(aVar.b) && this.f42045c.equals(aVar.f42045c) && Intrinsics.e(this.f42046d, aVar.f42046d) && Intrinsics.e(this.f42047e, aVar.f42047e) && Intrinsics.e(this.f42048f, aVar.f42048f) && Intrinsics.e(this.f42049g, aVar.f42049g) && this.f42050h.equals(aVar.f42050h) && this.f42051i == aVar.f42051i;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f42044a.hashCode() * 31, 31, this.b), 31, this.f42045c);
        String str = this.f42046d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f42047e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42048f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42049g;
        return Boolean.hashCode(this.f42051i) + w.b((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.f42050h);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BlPathwayContext(tab=", this.f42044a, ", mode=", this.b, ", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, this.f42045c, ", lastSelectedDeeplink=", this.f42046d, ", lastSelectedTab=");
        androidx.compose.ui.unit.a.z(sbW, this.f42047e, ", lastSelectedTabType=", this.f42048f, ", isLocationSaved=");
        androidx.compose.ui.unit.a.z(sbW, this.f42049g, ", pushNotificationsStatus=", this.f42050h, ", organicVisit=");
        return w.q(sbW, this.f42051i, ")");
    }
}
