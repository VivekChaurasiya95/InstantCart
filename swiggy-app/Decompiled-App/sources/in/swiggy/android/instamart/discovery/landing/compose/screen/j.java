package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f53760a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f53765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f53766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f53767i;

    public j(ArrayList arrayList, int i2, List list, String str, String str2, boolean z, int i3, boolean z2, boolean z3) {
        list.getClass();
        this.f53760a = arrayList;
        this.b = i2;
        this.f53761c = list;
        this.f53762d = str;
        this.f53763e = str2;
        this.f53764f = z;
        this.f53765g = i3;
        this.f53766h = z2;
        this.f53767i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f53760a.equals(jVar.f53760a) && this.b == jVar.b && Intrinsics.e(this.f53761c, jVar.f53761c) && Intrinsics.e(this.f53762d, jVar.f53762d) && this.f53763e.equals(jVar.f53763e) && this.f53764f == jVar.f53764f && this.f53765g == jVar.f53765g && this.f53766h == jVar.f53766h && this.f53767i == jVar.f53767i;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.b, this.f53760a.hashCode() * 31, 31), 31, this.f53761c);
        String str = this.f53762d;
        return Boolean.hashCode(this.f53767i) + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f53765g, defpackage.w.c(defpackage.w.b((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f53763e), 31, this.f53764f), 31), 31, this.f53766h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CategoryListingPane(tabs=");
        sb.append(this.f53760a);
        sb.append(", selectedIndex=");
        sb.append(this.b);
        sb.append(", cards=");
        androidx.activity.a.B(sb, this.f53761c, ", requestId=", this.f53762d, ", tabName=");
        androidx.compose.ui.unit.a.A(sb, this.f53763e, ", paneError=", this.f53764f, ", paneScrollEpoch=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f53765g, ", inListProductShimmer=", this.f53766h, ", hasMorePages=");
        return defpackage.w.q(sb, this.f53767i, ")");
    }
}
