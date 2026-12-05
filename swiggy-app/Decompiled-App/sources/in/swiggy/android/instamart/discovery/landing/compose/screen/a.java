package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53619a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f53622e;

    public a(int i2, String str, ArrayList arrayList, String str2, int i3) {
        str.getClass();
        this.f53619a = i2;
        this.b = str;
        this.f53620c = arrayList;
        this.f53621d = str2;
        this.f53622e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f53619a == aVar.f53619a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f53620c, aVar.f53620c) && Intrinsics.e(this.f53621d, aVar.f53621d) && this.f53622e == aVar.f53622e;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(Integer.hashCode(this.f53619a) * 31, 31, this.b);
        List list = this.f53620c;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f53621d;
        return Integer.hashCode(this.f53622e) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f53619a, "CategoryListingFetch(index=", ", url=", this.b, ", facets=");
        androidx.activity.a.B(sbN, this.f53620c, ", sortKey=", this.f53621d, ", generation=");
        return androidx.camera.camera2.internal.l.r(sbN, this.f53622e, ")");
    }
}
