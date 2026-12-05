package in.swiggy.dls.common_component_kit.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79623a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f79625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f79627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CardThemeColor f79628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f79629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f79630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f79632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f79633l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f79634m;
    public final int n;
    public boolean o;
    public boolean p;

    public e(String str, TextColor textColor, String str2, TextColor textColor2, String str3, TextColor textColor3, CardThemeColor cardThemeColor, v vVar, o oVar, String str4, f fVar, f fVar2, int i2, int i3) {
        str.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        cardThemeColor.getClass();
        str4.getClass();
        this.f79623a = str;
        this.b = textColor;
        this.f79624c = str2;
        this.f79625d = textColor2;
        this.f79626e = str3;
        this.f79627f = textColor3;
        this.f79628g = cardThemeColor;
        this.f79629h = vVar;
        this.f79630i = oVar;
        this.f79631j = str4;
        this.f79632k = fVar;
        this.f79633l = fVar2;
        this.f79634m = i2;
        this.n = i3;
        this.o = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f79623a, eVar.f79623a) && this.b == eVar.b && Intrinsics.e(this.f79624c, eVar.f79624c) && this.f79625d == eVar.f79625d && Intrinsics.e(this.f79626e, eVar.f79626e) && this.f79627f == eVar.f79627f && this.f79628g == eVar.f79628g && this.f79629h.equals(eVar.f79629h) && this.f79630i.equals(eVar.f79630i) && Intrinsics.e(this.f79631j, eVar.f79631j) && this.f79632k.equals(eVar.f79632k) && this.f79633l.equals(eVar.f79633l) && this.f79634m == eVar.f79634m && this.n == eVar.n;
    }

    public final int hashCode() {
        int iC = x0.c(this.b, this.f79623a.hashCode() * 31, 31);
        String str = this.f79624c;
        int iC2 = x0.c(this.f79625d, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f79626e;
        return Integer.hashCode(this.n) + androidx.camera.camera2.internal.l.b(this.f79634m, (this.f79633l.hashCode() + ((this.f79632k.hashCode() + w.b((this.f79630i.hashCode() + ((this.f79629h.hashCode() + ((this.f79628g.hashCode() + x0.c(this.f79627f, (iC2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31)) * 31)) * 31)) * 31, 31, this.f79631j)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("DealOfferDetailsListItemDataModel(offerId=", this.f79623a, ", offerTextColor=", this.b, ", inventoryText=");
        o6.y(sbS, this.f79624c, ", inventoryTextColor=", this.f79625d, ", adjoiningSubtext=");
        o6.y(sbS, this.f79626e, ", adjoiningSubtextTextColor=", this.f79627f, ", backgroundColor=");
        sbS.append(this.f79628g);
        sbS.append(", viewMenu=");
        sbS.append(this.f79629h);
        sbS.append(", reminderNote=");
        sbS.append(this.f79630i);
        sbS.append(", dealCategory=");
        sbS.append(this.f79631j);
        sbS.append(", thingsToRemember=");
        sbS.append(this.f79632k);
        sbS.append(", tnc=");
        sbS.append(this.f79633l);
        sbS.append(", minCoverCount=");
        return androidx.compose.ui.unit.a.h(this.f79634m, this.n, ", maxCoverCount=", ")", sbS);
    }
}
