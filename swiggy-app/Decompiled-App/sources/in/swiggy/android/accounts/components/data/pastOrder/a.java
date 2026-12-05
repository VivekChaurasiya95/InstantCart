package in.swiggy.android.accounts.components.data.pastOrder;

import android.text.Spanned;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.accounts.dataModel.d;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.order.history.model.f;
import in.swiggy.android.tejas.oldapi.models.order.p;
import in.swiggy.dls.componentkit.orderitemcard.models.k;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends d {
    public final String A;
    public final int B;
    public final String C;
    public final boolean D;
    public final Integer E;
    public final int F;
    public final int G;
    public final int H;
    public final boolean I;
    public final f J;
    public final String K;
    public final boolean L;
    public final boolean M;
    public final Function0 N;
    public final Function1 O;
    public final boolean P;
    public final List Q;
    public final Function1 R;
    public final in.swiggy.android.tejas.feature.order.history.model.b.C0118b S;
    public final BusinessLine T;
    public final AppType U;
    public final k V;
    public final in.swiggy.android.differentialapps.b W;
    public boolean X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29410a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f29413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Spanned f29414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f29415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f29418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f29419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final double f29421m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final Boolean q;
    public final Double r;
    public final String s;
    public final Function0 t;
    public final Function0 u;
    public final Function0 v;
    public final Function2 w;
    public final c x;
    public final Function0 y;
    public final String z;

    public a(String str, String str2, String str3, String str4, double d2, Spanned spanned, String str5, boolean z, boolean z2, boolean z3, p pVar, int i2, double d3, boolean z4, String str6, boolean z5, Boolean bool, Double d4, String str7, Function0 function0, Function0 function1, Function0 function2, Function2 function3, c cVar, Function0 function4, String str8, String str9, int i3, String str10, boolean z6, Integer num, int i4, int i5, int i6, boolean z7, f fVar, String str11, boolean z8, boolean z9, Function0 function5, Function1 function6, boolean z10, List list, Function1 function7, in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b, BusinessLine businessLine, AppType appType, k kVar, in.swiggy.android.differentialapps.b bVar) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        cVar.getClass();
        function4.getClass();
        function6.getClass();
        list.getClass();
        function7.getClass();
        appType.getClass();
        this.f29410a = str;
        this.b = str2;
        this.f29411c = str3;
        this.f29412d = str4;
        this.f29413e = d2;
        this.f29414f = spanned;
        this.f29415g = str5;
        this.f29416h = z;
        this.f29417i = z2;
        this.f29418j = z3;
        this.f29419k = pVar;
        this.f29420l = i2;
        this.f29421m = d3;
        this.n = z4;
        this.o = str6;
        this.p = z5;
        this.q = bool;
        this.r = d4;
        this.s = str7;
        this.t = function0;
        this.u = function1;
        this.v = function2;
        this.w = function3;
        this.x = cVar;
        this.y = function4;
        this.z = str8;
        this.A = str9;
        this.B = i3;
        this.C = str10;
        this.D = z6;
        this.E = num;
        this.F = i4;
        this.G = i5;
        this.H = i6;
        this.I = z7;
        this.J = fVar;
        this.K = str11;
        this.L = z8;
        this.M = z9;
        this.N = function5;
        this.O = function6;
        this.P = z10;
        this.Q = list;
        this.R = function7;
        this.S = c0118b;
        this.T = businessLine;
        this.U = appType;
        this.V = kVar;
        this.W = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f29410a, aVar.f29410a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f29411c, aVar.f29411c) && Intrinsics.e(this.f29412d, aVar.f29412d) && Double.compare(this.f29413e, aVar.f29413e) == 0 && Intrinsics.e(this.f29414f, aVar.f29414f) && this.f29415g.equals(aVar.f29415g) && this.f29416h == aVar.f29416h && this.f29417i == aVar.f29417i && this.f29418j == aVar.f29418j && Intrinsics.e(this.f29419k, aVar.f29419k) && this.f29420l == aVar.f29420l && Double.compare(this.f29421m, aVar.f29421m) == 0 && this.n == aVar.n && Intrinsics.e(this.o, aVar.o) && this.p == aVar.p && Intrinsics.e(this.q, aVar.q) && Intrinsics.e(this.r, aVar.r) && Intrinsics.e(this.s, aVar.s) && Intrinsics.e(this.t, aVar.t) && Intrinsics.e(this.u, aVar.u) && Intrinsics.e(this.v, aVar.v) && Intrinsics.e(this.w, aVar.w) && Intrinsics.e(this.x, aVar.x) && Intrinsics.e(this.y, aVar.y) && Intrinsics.e(this.z, aVar.z) && this.A.equals(aVar.A) && this.B == aVar.B && Intrinsics.e(this.C, aVar.C) && this.D == aVar.D && Intrinsics.e(this.E, aVar.E) && this.F == aVar.F && this.G == aVar.G && this.H == aVar.H && this.I == aVar.I && Intrinsics.e(this.J, aVar.J) && this.K.equals(aVar.K) && this.L == aVar.L && this.M == aVar.M && Intrinsics.e(this.N, aVar.N) && Intrinsics.e(this.O, aVar.O) && this.P == aVar.P && Intrinsics.e(this.Q, aVar.Q) && Intrinsics.e(this.R, aVar.R) && Intrinsics.e(this.S, aVar.S) && this.T == aVar.T && this.U == aVar.U && this.V.equals(aVar.V) && this.W.equals(aVar.W);
    }

    public final int hashCode() {
        String str = this.f29410a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29411c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f29412d;
        int iB = a1.b(this.f29413e, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 961, 31);
        Spanned spanned = this.f29414f;
        int iC = w.c(w.c(w.c(w.b((iB + (spanned == null ? 0 : spanned.hashCode())) * 31, 31, this.f29415g), 31, this.f29416h), 31, this.f29417i), 31, this.f29418j);
        p pVar = this.f29419k;
        int iC2 = w.c(a1.b(this.f29421m, l.b(this.f29420l, (iC + (pVar == null ? 0 : pVar.hashCode())) * 31, 31), 31), 31, this.n);
        String str5 = this.o;
        int iC3 = w.c((iC2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.p);
        Boolean bool = this.q;
        int iHashCode4 = (iC3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d2 = this.r;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str6 = this.s;
        int iE = androidx.activity.a.e(this.y, (this.x.hashCode() + ((this.w.hashCode() + androidx.activity.a.e(this.v, androidx.activity.a.e(this.u, androidx.activity.a.e(this.t, (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31), 31)) * 31)) * 31, 31);
        String str7 = this.z;
        int iB2 = l.b(this.B, w.b((iE + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.A), 31);
        String str8 = this.C;
        int iC4 = w.c((iB2 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.D);
        Integer num = this.E;
        int iC5 = w.c(l.b(this.H, l.b(this.G, l.b(this.F, (iC4 + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31, this.I);
        f fVar = this.J;
        int iC6 = w.c(w.c(w.b((iC5 + (fVar == null ? 0 : fVar.hashCode())) * 31, 31, this.K), 31, this.L), 31, this.M);
        Function0 function0 = this.N;
        int iB3 = androidx.activity.a.b(l.d(w.c(androidx.activity.a.b((iC6 + (function0 == null ? 0 : function0.hashCode())) * 31, 31, this.O), 31, this.P), 31, this.Q), 31, this.R);
        in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b = this.S;
        int iHashCode6 = (iB3 + (c0118b == null ? 0 : c0118b.hashCode())) * 31;
        BusinessLine businessLine = this.T;
        return this.W.hashCode() + ((this.V.hashCode() + ((this.U.hashCode() + ((iHashCode6 + (businessLine != null ? businessLine.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PastOrderUIState(displayableAddress=", this.f29410a, ", restaurantCoverImageId=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f29411c, ", subtitle=", this.f29412d, ", ticketStatus=null, totalAmount=");
        sbW.append(this.f29413e);
        sbW.append(", itemsSummary=");
        sbW.append((Object) this.f29414f);
        sbW.append(", orderTime=");
        sbW.append(this.f29415g);
        sbW.append(", isReorderAllowed=");
        sbW.append(this.f29416h);
        sbW.append(", isStructured=");
        sbW.append(this.f29417i);
        sbW.append(", showRatingOption=");
        sbW.append(this.f29418j);
        sbW.append(", ratingMeta=");
        sbW.append(this.f29419k);
        sbW.append(", isRated=");
        sbW.append(this.f29420l);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", rating=", this.f29421m, ", isNoRush=");
        androidx.compose.ui.unit.a.B(sbW, this.n, ", orderStatus=", this.o, ", showOrderHelp=");
        sbW.append(this.p);
        sbW.append(", showTotalDiscount=");
        sbW.append(this.q);
        sbW.append(", totalDiscountAmount=");
        sbW.append(this.r);
        sbW.append(", totalDiscountSummary=");
        sbW.append(this.s);
        sbW.append(", orderDetailClickAction=");
        x0.C(sbW, this.t, ", orderDetailImpression=", this.u, ", reorderClickAction=");
        sbW.append(this.v);
        sbW.append(", rateOrderClickAction=");
        sbW.append(this.w);
        sbW.append(", rateBulkOrderClickAction=");
        sbW.append(this.x);
        sbW.append(", orderHelpClickAction=");
        sbW.append(this.y);
        sbW.append(", pudoAmount=");
        androidx.compose.ui.unit.a.z(sbW, this.z, ", amount=", this.A, ", type=");
        androidx.compose.ui.unit.a.x(sbW, this.B, ", orderStatusText=", this.C, ", showOrderStatus=");
        sbW.append(this.D);
        sbW.append(", orderStatusIcon=");
        sbW.append(this.E);
        sbW.append(", angledBackground=");
        l.B(this.F, this.G, ", getBannerImageWidth=", ", getBannerImageHeight=", sbW);
        h.B(sbW, this.H, ", showRateMealBanner=", this.I, ", plData=");
        sbW.append(this.J);
        sbW.append(", refundStatus=");
        sbW.append(this.K);
        sbW.append(", refundsAvailable=");
        com.airbnb.lottie.compose.a.A(sbW, this.L, ", refundIsInProcess=", this.M, ", refundsClickAction=");
        sbW.append(this.N);
        sbW.append(", analyticCall=");
        sbW.append(this.O);
        sbW.append(", showTopSeparator=");
        com.airbnb.lottie.compose.a.z(sbW, this.P, ", shipments=", this.Q, ", getShipmentStatus=");
        sbW.append(this.R);
        sbW.append(", reOrderCtaMeta=");
        sbW.append(this.S);
        sbW.append(", businessLineType=");
        sbW.append(this.T);
        sbW.append(", appType=");
        sbW.append(this.U);
        sbW.append(", orderItemCardModel=");
        sbW.append(this.V);
        sbW.append(", differentialAppExperienceProvider=");
        sbW.append(this.W);
        sbW.append(")");
        return sbW.toString();
    }
}
