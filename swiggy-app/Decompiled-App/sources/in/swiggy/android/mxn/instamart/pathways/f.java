package in.swiggy.android.mxn.instamart.pathways;

import in.swiggy.android.tejas.feature.home.model.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f59910a;
    public final List b;

    public f(m mVar, List list) {
        list.getClass();
        this.f59910a = mVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f59910a.equals(fVar.f59910a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f59910a.hashCode() * 31);
    }

    public final String toString() {
        return "PathwayPaginatedData(paginationResponse=" + this.f59910a + ", cards=" + this.b + ")";
    }
}
