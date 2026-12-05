package in.swiggy.android.compose.screen.host;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35665a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f35666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35668e;

    public u(String str, Map map, Map map2, String str2, boolean z) {
        map.getClass();
        map2.getClass();
        this.f35665a = str;
        this.b = map;
        this.f35666c = map2;
        this.f35667d = str2;
        this.f35668e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f35665a, uVar.f35665a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f35666c, uVar.f35666c) && Intrinsics.e(this.f35667d, uVar.f35667d) && this.f35668e == uVar.f35668e;
    }

    public final int hashCode() {
        String str = this.f35665a;
        int iD = androidx.activity.a.d(this.f35666c, androidx.activity.a.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.f35667d;
        return Boolean.hashCode(this.f35668e) + ((iD + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(sortAttribute=");
        sb.append(this.f35665a);
        sb.append(", facets=");
        sb.append(this.b);
        sb.append(", deselectedFacets=");
        sb.append(this.f35666c);
        sb.append(", requestMode=");
        sb.append(this.f35667d);
        sb.append(", isFiltered=");
        return defpackage.w.q(sb, this.f35668e, ")");
    }

    public /* synthetic */ u() {
        this(null, kotlin.collections.p0.c(), kotlin.collections.p0.c(), null, false);
    }
}
