package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f73430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HorizontalRxDishRevampedToingItemDietaryClassification f73431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f73433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f73435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HorizontalRxDishRevampedToingItemOfferKind f73436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f73437m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final e0 q;
    public final String r;
    public final l2 s;
    public final l2 t;
    public final String u;

    public h(String str, String str2, String str3, f fVar, HorizontalRxDishRevampedToingItemDietaryClassification horizontalRxDishRevampedToingItemDietaryClassification, String str4, String str5, String str6, String str7, HorizontalRxDishRevampedToingItemOfferKind horizontalRxDishRevampedToingItemOfferKind, g gVar, boolean z, String str8, boolean z2, e0 e0Var) {
        horizontalRxDishRevampedToingItemDietaryClassification.getClass();
        horizontalRxDishRevampedToingItemOfferKind.getClass();
        this.f73427c = str;
        this.f73428d = str2;
        this.f73429e = str3;
        this.f73430f = fVar;
        this.f73431g = horizontalRxDishRevampedToingItemDietaryClassification;
        this.f73432h = str4;
        this.f73433i = str5;
        this.f73434j = str6;
        this.f73435k = str7;
        this.f73436l = horizontalRxDishRevampedToingItemOfferKind;
        this.f73437m = gVar;
        this.n = z;
        this.o = str8;
        this.p = z2;
        this.q = e0Var;
        this.r = "";
        l2 l2Var = l2.b;
        this.s = l2Var;
        this.t = l2Var;
        this.u = "horizontal_rx_dish_revamped_toing_item_v1";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f73427c, hVar.f73427c) && Intrinsics.e(this.f73428d, hVar.f73428d) && Intrinsics.e(this.f73429e, hVar.f73429e) && Intrinsics.e(this.f73430f, hVar.f73430f) && this.f73431g == hVar.f73431g && Intrinsics.e(this.f73432h, hVar.f73432h) && Intrinsics.e(this.f73433i, hVar.f73433i) && Intrinsics.e(this.f73434j, hVar.f73434j) && Intrinsics.e(this.f73435k, hVar.f73435k) && this.f73436l == hVar.f73436l && Intrinsics.e(this.f73437m, hVar.f73437m) && this.n == hVar.n && Intrinsics.e(this.o, hVar.o) && this.p == hVar.p && Intrinsics.e(this.q, hVar.q) && Intrinsics.e(this.r, hVar.r);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f73427c.hashCode() * 31, 31, this.f73428d), 31, this.f73429e);
        f fVar = this.f73430f;
        int iB2 = w.b((this.f73431g.hashCode() + ((iB + (fVar == null ? 0 : fVar.hashCode())) * 31)) * 31, 31, this.f73432h);
        String str = this.f73433i;
        int iHashCode = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73434j;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f73435k;
        int iHashCode3 = (this.f73436l.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        g gVar = this.f73437m;
        int iC = w.c((iHashCode3 + (gVar == null ? 0 : gVar.f73426a.hashCode())) * 31, 31, this.n);
        String str4 = this.o;
        return this.r.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.q, w.c((iC + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.p), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.u;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.t;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f73427c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.s;
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalRxDishRevampedToingItemUiItem(id=", this.f73427c, ", dishId=", this.f73428d, ", name=");
        sbW.append(this.f73429e);
        sbW.append(", image=");
        sbW.append(this.f73430f);
        sbW.append(", dietaryClassification=");
        sbW.append(this.f73431g);
        sbW.append(", price=");
        sbW.append(this.f73432h);
        sbW.append(", struckThroughPrice=");
        androidx.compose.ui.unit.a.z(sbW, this.f73433i, ", offerHeader=", this.f73434j, ", offerSubHeader=");
        sbW.append(this.f73435k);
        sbW.append(", offerKind=");
        sbW.append(this.f73436l);
        sbW.append(", overlay=");
        sbW.append(this.f73437m);
        sbW.append(", isAvailable=");
        sbW.append(this.n);
        sbW.append(", unavailableMessage=");
        androidx.compose.ui.unit.a.A(sbW, this.o, ", isCustomisable=", this.p, ", quantity=");
        sbW.append(this.q);
        sbW.append(", accessibilityLabel=");
        sbW.append(this.r);
        sbW.append(")");
        return sbW.toString();
    }
}
