package in.swiggy.android.discovery.pageskeleton.request;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f42052a;
    public final SkeletonTrigger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f42054d;

    public c(in.swiggy.koordinates.core.e eVar, SkeletonTrigger skeletonTrigger, String str, a aVar) {
        eVar.getClass();
        skeletonTrigger.getClass();
        this.f42052a = eVar;
        this.b = skeletonTrigger;
        this.f42053c = str;
        this.f42054d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f42052a, cVar.f42052a) && this.b == cVar.b && Intrinsics.e(this.f42053c, cVar.f42053c) && Intrinsics.e(this.f42054d, cVar.f42054d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f42052a.hashCode() * 31)) * 31;
        String str = this.f42053c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        a aVar = this.f42054d;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "SkeletonRequest(location=" + this.f42052a + ", trigger=" + this.b + ", source=" + this.f42053c + ", blContext=" + this.f42054d + ")";
    }
}
