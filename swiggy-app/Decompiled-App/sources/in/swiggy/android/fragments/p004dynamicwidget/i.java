package in.swiggy.android.fragments.p004dynamicwidget;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.a;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import utils.b;

/* JADX INFO: loaded from: classes6.dex */
public final class i {
    public final PopUpSource A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final Boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardType f51410a;
    public final BannerType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PopUpWidgetCrossButtonPosition f51413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f51414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f51415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f51416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CTA f51417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f51418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f51419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f51420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f51421m;
    public final String n;
    public final String o;
    public final FrequencyCapping p;
    public final Long q;
    public final BusinessLine r;
    public final boolean s;
    public final LottieStyle t;
    public final List u;
    public final List v;
    public final PopUpPeriodicFrequencyCap w;
    public final boolean x;
    public final boolean y;
    public final b z;

    public i(CardType cardType, BannerType bannerType, String str, boolean z, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, float f2, float f3, String str2, CTA cta, Integer num, boolean z2, boolean z3, String str3, String str4, String str5, FrequencyCapping frequencyCapping, Long l2, BusinessLine businessLine, boolean z4, LottieStyle lottieStyle, List list, List list2, PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap, boolean z5, boolean z6, b bVar, PopUpSource popUpSource, String str6, String str7, String str8, String str9, String str10, Boolean bool, int i2, int i3) {
        FrequencyCapping frequencyCapping2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : frequencyCapping;
        Long l3 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : l2;
        BusinessLine businessLine2 = (i2 & 131072) != 0 ? BusinessLine.Food : businessLine;
        List list3 = (i2 & 1048576) != 0 ? null : list;
        List list4 = (i2 & 2097152) != 0 ? null : list2;
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap2 = (i2 & 4194304) != 0 ? null : popUpPeriodicFrequencyCap;
        boolean z7 = (i2 & 8388608) != 0 ? false : z5;
        boolean z8 = (i2 & 16777216) != 0 ? true : z6;
        b bVar2 = (i2 & 33554432) != 0 ? null : bVar;
        PopUpSource popUpSource2 = (i2 & 67108864) != 0 ? null : popUpSource;
        String str11 = (i2 & 134217728) != 0 ? null : str6;
        String str12 = (i2 & 268435456) != 0 ? null : str7;
        String str13 = (i2 & 536870912) != 0 ? null : str8;
        String str14 = (i2 & 1073741824) != 0 ? null : str9;
        String str15 = (i2 & Integer.MIN_VALUE) != 0 ? null : str10;
        Boolean bool2 = (i3 & 1) != 0 ? null : bool;
        cardType.getClass();
        bannerType.getClass();
        str.getClass();
        popUpWidgetCrossButtonPosition.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        businessLine2.getClass();
        this.f51410a = cardType;
        this.b = bannerType;
        this.f51411c = str;
        this.f51412d = z;
        this.f51413e = popUpWidgetCrossButtonPosition;
        this.f51414f = f2;
        this.f51415g = f3;
        this.f51416h = str2;
        this.f51417i = cta;
        this.f51418j = num;
        this.f51419k = z2;
        this.f51420l = z3;
        this.f51421m = str3;
        this.n = str4;
        this.o = str5;
        this.p = frequencyCapping2;
        this.q = l3;
        this.r = businessLine2;
        this.s = z4;
        this.t = lottieStyle;
        this.u = list3;
        this.v = list4;
        this.w = popUpPeriodicFrequencyCap2;
        this.x = z7;
        this.y = z8;
        this.z = bVar2;
        this.A = popUpSource2;
        this.B = str11;
        this.C = str12;
        this.D = str13;
        this.E = str14;
        this.F = str15;
        this.G = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f51410a == iVar.f51410a && this.b == iVar.b && Intrinsics.e(this.f51411c, iVar.f51411c) && this.f51412d == iVar.f51412d && this.f51413e == iVar.f51413e && Float.compare(this.f51414f, iVar.f51414f) == 0 && Float.compare(this.f51415g, iVar.f51415g) == 0 && Intrinsics.e(this.f51416h, iVar.f51416h) && Intrinsics.e(this.f51417i, iVar.f51417i) && Intrinsics.e(this.f51418j, iVar.f51418j) && this.f51419k == iVar.f51419k && this.f51420l == iVar.f51420l && Intrinsics.e(this.f51421m, iVar.f51421m) && Intrinsics.e(this.n, iVar.n) && Intrinsics.e(this.o, iVar.o) && Intrinsics.e(this.p, iVar.p) && Intrinsics.e(this.q, iVar.q) && this.r == iVar.r && this.s == iVar.s && Intrinsics.e(this.t, iVar.t) && Intrinsics.e(this.u, iVar.u) && Intrinsics.e(this.v, iVar.v) && Intrinsics.e(this.w, iVar.w) && this.x == iVar.x && this.y == iVar.y && Intrinsics.e(this.z, iVar.z) && this.A == iVar.A && Intrinsics.e(this.B, iVar.B) && Intrinsics.e(this.C, iVar.C) && Intrinsics.e(this.D, iVar.D) && Intrinsics.e(this.E, iVar.E) && Intrinsics.e(this.F, iVar.F) && Intrinsics.e(this.G, iVar.G);
    }

    public final int hashCode() {
        int iB = w.b(a1.c(this.f51415g, a1.c(this.f51414f, (this.f51413e.hashCode() + w.c(w.b((this.b.hashCode() + (this.f51410a.hashCode() * 31)) * 31, 31, this.f51411c), 31, this.f51412d)) * 31, 31), 31), 31, this.f51416h);
        CTA cta = this.f51417i;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        Integer num = this.f51418j;
        int iB2 = w.b(w.b(w.b(w.c(w.c((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f51419k), 31, this.f51420l), 31, this.f51421m), 31, this.n), 31, this.o);
        FrequencyCapping frequencyCapping = this.p;
        int iHashCode2 = (iB2 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        Long l2 = this.q;
        int iC = w.c((this.r.hashCode() + ((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31)) * 31, 31, this.s);
        LottieStyle lottieStyle = this.t;
        int iHashCode3 = (iC + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31;
        List list = this.u;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.v;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = this.w;
        int iC2 = w.c(w.c((iHashCode5 + (popUpPeriodicFrequencyCap == null ? 0 : popUpPeriodicFrequencyCap.hashCode())) * 31, 31, this.x), 31, this.y);
        b bVar = this.z;
        int iHashCode6 = (iC2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        PopUpSource popUpSource = this.A;
        int iHashCode7 = (iHashCode6 + (popUpSource == null ? 0 : popUpSource.hashCode())) * 31;
        String str = this.B;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.C;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.D;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.E;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.F;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.G;
        return iHashCode12 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DynamicWidgetArgs(cardType=");
        sb.append(this.f51410a);
        sb.append(", bannerType=");
        sb.append(this.b);
        sb.append(", url=");
        a.A(sb, this.f51411c, ", isDismissible=", this.f51412d, ", popUpWidgetCrossButtonPosition=");
        sb.append(this.f51413e);
        sb.append(", ratio=");
        sb.append(this.f51414f);
        sb.append(", horizontalMargin=");
        sb.append(this.f51415g);
        sb.append(", nextStepData=");
        sb.append(this.f51416h);
        sb.append(", cta=");
        sb.append(this.f51417i);
        sb.append(", autoCloseTime=");
        sb.append(this.f51418j);
        sb.append(", autoDismiss=");
        com.airbnb.lottie.compose.a.A(sb, this.f51419k, ", backgroundTransparency=", this.f51420l, ", entityId=");
        a.z(sb, this.f51421m, ", entityType=", this.n, ", pageName=");
        sb.append(this.o);
        sb.append(", frequencyCapping=");
        sb.append(this.p);
        sb.append(", serverTimeInMillis=");
        sb.append(this.q);
        sb.append(", businessLine=");
        sb.append(this.r);
        sb.append(", cardTransparency=");
        sb.append(this.s);
        sb.append(", lottieStyle=");
        sb.append(this.t);
        sb.append(", dynamicData=");
        com.google.android.gms.internal.ads.a.y(sb, this.u, ", dynamicDataV2=", this.v, ", periodicFrequencyCap=");
        sb.append(this.w);
        sb.append(", isDynamicHeight=");
        sb.append(this.x);
        sb.append(", sendGenericDynamicWidgetEvents=");
        sb.append(this.y);
        sb.append(", milestoneViewBoundsData=");
        sb.append(this.z);
        sb.append(", source=");
        sb.append(this.A);
        sb.append(", backgroundImageUrl=");
        sb.append(this.B);
        sb.append(", storeId=");
        a.z(sb, this.C, ", itemId=", this.D, ", orderType=");
        a.z(sb, this.E, ", orderId=", this.F, ", darkTheme=");
        return k.j(sb, this.G, ")");
    }
}
