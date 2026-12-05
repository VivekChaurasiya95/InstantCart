package in.swiggy.android.commonapp.search.compose.result.filters;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b f31549a;
    public final in.swiggy.android.tejas.feature.listing.facets.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f31553f;

    public m(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar2, boolean z, String str, String str2, List list) {
        str.getClass();
        list.getClass();
        this.f31549a = bVar;
        this.b = bVar2;
        this.f31550c = z;
        this.f31551d = str;
        this.f31552e = str2;
        this.f31553f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (Intrinsics.e(this.f31549a, mVar.f31549a) && this.b == mVar.b && this.f31550c == mVar.f31550c && Intrinsics.e(this.f31551d, mVar.f31551d) && Intrinsics.e(this.f31552e, mVar.f31552e) && Intrinsics.e(this.f31553f, mVar.f31553f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f31549a;
        int iB = w.b(w.c((this.b.hashCode() + ((bVar == null ? 0 : bVar.hashCode()) * 31)) * 31, 31, this.f31550c), 31, this.f31551d);
        String str = this.f31552e;
        return this.f31553f.hashCode() + ((iB + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TejasSearchSmartFilterIntroductionPayload(primary=");
        sb.append(this.f31549a);
        sb.append(", secondary=");
        sb.append(this.b);
        sb.append(", hasSecondaryItems=");
        androidx.compose.ui.unit.a.B(sb, this.f31550c, ", query=", this.f31551d, ", selectedSortTitle=");
        return com.swiggy.gandalf.widgets.v2.h.q(sb, this.f31552e, ", availableTabIds=", this.f31553f, ")");
    }
}
