package in.swiggy.android.track.v4.data.nba.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66510a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f66515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f66517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.model.a f66518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.model.a f66519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RemoteLottieItem f66520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f66521m;
    public final Padding n;
    public final AnalyticsData o;
    public final boolean p;

    public a(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, in.swiggy.android.tejas.feature.superbutton.model.a aVar, in.swiggy.android.tejas.feature.superbutton.model.a aVar2, RemoteLottieItem remoteLottieItem, String str9, Padding padding, AnalyticsData analyticsData, boolean z) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        str7.getClass();
        str8.getClass();
        this.f66510a = str;
        this.b = str2;
        this.f66511c = str3;
        this.f66512d = str4;
        this.f66513e = str5;
        this.f66514f = str6;
        this.f66515g = list;
        this.f66516h = str7;
        this.f66517i = str8;
        this.f66518j = aVar;
        this.f66519k = aVar2;
        this.f66520l = remoteLottieItem;
        this.f66521m = str9;
        this.n = padding;
        this.o = analyticsData;
        this.p = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66510a, aVar.f66510a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66511c, aVar.f66511c) && Intrinsics.e(this.f66512d, aVar.f66512d) && Intrinsics.e(this.f66513e, aVar.f66513e) && Intrinsics.e(this.f66514f, aVar.f66514f) && Intrinsics.e(this.f66515g, aVar.f66515g) && Intrinsics.e(this.f66516h, aVar.f66516h) && Intrinsics.e(this.f66517i, aVar.f66517i) && Intrinsics.e(this.f66518j, aVar.f66518j) && Intrinsics.e(this.f66519k, aVar.f66519k) && Intrinsics.e(this.f66520l, aVar.f66520l) && this.f66521m.equals(aVar.f66521m) && Intrinsics.e(this.n, aVar.n) && Intrinsics.e(this.o, aVar.o) && this.p == aVar.p;
    }

    public final int hashCode() {
        int iB = w.b(w.b(l.d(w.b(w.b(w.b(w.b(w.b(this.f66510a.hashCode() * 31, 31, this.b), 31, this.f66511c), 31, this.f66512d), 31, this.f66513e), 31, this.f66514f), 31, this.f66515g), 31, this.f66516h), 31, this.f66517i);
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = this.f66518j;
        int iHashCode = (iB + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar2 = this.f66519k;
        int iHashCode2 = (iHashCode + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        RemoteLottieItem remoteLottieItem = this.f66520l;
        int iB2 = w.b((iHashCode2 + (remoteLottieItem == null ? 0 : remoteLottieItem.hashCode())) * 31, 31, this.f66521m);
        Padding padding = this.n;
        int iHashCode3 = (iB2 + (padding == null ? 0 : padding.hashCode())) * 31;
        AnalyticsData analyticsData = this.o;
        return Boolean.hashCode(this.p) + ((iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackNBAWidgetData(id=", this.f66510a, ", backgroundColor=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f66511c, ", titleColor=", this.f66512d, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f66513e, ", subTitleColor=", this.f66514f, ", orderItemsDataList=");
        androidx.activity.a.B(sbW, this.f66515g, ", otpString=", this.f66516h, ", otpBgColor=");
        sbW.append(this.f66517i);
        sbW.append(", primaryButton=");
        sbW.append(this.f66518j);
        sbW.append(", secondaryButton=");
        sbW.append(this.f66519k);
        sbW.append(", lottieItem=");
        sbW.append(this.f66520l);
        sbW.append(", logoImageId=");
        sbW.append(this.f66521m);
        sbW.append(", widgetPadding=");
        sbW.append(this.n);
        sbW.append(", analytics=");
        sbW.append(this.o);
        sbW.append(", shakeable=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
