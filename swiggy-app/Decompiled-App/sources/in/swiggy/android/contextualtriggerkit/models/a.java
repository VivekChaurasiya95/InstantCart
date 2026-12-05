package in.swiggy.android.contextualtriggerkit.models;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39062a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f39064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f39065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f39066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f39067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f39069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f39070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f39071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f39072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f39073m;
    public final long n;
    public final long o;
    public final String p;
    public final String q;
    public final CardThemeColor r;
    public final boolean s;
    public final String t;
    public final String u;
    public final TriggerReason v;
    public final boolean w;
    public final boolean x;

    public a(String str, String str2, String str3, TextColor textColor, TextColor textColor2, TextColor textColor3, p pVar, String str4, String str5, boolean z, String str6, String str7, String str8, long j2, long j3, String str9, String str10, CardThemeColor cardThemeColor, boolean z2, String str11, String str12, TriggerReason triggerReason, boolean z3, boolean z4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        str4.getClass();
        str5.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        cardThemeColor.getClass();
        triggerReason.getClass();
        this.f39062a = str;
        this.b = str2;
        this.f39063c = str3;
        this.f39064d = textColor;
        this.f39065e = textColor2;
        this.f39066f = textColor3;
        this.f39067g = pVar;
        this.f39068h = str4;
        this.f39069i = str5;
        this.f39070j = z;
        this.f39071k = str6;
        this.f39072l = str7;
        this.f39073m = str8;
        this.n = j2;
        this.o = j3;
        this.p = str9;
        this.q = str10;
        this.r = cardThemeColor;
        this.s = z2;
        this.t = str11;
        this.u = str12;
        this.v = triggerReason;
        this.w = z3;
        this.x = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f39062a, aVar.f39062a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f39063c, aVar.f39063c) && this.f39064d == aVar.f39064d && this.f39065e == aVar.f39065e && this.f39066f == aVar.f39066f && this.f39067g.equals(aVar.f39067g) && Intrinsics.e(this.f39068h, aVar.f39068h) && Intrinsics.e(this.f39069i, aVar.f39069i) && this.f39070j == aVar.f39070j && this.f39071k.equals(aVar.f39071k) && Intrinsics.e(this.f39072l, aVar.f39072l) && Intrinsics.e(this.f39073m, aVar.f39073m) && this.n == aVar.n && this.o == aVar.o && Intrinsics.e(this.p, aVar.p) && this.q.equals(aVar.q) && this.r == aVar.r && this.s == aVar.s && Intrinsics.e(this.t, aVar.t) && Intrinsics.e(this.u, aVar.u) && this.v == aVar.v && this.w == aVar.w && this.x == aVar.x;
    }

    public final int hashCode() {
        int iC = w.c((this.r.hashCode() + w.b(w.b(l.c(l.c(w.b(w.b(w.b(w.c(w.b(w.b((this.f39067g.hashCode() + x0.c(this.f39066f, x0.c(this.f39065e, x0.c(this.f39064d, w.b(w.b(this.f39062a.hashCode() * 31, 31, this.b), 31, this.f39063c), 31), 31), 31)) * 31, 31, this.f39068h), 31, this.f39069i), 31, this.f39070j), 31, this.f39071k), 31, this.f39072l), 31, this.f39073m), 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31, 31, this.s);
        String str = this.t;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.u;
        return Boolean.hashCode(this.x) + w.c((this.v.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31, this.w);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ContextualTriggerData(name=", this.f39062a, ", title=", this.b, ", subtitle=");
        o6.y(sbW, this.f39063c, ", primaryColor=", this.f39064d, ", secondaryColor=");
        x0.B(sbW, this.f39065e, ", collapsedTitleColor=", this.f39066f, ", borderColor=");
        sbW.append(this.f39067g);
        sbW.append(", crossTintColor=");
        sbW.append(this.f39068h);
        sbW.append(", logoUrl=");
        androidx.compose.ui.unit.a.A(sbW, this.f39069i, ", isLottie=", this.f39070j, ", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, this.f39071k, ", id=", this.f39072l, ", requestId=");
        k.r(this.n, this.f39073m, ", timeToTrigger=", sbW);
        l.C(this.o, ", showTime=", ", secondaryColorString=", sbW);
        androidx.compose.ui.unit.a.z(sbW, this.p, ", accessibilityText=", this.q, ", fillColor=");
        sbW.append(this.r);
        sbW.append(", showCloseButton=");
        sbW.append(this.s);
        sbW.append(", deeplinkType=");
        androidx.compose.ui.unit.a.z(sbW, this.t, ", deeplinkData=", this.u, ", triggerReason=");
        sbW.append(this.v);
        sbW.append(", isSpecialEmptyBackgroundCase=");
        sbW.append(this.w);
        sbW.append(", hideCrossIcon=");
        return w.q(sbW, this.x, ")");
    }
}
