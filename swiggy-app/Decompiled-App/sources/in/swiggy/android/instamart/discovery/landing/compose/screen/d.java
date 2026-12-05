package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f53646a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f53649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f53651g;

    public d(ArrayList arrayList, int i2, List list, boolean z, int i3, boolean z2, boolean z3) {
        list.getClass();
        this.f53646a = arrayList;
        this.b = i2;
        this.f53647c = list;
        this.f53648d = z;
        this.f53649e = i3;
        this.f53650f = z2;
        this.f53651g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f53646a.equals(dVar.f53646a) && this.b == dVar.b && Intrinsics.e(this.f53647c, dVar.f53647c) && this.f53648d == dVar.f53648d && this.f53649e == dVar.f53649e && this.f53650f == dVar.f53650f && this.f53651g == dVar.f53651g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f53651g) + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f53649e, defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.b, this.f53646a.hashCode() * 31, 31), 31, this.f53647c), 31, this.f53648d), 31), 31, this.f53650f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CategoryListingNav(tabs=");
        sb.append(this.f53646a);
        sb.append(", selectedIndex=");
        sb.append(this.b);
        sb.append(", paneSlots=");
        sb.append(this.f53647c);
        sb.append(", paneError=");
        sb.append(this.f53648d);
        sb.append(", paneScrollEpoch=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f53649e, ", inListProductShimmer=", this.f53650f, ", filterEmpty=");
        return defpackage.w.q(sb, this.f53651g, ")");
    }
}
