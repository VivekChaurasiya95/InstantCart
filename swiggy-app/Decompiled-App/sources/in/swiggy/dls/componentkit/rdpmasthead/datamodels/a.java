package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81606a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f81608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ShapeEnumData f81610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f81611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f81612h;

    public a(DoTextInfoV2 doTextInfoV2, String str, boolean z, p pVar, in.swiggy.android.dls.imageloading.e eVar, ShapeEnumData shapeEnumData, Boolean bool, Boolean bool2) {
        shapeEnumData.getClass();
        this.f81606a = doTextInfoV2;
        this.b = str;
        this.f81607c = z;
        this.f81608d = pVar;
        this.f81609e = eVar;
        this.f81610f = shapeEnumData;
        this.f81611g = bool;
        this.f81612h = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81606a.equals(aVar.f81606a) && Intrinsics.e(this.b, aVar.b) && this.f81607c == aVar.f81607c && this.f81608d.equals(aVar.f81608d) && Intrinsics.e(this.f81609e, aVar.f81609e) && this.f81610f == aVar.f81610f && this.f81611g.equals(aVar.f81611g) && this.f81612h.equals(aVar.f81612h);
    }

    public final int hashCode() {
        int iHashCode = this.f81606a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f81608d.hashCode() + w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f81607c)) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f81609e;
        return this.f81612h.hashCode() + ((this.f81611g.hashCode() + ((this.f81610f.hashCode() + ((iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CallOutData(callOutText=" + this.f81606a + ", callOutBgColor=" + this.b + ", isCallOutAnimation=" + this.f81607c + ", roundedHexagonDataModel=" + this.f81608d + ", badgeIcon=" + this.f81609e + ", badgeShape=" + this.f81610f + ", isBadgeAnimation=" + this.f81611g + ", hasPlayedCallOutAnimation=" + this.f81612h + ")";
    }
}
