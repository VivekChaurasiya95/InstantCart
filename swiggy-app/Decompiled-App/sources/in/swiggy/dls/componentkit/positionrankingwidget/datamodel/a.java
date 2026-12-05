package in.swiggy.dls.componentkit.positionrankingwidget.datamodel;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81507a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f81508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f81509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f81510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f81511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f81512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f81513h;

    public a(String str, String str2, Integer num, Integer num2, List list, List list2, List list3, TextStyleV2 textStyleV2) {
        this.f81507a = str;
        this.b = str2;
        this.f81508c = num;
        this.f81509d = num2;
        this.f81510e = list;
        this.f81511f = list2;
        this.f81512g = list3;
        this.f81513h = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81507a.equals(aVar.f81507a) && this.b.equals(aVar.b) && Intrinsics.e(this.f81508c, aVar.f81508c) && Intrinsics.e(this.f81509d, aVar.f81509d) && Intrinsics.e(this.f81510e, aVar.f81510e) && Intrinsics.e(this.f81511f, aVar.f81511f) && Intrinsics.e(this.f81512g, aVar.f81512g) && this.f81513h == aVar.f81513h;
    }

    public final int hashCode() {
        int iB = w.b(this.f81507a.hashCode() * 31, 31, this.b);
        Integer num = this.f81508c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f81509d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List list = this.f81510e;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f81511f;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.f81512g;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f81513h;
        return iHashCode5 + (textStyleV2 != null ? textStyleV2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PositionRankingWidgetDataModel(text=", this.f81507a, ", assetId=", this.b, ", outerStroke=");
        a1.A(sbW, this.f81508c, ", innerStroke=", this.f81509d, ", outerGradientColours=");
        com.google.android.gms.internal.ads.a.y(sbW, this.f81510e, ", innerGradientColours=", this.f81511f, ", fillGradientColours=");
        sbW.append(this.f81512g);
        sbW.append(", fontName=");
        sbW.append(this.f81513h);
        sbW.append(")");
        return sbW.toString();
    }
}
