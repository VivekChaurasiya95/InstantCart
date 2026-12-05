package in.swiggy.android.blpathways.cache;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.home.c f30532a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f30534d;

    public a(in.swiggy.android.feature.home.c cVar, List list, boolean z, f fVar) {
        this.f30532a = cVar;
        this.b = list;
        this.f30533c = z;
        this.f30534d = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f30532a, aVar.f30532a) && Intrinsics.e(this.b, aVar.b) && this.f30533c == aVar.f30533c && Intrinsics.e(this.f30534d, aVar.f30534d);
    }

    public final int hashCode() {
        in.swiggy.android.feature.home.c cVar = this.f30532a;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        List list = this.b;
        int iC = w.c((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.f30533c);
        f fVar = this.f30534d;
        return iC + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "BlPathwaysTabCacheEntry(homeConfigViewModel=" + this.f30532a + ", widgetViewModels=" + this.b + ", isFirstCall=" + this.f30533c + ", sortFilterSnapshot=" + this.f30534d + ")";
    }
}
