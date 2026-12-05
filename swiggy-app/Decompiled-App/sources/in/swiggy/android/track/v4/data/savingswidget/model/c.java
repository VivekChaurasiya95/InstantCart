package in.swiggy.android.track.v4.data.savingswidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66583a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f66585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f66586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CTA f66590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f66591j;

    public c(String str, String str2, String str3, List list, a aVar, String str4, String str5, String str6, CTA cta, AnalyticsData analyticsData) {
        this.f66583a = str;
        this.b = str2;
        this.f66584c = str3;
        this.f66585d = list;
        this.f66586e = aVar;
        this.f66587f = str4;
        this.f66588g = str5;
        this.f66589h = str6;
        this.f66590i = cta;
        this.f66591j = analyticsData;
    }

    public final List a() {
        List listC = this.f66585d;
        if (listC.isEmpty()) {
            String str = this.b;
            listC = !StringsKt.T(str) ? z.c(new b(str, this.f66584c)) : EmptyList.f87280a;
        }
        return listC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66583a, cVar.f66583a) && this.b.equals(cVar.b) && Intrinsics.e(this.f66584c, cVar.f66584c) && this.f66585d.equals(cVar.f66585d) && Intrinsics.e(this.f66586e, cVar.f66586e) && Intrinsics.e(this.f66587f, cVar.f66587f) && Intrinsics.e(this.f66588g, cVar.f66588g) && Intrinsics.e(this.f66589h, cVar.f66589h) && Intrinsics.e(this.f66590i, cVar.f66590i) && Intrinsics.e(this.f66591j, cVar.f66591j);
    }

    public final int hashCode() {
        String str = this.f66583a;
        int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.f66584c;
        int iD = l.d((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f66585d);
        a aVar = this.f66586e;
        int iHashCode = (iD + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str3 = this.f66587f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66588g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f66589h;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CTA cta = this.f66590i;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66591j;
        return iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackSavingsWidgetData(id=", this.f66583a, ", text=", this.b, ", textColor=");
        androidx.activity.a.A(sbW, this.f66584c, ", titles=", this.f66585d, ", animationConfig=");
        sbW.append(this.f66586e);
        sbW.append(", startIconId=");
        sbW.append(this.f66587f);
        sbW.append(", endIconId=");
        androidx.compose.ui.unit.a.z(sbW, this.f66588g, ", backgroundImageId=", this.f66589h, ", cta=");
        sbW.append(this.f66590i);
        sbW.append(", analytics=");
        sbW.append(this.f66591j);
        sbW.append(")");
        return sbW.toString();
    }
}
