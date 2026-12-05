package in.swiggy.dls.common_component_kit.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79652a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f79655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CornerRadius f79656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f79657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f79658h;

    public j(String str, in.swiggy.android.dls.imageloading.e eVar, String str2, in.swiggy.android.dls.imageloading.e eVar2, g gVar, CornerRadius cornerRadius, Boolean bool, Boolean bool2, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        eVar2 = (i2 & 8) != 0 ? null : eVar2;
        cornerRadius = (i2 & 256) != 0 ? null : cornerRadius;
        bool = (i2 & 512) != 0 ? Boolean.FALSE : bool;
        this.f79652a = str;
        this.b = eVar;
        this.f79653c = str2;
        this.f79654d = eVar2;
        this.f79655e = gVar;
        this.f79656f = cornerRadius;
        this.f79657g = bool;
        this.f79658h = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f79652a, jVar.f79652a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f79653c, jVar.f79653c) && Intrinsics.e(this.f79654d, jVar.f79654d) && this.f79655e.equals(jVar.f79655e) && Intrinsics.e(this.f79656f, jVar.f79656f) && Intrinsics.e(this.f79657g, jVar.f79657g) && this.f79658h.equals(jVar.f79658h);
    }

    public final int hashCode() {
        String str = this.f79652a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str2 = this.f79653c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f79654d;
        int iHashCode4 = (this.f79655e.hashCode() + ((iHashCode3 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31)) * 923521;
        CornerRadius cornerRadius = this.f79656f;
        int iHashCode5 = (iHashCode4 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Boolean bool = this.f79657g;
        return this.f79658h.hashCode() + ((iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MenuMastheadDataModel(description=" + this.f79652a + ", titleImage=" + this.b + ", titleFallback=" + this.f79653c + ", mastHeadImage=" + this.f79654d + ", titleImageDimension=" + this.f79655e + ", titleImageMargin=null, mastheadImageDimension=null, mastheadImageMargin=null, mastheadCornerRadius=" + this.f79656f + ", isMxNView=" + this.f79657g + ", isFavMenu=" + this.f79658h + ")";
    }
}
