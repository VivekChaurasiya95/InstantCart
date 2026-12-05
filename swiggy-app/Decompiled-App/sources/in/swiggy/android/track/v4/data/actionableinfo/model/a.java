package in.swiggy.android.track.v4.data.actionableinfo.model;

import com.swiggy.gandalf.widgets.v2.StylizedText;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66416a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CTA f66418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f66421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f66423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f66424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final StylizedText f66425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final StylizedText f66426l;

    public a(String str, String str2, String str3, CTA cta, String str4, boolean z, AnalyticsData analyticsData, String str5, String str6, String str7, StylizedText stylizedText, StylizedText stylizedText2) {
        this.f66416a = str;
        this.b = str2;
        this.f66417c = str3;
        this.f66418d = cta;
        this.f66419e = str4;
        this.f66420f = z;
        this.f66421g = analyticsData;
        this.f66422h = str5;
        this.f66423i = str6;
        this.f66424j = str7;
        this.f66425k = stylizedText;
        this.f66426l = stylizedText2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66416a, aVar.f66416a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66417c, aVar.f66417c) && Intrinsics.e(this.f66418d, aVar.f66418d) && Intrinsics.e(this.f66419e, aVar.f66419e) && this.f66420f == aVar.f66420f && Intrinsics.e(this.f66421g, aVar.f66421g) && Intrinsics.e(this.f66422h, aVar.f66422h) && Intrinsics.e(this.f66423i, aVar.f66423i) && Intrinsics.e(this.f66424j, aVar.f66424j) && Intrinsics.e(this.f66425k, aVar.f66425k) && Intrinsics.e(this.f66426l, aVar.f66426l);
    }

    public final int hashCode() {
        String str = this.f66416a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66417c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CTA cta = this.f66418d;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str4 = this.f66419e;
        int iC = w.c((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f66420f);
        AnalyticsData analyticsData = this.f66421g;
        int iHashCode5 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str5 = this.f66422h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f66423i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f66424j;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        StylizedText stylizedText = this.f66425k;
        int iHashCode9 = (iHashCode8 + (stylizedText == null ? 0 : stylizedText.hashCode())) * 31;
        StylizedText stylizedText2 = this.f66426l;
        return iHashCode9 + (stylizedText2 != null ? stylizedText2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ActionableInfoItemData(startImageId=", this.f66416a, ", text=", this.b, ", subText=");
        sbW.append(this.f66417c);
        sbW.append(", cta=");
        sbW.append(this.f66418d);
        sbW.append(", ctaImageId=");
        androidx.compose.ui.unit.a.A(sbW, this.f66419e, ", shouldShowLoader=", this.f66420f, ", analytics=");
        sbW.append(this.f66421g);
        sbW.append(", textColor=");
        sbW.append(this.f66422h);
        sbW.append(", endImageText=");
        androidx.compose.ui.unit.a.z(sbW, this.f66423i, ", endImageId=", this.f66424j, ", stylizedText=");
        sbW.append(this.f66425k);
        sbW.append(", stylizedSubText=");
        sbW.append(this.f66426l);
        sbW.append(")");
        return sbW.toString();
    }
}
