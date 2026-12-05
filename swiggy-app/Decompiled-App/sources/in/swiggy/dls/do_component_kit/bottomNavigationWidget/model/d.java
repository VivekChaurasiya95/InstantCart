package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82390a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f82393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f82394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f82395g;

    public d(DoTextInfoV2 doTextInfoV2, String str, String str2, String str3, e eVar, Integer num, boolean z) {
        this.f82390a = doTextInfoV2;
        this.b = str;
        this.f82391c = str2;
        this.f82392d = str3;
        this.f82393e = eVar;
        this.f82394f = num;
        this.f82395g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f82390a.equals(dVar.f82390a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f82391c, dVar.f82391c) && Intrinsics.e(this.f82392d, dVar.f82392d) && Intrinsics.e(this.f82393e, dVar.f82393e) && Intrinsics.e(this.f82394f, dVar.f82394f) && this.f82395g == dVar.f82395g;
    }

    public final int hashCode() {
        int iHashCode = this.f82390a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f82391c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82392d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        e eVar = this.f82393e;
        int iHashCode5 = (iHashCode4 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Integer num = this.f82394f;
        return Boolean.hashCode(this.f82395g) + ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BottomBarTooltipV2(title=");
        sb.append(this.f82390a);
        sb.append(", headerImageUrl=");
        sb.append(this.b);
        sb.append(", starIcon=");
        androidx.compose.ui.unit.a.z(sb, this.f82391c, ", closeIcon=", this.f82392d, ", analyticsData=");
        sb.append(this.f82393e);
        sb.append(", maxCount=");
        sb.append(this.f82394f);
        sb.append(", cappingEnabled=");
        return w.q(sb, this.f82395g, ")");
    }
}
