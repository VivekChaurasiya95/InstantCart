package in.swiggy.android.dodigitalmenu.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45983a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LabelFont f45984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f45986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f45987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f45988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f45989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f45990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f45991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Float f45992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f45993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f45994m;
    public final boolean n;
    public final AnalyticsData o;
    public final int p;

    public m(String str, String str2, LabelFont labelFont, String str3, in.swiggy.android.dls.imageloading.e eVar, int i2, int i3, int i4, int i5, String str4, Float f2, Float f3, Float f4, boolean z, AnalyticsData analyticsData, int i6) {
        str.getClass();
        str2.getClass();
        this.f45983a = str;
        this.b = str2;
        this.f45984c = labelFont;
        this.f45985d = str3;
        this.f45986e = eVar;
        this.f45987f = i2;
        this.f45988g = i3;
        this.f45989h = i4;
        this.f45990i = i5;
        this.f45991j = str4;
        this.f45992k = f2;
        this.f45993l = f3;
        this.f45994m = f4;
        this.n = z;
        this.o = analyticsData;
        this.p = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f45983a, mVar.f45983a) && Intrinsics.e(this.b, mVar.b) && this.f45984c == mVar.f45984c && Intrinsics.e(this.f45985d, mVar.f45985d) && Intrinsics.e(this.f45986e, mVar.f45986e) && this.f45987f == mVar.f45987f && this.f45988g == mVar.f45988g && this.f45989h == mVar.f45989h && this.f45990i == mVar.f45990i && Intrinsics.e(this.f45991j, mVar.f45991j) && Intrinsics.e(this.f45992k, mVar.f45992k) && Intrinsics.e(this.f45993l, mVar.f45993l) && Intrinsics.e(this.f45994m, mVar.f45994m) && this.n == mVar.n && Intrinsics.e(this.o, mVar.o) && this.p == mVar.p;
    }

    public final int hashCode() {
        int iB = w.b(this.f45983a.hashCode() * 31, 31, this.b);
        LabelFont labelFont = this.f45984c;
        int iHashCode = (iB + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str = this.f45985d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f45986e;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f45990i, androidx.camera.camera2.internal.l.b(this.f45989h, androidx.camera.camera2.internal.l.b(this.f45988g, androidx.camera.camera2.internal.l.b(this.f45987f, (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31, 31), 31), 31), 31);
        String str2 = this.f45991j;
        int iHashCode3 = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.f45992k;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f45993l;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f45994m;
        int iC = w.c((iHashCode5 + (f4 == null ? 0 : f4.hashCode())) * 31, 31, this.n);
        AnalyticsData analyticsData = this.o;
        return Integer.hashCode(this.p) + ((iC + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ParentCategoryItemData(id=", this.f45983a, ", title=", this.b, ", titleFont=");
        sbW.append(this.f45984c);
        sbW.append(", actionLink=");
        sbW.append(this.f45985d);
        sbW.append(", imageData=");
        sbW.append(this.f45986e);
        sbW.append(", imageWidth=");
        sbW.append(this.f45987f);
        sbW.append(", imageHeight=");
        androidx.camera.camera2.internal.l.B(this.f45988g, this.f45989h, ", containerWidth=", ", containerHeight=", sbW);
        androidx.compose.ui.unit.a.x(sbW, this.f45990i, ", borderColor=", this.f45991j, ", borderRadius=");
        sbW.append(this.f45992k);
        sbW.append(", borderWidth=");
        sbW.append(this.f45993l);
        sbW.append(", borderOpacity=");
        sbW.append(this.f45994m);
        sbW.append(", showBorder=");
        sbW.append(this.n);
        sbW.append(", analytics=");
        sbW.append(this.o);
        sbW.append(", position=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
