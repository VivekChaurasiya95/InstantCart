package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f f57243a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57244c;

    public d(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, BusinessLine businessLine, boolean z) {
        businessLine.getClass();
        this.f57243a = fVar;
        this.b = businessLine;
        this.f57244c = z;
    }

    public final BusinessLine a() {
        return this.b;
    }

    public final boolean b() {
        return this.f57244c;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f c() {
        return this.f57243a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f57243a, dVar.f57243a) && this.b == dVar.b && this.f57244c == dVar.f57244c;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = this.f57243a;
        int iHashCode = fVar == null ? 0 : fVar.hashCode();
        return Boolean.hashCode(this.f57244c) + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddDynamicWidgetFragment(homePopUpWidget=");
        sb.append(this.f57243a);
        sb.append(", businessLine=");
        sb.append(this.b);
        sb.append(", forceShow=");
        return defpackage.w.q(sb, this.f57244c, ")");
    }
}
