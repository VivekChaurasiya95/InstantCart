package in.swiggy.dls.componentkit.menuitem.rating;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f81137a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f81138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f81139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f81140e;

    public d(Integer num, Integer num2, Integer num3, c cVar, c cVar2) {
        this.f81137a = num;
        this.b = num2;
        this.f81138c = num3;
        this.f81139d = cVar;
        this.f81140e = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f81137a, dVar.f81137a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f81138c, dVar.f81138c) && Intrinsics.e(this.f81139d, dVar.f81139d) && Intrinsics.e(this.f81140e, dVar.f81140e);
    }

    public final int hashCode() {
        Integer num = this.f81137a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f81138c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        c cVar = this.f81139d;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        c cVar2 = this.f81140e;
        return iHashCode4 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    public final String toString() {
        return "MenuItemRatingConfig(bgHeight=" + this.f81137a + ", ratingIconSize=" + this.b + ", bgCornerRadius=" + this.f81138c + ", ratingIconMarginConfig=" + this.f81139d + ", ratingValueMarginConfig=" + this.f81140e + ")";
    }
}
