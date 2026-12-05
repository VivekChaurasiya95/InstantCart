package in.swiggy.android.searchcommons;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f63500a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f63502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f63504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f63505g;

    public /* synthetic */ o(List list, int i2, int i3, Integer num, boolean z, boolean z2, boolean z3, int i4) {
        this(list, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : num, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? true : z2, (i4 & 64) != 0 ? true : z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f63500a, oVar.f63500a) && this.b == oVar.b && this.f63501c == oVar.f63501c && Intrinsics.e(this.f63502d, oVar.f63502d) && this.f63503e == oVar.f63503e && this.f63504f == oVar.f63504f && this.f63505g == oVar.f63505g;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f63501c, androidx.camera.camera2.internal.l.b(this.b, this.f63500a.hashCode() * 31, 31), 31);
        Integer num = this.f63502d;
        return Boolean.hashCode(this.f63505g) + w.c(w.c((iB + (num == null ? 0 : num.hashCode())) * 31, 31, this.f63503e), 31, this.f63504f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchRecyclerData(items=");
        sb.append(this.f63500a);
        sb.append(", scrollPosition=");
        sb.append(this.b);
        sb.append(", scrollOffset=");
        sb.append(this.f63501c);
        sb.append(", itemOffset=");
        sb.append(this.f63502d);
        sb.append(", adjustTopPadding=");
        com.airbnb.lottie.compose.a.A(sb, this.f63503e, ", isFirstAPIData=", this.f63504f, ", clearFilters=");
        return w.q(sb, this.f63505g, ")");
    }

    public o(List list, int i2, int i3, Integer num, boolean z, boolean z2, boolean z3) {
        list.getClass();
        this.f63500a = list;
        this.b = i2;
        this.f63501c = i3;
        this.f63502d = num;
        this.f63503e = z;
        this.f63504f = z2;
        this.f63505g = z3;
    }
}
