package in.swiggy.android.accounts.components.data.activeOrder;

import android.text.Spanned;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.accounts.dataModel.d;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i;
import in.swiggy.dls.componentkit.orderitemcard.models.k;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends d {
    public final Function1 A;
    public final i B;
    public final BusinessLine C;
    public final boolean D;
    public final k E;
    public final ThemeType F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29264a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f29268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f29269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Spanned f29270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f29272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f29274l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f29275m;
    public final Function0 n;
    public final Function0 o;
    public final String p;
    public final String q;
    public final String r;
    public final int s;
    public final String t;
    public final boolean u;
    public final boolean v;
    public final Integer w;
    public final int x;
    public final boolean y;
    public final List z;

    public a(boolean z, String str, String str2, String str3, String str4, double d2, String str5, Spanned spanned, boolean z2, boolean z3, boolean z4, Function0 function0, Function0 function1, Function0 function2, Function0 function3, String str6, String str7, String str8, int i2, String str9, boolean z5, boolean z6, Integer num, int i3, boolean z7, List list, Function1 function4, i iVar, BusinessLine businessLine, boolean z8, k kVar, ThemeType themeType) {
        str5.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        list.getClass();
        function4.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.f29264a = z;
        this.b = str;
        this.f29265c = str2;
        this.f29266d = str3;
        this.f29267e = str4;
        this.f29268f = d2;
        this.f29269g = str5;
        this.f29270h = spanned;
        this.f29271i = z2;
        this.f29272j = z3;
        this.f29273k = z4;
        this.f29274l = function0;
        this.f29275m = function1;
        this.n = function2;
        this.o = function3;
        this.p = str6;
        this.q = str7;
        this.r = str8;
        this.s = i2;
        this.t = str9;
        this.u = z5;
        this.v = z6;
        this.w = num;
        this.x = i3;
        this.y = z7;
        this.z = list;
        this.A = function4;
        this.B = iVar;
        this.C = businessLine;
        this.D = z8;
        this.E = kVar;
        this.F = themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f29264a == aVar.f29264a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f29265c, aVar.f29265c) && Intrinsics.e(this.f29266d, aVar.f29266d) && Intrinsics.e(this.f29267e, aVar.f29267e) && Double.compare(this.f29268f, aVar.f29268f) == 0 && Intrinsics.e(this.f29269g, aVar.f29269g) && Intrinsics.e(this.f29270h, aVar.f29270h) && this.f29271i == aVar.f29271i && this.f29272j == aVar.f29272j && this.f29273k == aVar.f29273k && Intrinsics.e(this.f29274l, aVar.f29274l) && Intrinsics.e(this.f29275m, aVar.f29275m) && Intrinsics.e(this.n, aVar.n) && Intrinsics.e(this.o, aVar.o) && Intrinsics.e(this.p, aVar.p) && Intrinsics.e(this.q, aVar.q) && this.r.equals(aVar.r) && this.s == aVar.s && Intrinsics.e(this.t, aVar.t) && this.u == aVar.u && this.v == aVar.v && Intrinsics.e(this.w, aVar.w) && this.x == aVar.x && this.y == aVar.y && Intrinsics.e(this.z, aVar.z) && Intrinsics.e(this.A, aVar.A) && Intrinsics.e(this.B, aVar.B) && this.C == aVar.C && this.D == aVar.D && this.E.equals(aVar.E) && this.F == aVar.F;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f29264a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29265c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29266d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f29267e;
        int iB = w.b(a1.b(this.f29268f, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31, this.f29269g);
        Spanned spanned = this.f29270h;
        int iE = androidx.activity.a.e(this.o, androidx.activity.a.e(this.n, androidx.activity.a.e(this.f29275m, androidx.activity.a.e(this.f29274l, w.c(w.c(w.c((iB + (spanned == null ? 0 : spanned.hashCode())) * 31, 31, this.f29271i), 31, this.f29272j), 31, this.f29273k), 31), 31), 31), 31);
        String str5 = this.p;
        int iHashCode5 = (iE + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.q;
        int iB2 = l.b(this.s, w.b((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.r), 31);
        String str7 = this.t;
        int iC = w.c(w.c((iB2 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.u), 31, this.v);
        Integer num = this.w;
        int iC2 = w.c(androidx.activity.a.b(l.d(w.c(l.b(this.x, (iC + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.y), 31, this.z), 31, this.A), 31, true);
        i iVar = this.B;
        return this.F.hashCode() + ((this.E.hashCode() + w.c((this.C.hashCode() + ((iC2 + (iVar != null ? iVar.hashCode() : 0)) * 31)) * 31, 31, this.D)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("ActiveOrderUIState(isTrackable=", ", displayableAddress=", this.b, this.f29264a, ", restaurantCoverImageId=");
        androidx.compose.ui.unit.a.z(sbH, this.f29265c, ", title=", this.f29266d, ", subtitle=");
        sbH.append(this.f29267e);
        sbH.append(", totalAmount=");
        sbH.append(this.f29268f);
        sbH.append(", orderTime=");
        sbH.append(this.f29269g);
        sbH.append(", itemsSummary=");
        sbH.append((Object) this.f29270h);
        sbH.append(", isHelpDisabled=");
        sbH.append(this.f29271i);
        sbH.append(", isStructured=");
        sbH.append(this.f29272j);
        sbH.append(", isNoRush=");
        sbH.append(this.f29273k);
        sbH.append(", orderDetailClickAction=");
        sbH.append(this.f29274l);
        sbH.append(", orderDetailImpression=");
        sbH.append(this.f29275m);
        sbH.append(", trackOrderClickAction=");
        sbH.append(this.n);
        sbH.append(", helpClickAction=");
        sbH.append(this.o);
        sbH.append(", historyStatus=");
        sbH.append(this.p);
        androidx.compose.ui.unit.a.z(sbH, ", pudoAmount=", this.q, ", amount=", this.r);
        sbH.append(", type=");
        sbH.append(this.s);
        sbH.append(", orderStatusText=");
        sbH.append(this.t);
        sbH.append(", showOrderStatus=");
        sbH.append(this.u);
        sbH.append(", isOrderTrackable=");
        sbH.append(this.v);
        sbH.append(", orderStatusIcon=");
        sbH.append(this.w);
        sbH.append(", angledBackground=");
        sbH.append(this.x);
        sbH.append(", showTopSeparator=");
        sbH.append(this.y);
        sbH.append(", shipments=");
        sbH.append(this.z);
        sbH.append(", getShipmentStatus=");
        sbH.append(this.A);
        sbH.append(", shouldShowRxInfo=true, statusCardData=");
        sbH.append(this.B);
        sbH.append(", businessLine=");
        sbH.append(this.C);
        sbH.append(", isOrderTrackingCtaVisible=");
        sbH.append(this.D);
        sbH.append(", orderItemCardModel=");
        sbH.append(this.E);
        sbH.append(", themeType=");
        sbH.append(this.F);
        sbH.append(")");
        return sbH.toString();
    }
}
