package in.swiggy.dls.do_component_kit.vouchercard.datamodel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dovoucher.viewmodels.k;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    public final String A;
    public final String B;
    public final String C;
    public final ObservableInt D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final boolean I;
    public final boolean J;
    public final k K;
    public final k L;
    public final Function0 M;
    public final boolean N;
    public final in.swiggy.android.dls.imageloading.e O;
    public final in.swiggy.android.commonsui.swipeslider.c P;
    public final in.swiggy.android.commonsui.swipeslider.b Q;
    public final Function0 R;
    public final boolean S;
    public final ObservableBoolean T;
    public final ObservableBoolean U;
    public final boolean V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f83312a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f83313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f83314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f83315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f83318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f83319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f83320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f83321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ExpiryTimerDataModel f83322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f83323m;
    public final Boolean n;
    public final Boolean o;
    public final DoTextInfoV2 p;
    public final String q;
    public final in.swiggy.android.dls.imageloading.e r;
    public final in.swiggy.android.dls.imageloading.e s;
    public final DoTextInfoV2 t;
    public final DoTextInfoV2 u;
    public final in.swiggy.dls.common_component_kit.model.c v;
    public final Function1 w;
    public final String x;
    public final String y;
    public final List z;

    public e(Boolean bool, double d2, double d3, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, String str, in.swiggy.android.dls.imageloading.e eVar, int i2, Function0 function0, Function0 function1, w wVar, ExpiryTimerDataModel expiryTimerDataModel, Boolean bool2, Boolean bool3, Boolean bool4, DoTextInfoV2 doTextInfoV4, String str2, in.swiggy.android.dls.imageloading.e eVar2, in.swiggy.android.dls.imageloading.e eVar3, DoTextInfoV2 doTextInfoV5, DoTextInfoV2 doTextInfoV6, in.swiggy.dls.common_component_kit.model.c cVar, Function1 function2, String str3, String str4, List list, String str5, String str6, String str7, ObservableInt observableInt, ObservableField observableField, ObservableField observableField2, ObservableField observableField3, ObservableField observableField4, boolean z, boolean z2, k kVar, k kVar2, Function0 function3, boolean z3, in.swiggy.android.dls.imageloading.e eVar4, in.swiggy.android.commonsui.swipeslider.c cVar2, in.swiggy.android.commonsui.swipeslider.b bVar, Function0 function4, boolean z4, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, boolean z5) {
        list.getClass();
        this.f83312a = bool;
        this.b = d2;
        this.f83313c = d3;
        this.f83314d = doTextInfoV2;
        this.f83315e = doTextInfoV3;
        this.f83316f = str;
        this.f83317g = eVar;
        this.f83318h = i2;
        this.f83319i = function0;
        this.f83320j = function1;
        this.f83321k = wVar;
        this.f83322l = expiryTimerDataModel;
        this.f83323m = bool2;
        this.n = bool3;
        this.o = bool4;
        this.p = doTextInfoV4;
        this.q = str2;
        this.r = eVar2;
        this.s = eVar3;
        this.t = doTextInfoV5;
        this.u = doTextInfoV6;
        this.v = cVar;
        this.w = function2;
        this.x = str3;
        this.y = str4;
        this.z = list;
        this.A = str5;
        this.B = str6;
        this.C = str7;
        this.D = observableInt;
        this.E = observableField;
        this.F = observableField2;
        this.G = observableField3;
        this.H = observableField4;
        this.I = z;
        this.J = z2;
        this.K = kVar;
        this.L = kVar2;
        this.M = function3;
        this.N = z3;
        this.O = eVar4;
        this.P = cVar2;
        this.Q = bVar;
        this.R = function4;
        this.S = z4;
        this.T = observableBoolean;
        this.U = observableBoolean2;
        this.V = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f83312a.equals(eVar.f83312a) && Double.compare(this.b, eVar.b) == 0 && Double.compare(this.f83313c, eVar.f83313c) == 0 && this.f83314d.equals(eVar.f83314d) && this.f83315e.equals(eVar.f83315e) && Intrinsics.e(this.f83316f, eVar.f83316f) && Intrinsics.e(this.f83317g, eVar.f83317g) && this.f83318h == eVar.f83318h && this.f83319i.equals(eVar.f83319i) && this.f83320j.equals(eVar.f83320j) && this.f83321k.equals(eVar.f83321k) && this.f83322l.equals(eVar.f83322l) && this.f83323m.equals(eVar.f83323m) && this.n.equals(eVar.n) && Intrinsics.e(this.o, eVar.o) && this.p.equals(eVar.p) && Intrinsics.e(this.q, eVar.q) && Intrinsics.e(this.r, eVar.r) && Intrinsics.e(this.s, eVar.s) && this.t.equals(eVar.t) && this.u.equals(eVar.u) && this.v.equals(eVar.v) && this.w.equals(eVar.w) && Intrinsics.e(this.x, eVar.x) && Intrinsics.e(this.y, eVar.y) && Intrinsics.e(this.z, eVar.z) && Intrinsics.e(this.A, eVar.A) && Intrinsics.e(this.B, eVar.B) && Intrinsics.e(this.C, eVar.C) && Intrinsics.e(this.D, eVar.D) && Intrinsics.e(this.E, eVar.E) && Intrinsics.e(this.F, eVar.F) && Intrinsics.e(this.G, eVar.G) && Intrinsics.e(this.H, eVar.H) && this.I == eVar.I && this.J == eVar.J && this.K == eVar.K && this.L == eVar.L && Intrinsics.e(this.M, eVar.M) && this.N == eVar.N && Intrinsics.e(this.O, eVar.O) && Intrinsics.e(this.P, eVar.P) && Intrinsics.e(this.Q, eVar.Q) && Intrinsics.e(this.R, eVar.R) && this.S == eVar.S && Intrinsics.e(this.T, eVar.T) && Intrinsics.e(this.U, eVar.U) && this.V == eVar.V) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = n0.a(this.f83315e, n0.a(this.f83314d, a1.b(this.f83313c, a1.b(this.b, this.f83312a.hashCode() * 31, 31), 31), 31), 31);
        String str = this.f83316f;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f83317g;
        int iHashCode2 = (this.n.hashCode() + ((this.f83323m.hashCode() + ((this.f83322l.hashCode() + ((this.f83321k.hashCode() + androidx.activity.a.e(this.f83320j, androidx.activity.a.e(this.f83319i, l.b(this.f83318h, (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31), 31), 31)) * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.o;
        int iA2 = n0.a(this.p, (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31, 31);
        String str2 = this.q;
        int iHashCode3 = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.r;
        int iHashCode4 = (iHashCode3 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.s;
        int iB = androidx.activity.a.b((this.v.hashCode() + n0.a(this.u, n0.a(this.t, (iHashCode4 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31, 31), 31)) * 31, 31, this.w);
        String str3 = this.x;
        int iHashCode5 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.y;
        int iD = l.d((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.z);
        String str5 = this.A;
        int iHashCode6 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.B;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.C;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ObservableInt observableInt = this.D;
        int iHashCode9 = (iHashCode8 + (observableInt == null ? 0 : observableInt.hashCode())) * 31;
        ObservableField observableField = this.E;
        int iHashCode10 = (iHashCode9 + (observableField == null ? 0 : observableField.hashCode())) * 31;
        ObservableField observableField2 = this.F;
        int iHashCode11 = (iHashCode10 + (observableField2 == null ? 0 : observableField2.hashCode())) * 31;
        ObservableField observableField3 = this.G;
        int iHashCode12 = (iHashCode11 + (observableField3 == null ? 0 : observableField3.hashCode())) * 31;
        ObservableField observableField4 = this.H;
        int iHashCode13 = (this.L.hashCode() + ((this.K.hashCode() + defpackage.w.c(defpackage.w.c((iHashCode12 + (observableField4 == null ? 0 : observableField4.hashCode())) * 31, 31, this.I), 31, this.J)) * 31)) * 31;
        Function0 function0 = this.M;
        int iC = defpackage.w.c((iHashCode13 + (function0 == null ? 0 : function0.hashCode())) * 31, 31, this.N);
        in.swiggy.android.dls.imageloading.e eVar4 = this.O;
        int iHashCode14 = (iC + (eVar4 == null ? 0 : eVar4.hashCode())) * 31;
        in.swiggy.android.commonsui.swipeslider.c cVar = this.P;
        int iHashCode15 = (iHashCode14 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        in.swiggy.android.commonsui.swipeslider.b bVar = this.Q;
        int iHashCode16 = (iHashCode15 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Function0 function1 = this.R;
        int iC2 = defpackage.w.c((iHashCode16 + (function1 == null ? 0 : function1.hashCode())) * 31, 31, this.S);
        ObservableBoolean observableBoolean = this.T;
        int iHashCode17 = (iC2 + (observableBoolean == null ? 0 : observableBoolean.hashCode())) * 31;
        ObservableBoolean observableBoolean2 = this.U;
        return Boolean.hashCode(this.V) + ((iHashCode17 + (observableBoolean2 != null ? observableBoolean2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoucherDetailCardDataModel(isOutOfStock=");
        sb.append(this.f83312a);
        sb.append(", mrp=");
        sb.append(this.b);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", offerPrice=", this.f83313c, ", vendorName=");
        sb.append(this.f83314d);
        sb.append(", dishItem=");
        sb.append(this.f83315e);
        sb.append(", rating=");
        sb.append(this.f83316f);
        sb.append(", heroImage=");
        sb.append(this.f83317g);
        sb.append(", quantity=");
        sb.append(this.f83318h);
        sb.append(", onIncrementClick=");
        sb.append(this.f83319i);
        sb.append(", onDecrementClick=");
        sb.append(this.f83320j);
        sb.append(", buttonSizeV2=");
        sb.append(this.f83321k);
        sb.append(", expiryTimer=");
        sb.append(this.f83322l);
        sb.append(", isVeg=");
        sb.append(this.f83323m);
        sb.append(", isNonVeg=");
        a1.z(sb, this.n, ", showSeparator=", this.o, ", badgeText=");
        sb.append(this.p);
        sb.append(", badgeBackgroundColor=");
        sb.append(this.q);
        sb.append(", badgeIcon=");
        sb.append(this.r);
        sb.append(", vendorLogo=");
        sb.append(this.s);
        sb.append(", dishDescription=");
        sb.append(this.t);
        sb.append(", distance=");
        sb.append(this.u);
        sb.append(", buttonCTA=");
        sb.append(this.v);
        sb.append(", onAddButtonClick=");
        sb.append(this.w);
        sb.append(", primaryButtonLabel=");
        androidx.compose.ui.unit.a.z(sb, this.x, ", secondaryButtonLabel=", this.y, ", tncItems=");
        androidx.activity.a.B(sb, this.z, ", outletNavigationUrl=", this.A, ", outletNavigationType=");
        androidx.compose.ui.unit.a.z(sb, this.B, ", outOfStockLabel=", this.C, ", quantityObservable=");
        sb.append(this.D);
        sb.append(", maxLimitMessageObservable=");
        sb.append(this.E);
        sb.append(", minLimitMessageObservable=");
        sb.append(this.F);
        sb.append(", soldOutToastMessageObservable=");
        sb.append(this.G);
        sb.append(", redeemErrorToastMessageObservable=");
        sb.append(this.H);
        sb.append(", isDealActive=");
        sb.append(this.I);
        sb.append(", isLoggedIn=");
        sb.append(this.J);
        sb.append(", onPrimaryButtonClick=");
        sb.append(this.K);
        sb.append(", onSecondaryButtonClick=");
        sb.append(this.L);
        sb.append(", onOutletClick=");
        sb.append(this.M);
        sb.append(", isDineCashCategory=");
        sb.append(this.N);
        sb.append(", rightIcon=");
        sb.append(this.O);
        sb.append(", swipeSliderDataModel=");
        sb.append(this.P);
        sb.append(", swipeSliderAnalyticsDelegate=");
        sb.append(this.Q);
        sb.append(", onRedeemCtaClick=");
        sb.append(this.R);
        sb.append(", showRedeemSwipeSlider=");
        sb.append(this.S);
        sb.append(", isRedeemLoading=");
        sb.append(this.T);
        sb.append(", shouldResetRedeemSwipe=");
        sb.append(this.U);
        sb.append(", isDarkTheme=");
        return defpackage.w.q(sb, this.V, ")");
    }
}
