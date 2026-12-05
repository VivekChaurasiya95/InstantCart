package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f79996a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f79997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f79998d;

    public c(Float f2, Float f3, Float f4, Float f5) {
        this.f79996a = f2;
        this.b = f3;
        this.f79997c = f4;
        this.f79998d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f79996a, cVar.f79996a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f79997c, cVar.f79997c) && Intrinsics.e(this.f79998d, cVar.f79998d);
    }

    public final int hashCode() {
        Float f2 = this.f79996a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f79997c;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.f79998d;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        return "ButtonPadding(startDp=" + this.f79996a + ", endDp=" + this.b + ", topDp=" + this.f79997c + ", bottomDp=" + this.f79998d + ")";
    }
}
