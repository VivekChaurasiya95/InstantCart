package in.swiggy.dls.do_component_kit.offerwidget.model;

import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82952a;
    public final in.swiggy.dls.componentkit.deals.datamodels.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.l f82953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f82956f;

    public b(String str, in.swiggy.dls.componentkit.deals.datamodels.a aVar, in.swiggy.dls.common_component_kit.model.l lVar, String str2, String str3, TextStyleV2 textStyleV2) {
        str.getClass();
        str2.getClass();
        this.f82952a = str;
        this.b = aVar;
        this.f82953c = lVar;
        this.f82954d = str2;
        this.f82955e = str3;
        this.f82956f = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82952a, bVar.f82952a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f82953c, bVar.f82953c) && Intrinsics.e(this.f82954d, bVar.f82954d) && Intrinsics.e(this.f82955e, bVar.f82955e) && this.f82956f == bVar.f82956f;
    }

    public final int hashCode() {
        int iHashCode = this.f82952a.hashCode() * 31;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.dls.common_component_kit.model.l lVar = this.f82953c;
        int iB = w.b((iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31, 31, this.f82954d);
        String str = this.f82955e;
        int iHashCode3 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f82956f;
        return iHashCode3 + (textStyleV2 != null ? textStyleV2.hashCode() : 0);
    }

    public final String toString() {
        return "Footer(text=" + this.f82952a + ", cta=" + this.b + ", padding=" + this.f82953c + ", footerTextColor=" + this.f82954d + ", backgroundColor=" + this.f82955e + ", footerTypography=" + this.f82956f + ")";
    }
}
