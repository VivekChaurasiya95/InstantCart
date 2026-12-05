package in.swiggy.android.track.v4.data.trackactions;

import defpackage.w;
import in.swiggy.android.referral.y;
import in.swiggy.android.track.v4.service.a0;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66727a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f66729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f66730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f66732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f66733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.track.v4.viewmodels.c f66734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.track.v4.viewmodels.c f66735j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.track.v4.viewmodels.c f66736k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.track.v4.viewmodels.c f66737l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.orderdetails.viewmodel.account.c f66738m;

    public g(String str, String str2, String str3, y yVar, ArrayList arrayList, String str4, c cVar, a0 a0Var, in.swiggy.android.track.v4.viewmodels.c cVar2, in.swiggy.android.track.v4.viewmodels.c cVar3, in.swiggy.android.track.v4.viewmodels.c cVar4, in.swiggy.android.track.v4.viewmodels.c cVar5, in.swiggy.android.orderdetails.viewmodel.account.c cVar6) {
        androidx.compose.ui.unit.a.u(str, str2, str4);
        this.f66727a = str;
        this.b = str2;
        this.f66728c = str3;
        this.f66729d = yVar;
        this.f66730e = arrayList;
        this.f66731f = str4;
        this.f66732g = cVar;
        this.f66733h = a0Var;
        this.f66734i = cVar2;
        this.f66735j = cVar3;
        this.f66736k = cVar4;
        this.f66737l = cVar5;
        this.f66738m = cVar6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return Intrinsics.e(this.f66727a, gVar.f66727a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f66728c, gVar.f66728c) && Intrinsics.e(this.f66729d, gVar.f66729d) && this.f66730e.equals(gVar.f66730e) && Intrinsics.e(this.f66731f, gVar.f66731f) && Intrinsics.e(this.f66732g, gVar.f66732g) && this.f66733h == gVar.f66733h && this.f66734i == gVar.f66734i && this.f66735j == gVar.f66735j && this.f66736k == gVar.f66736k && this.f66737l == gVar.f66737l && this.f66738m == gVar.f66738m;
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(this.f66727a.hashCode() * 31, 31, this.b);
        String str = this.f66728c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Function0 function0 = this.f66729d;
        int iB2 = w.b(androidx.activity.a.c(this.f66730e, (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31, 31), 31, this.f66731f);
        c cVar = this.f66732g;
        return this.f66738m.hashCode() + ((this.f66737l.hashCode() + ((this.f66736k.hashCode() + ((this.f66735j.hashCode() + ((this.f66734i.hashCode() + ((this.f66733h.hashCode() + ((iB2 + (cVar != null ? cVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OrderDetailsBillingWidgetUIState(title=", this.f66727a, ", subTitle=", this.b, ", ctaText=");
        sbW.append(this.f66728c);
        sbW.append(", ctaAction=");
        sbW.append(this.f66729d);
        sbW.append(", allItems=");
        sbW.append(this.f66730e);
        sbW.append(", totalBill=");
        sbW.append(this.f66731f);
        sbW.append(", billingDetails=");
        sbW.append(this.f66732g);
        sbW.append(", onTotalBillClick=");
        sbW.append(this.f66733h);
        sbW.append(", onImpression=");
        sbW.append(this.f66734i);
        sbW.append(", onWidgetImpression=");
        sbW.append(this.f66735j);
        sbW.append(", onExpandClick=");
        sbW.append(this.f66736k);
        sbW.append(", onBillSectionImpression=");
        sbW.append(this.f66737l);
        sbW.append(", onBillToggleClick=");
        sbW.append(this.f66738m);
        sbW.append(")");
        return sbW.toString();
    }
}
