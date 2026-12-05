package in.swiggy.android.compose.screen.host;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f35083a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35085d;

    public j0(String str, Map map, boolean z) {
        map.getClass();
        this.f35083a = map;
        this.b = z;
        this.f35084c = str;
        this.f35085d = !map.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f35083a, j0Var.f35083a) && this.b == j0Var.b && Intrinsics.e(this.f35084c, j0Var.f35084c);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(this.f35083a.hashCode() * 31, 31, this.b);
        String str = this.f35084c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(primaryFacets=");
        sb.append(this.f35083a);
        sb.append(", defaultPrimaryFacetSelected=");
        sb.append(this.b);
        sb.append(", requestMode=");
        return androidx.camera.camera2.internal.l.v(sb, this.f35084c, ")");
    }

    public /* synthetic */ j0() {
        this(null, kotlin.collections.p0.c(), false);
    }
}
