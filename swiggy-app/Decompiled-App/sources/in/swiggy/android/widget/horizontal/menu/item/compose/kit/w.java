package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends c2 {
    public final String A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HorizontalMenuItemDietaryClassification f73233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f73236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f73237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f73238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f73239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f73240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f73241m;
    public final m n;
    public final String o;
    public final boolean p;
    public final String q;
    public final boolean r;
    public final String s;
    public final boolean t;
    public final e0 u;
    public final e0 v;
    public final String w;
    public final androidx.navigation.internal.f x;
    public final e2 y;
    public final l2 z;

    public w(String str, String str2, HorizontalMenuItemDietaryClassification horizontalMenuItemDietaryClassification, String str3, String str4, h hVar, s sVar, ArrayList arrayList, j jVar, ArrayList arrayList2, g gVar, m mVar, String str5, boolean z, String str6, boolean z2, String str7, boolean z3, e0 e0Var, e0 e0Var2, String str8, androidx.navigation.internal.f fVar) {
        horizontalMenuItemDietaryClassification.getClass();
        str8.getClass();
        this.f73231c = str;
        this.f73232d = str2;
        this.f73233e = horizontalMenuItemDietaryClassification;
        this.f73234f = str3;
        this.f73235g = str4;
        this.f73236h = hVar;
        this.f73237i = sVar;
        this.f73238j = arrayList;
        this.f73239k = jVar;
        this.f73240l = arrayList2;
        this.f73241m = gVar;
        this.n = mVar;
        this.o = str5;
        this.p = z;
        this.q = str6;
        this.r = z2;
        this.s = str7;
        this.t = z3;
        this.u = e0Var;
        this.v = e0Var2;
        this.w = str8;
        this.x = fVar;
        this.y = new e2(312.0f);
        this.z = l2.b;
        this.A = "horizontal_menu_item_v1";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f73231c, wVar.f73231c) && Intrinsics.e(this.f73232d, wVar.f73232d) && this.f73233e == wVar.f73233e && Intrinsics.e(this.f73234f, wVar.f73234f) && Intrinsics.e(this.f73235g, wVar.f73235g) && Intrinsics.e(this.f73236h, wVar.f73236h) && Intrinsics.e(this.f73237i, wVar.f73237i) && Intrinsics.e(this.f73238j, wVar.f73238j) && Intrinsics.e(this.f73239k, wVar.f73239k) && Intrinsics.e(this.f73240l, wVar.f73240l) && Intrinsics.e(this.f73241m, wVar.f73241m) && Intrinsics.e(this.n, wVar.n) && Intrinsics.e(this.o, wVar.o) && this.p == wVar.p && Intrinsics.e(this.q, wVar.q) && this.r == wVar.r && Intrinsics.e(this.s, wVar.s) && this.t == wVar.t && Intrinsics.e(this.u, wVar.u) && Intrinsics.e(this.v, wVar.v) && Intrinsics.e(this.w, wVar.w) && Intrinsics.e(this.x, wVar.x);
    }

    public final int hashCode() {
        int iB = defpackage.w.b((this.f73233e.hashCode() + defpackage.w.b(this.f73231c.hashCode() * 31, 31, this.f73232d)) * 31, 31, this.f73234f);
        String str = this.f73235g;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        h hVar = this.f73236h;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        s sVar = this.f73237i;
        int iC = androidx.activity.a.c(this.f73238j, (iHashCode2 + (sVar == null ? 0 : sVar.hashCode())) * 31, 31);
        j jVar = this.f73239k;
        int iC2 = androidx.activity.a.c(this.f73240l, (iC + (jVar == null ? 0 : jVar.hashCode())) * 31, 31);
        g gVar = this.f73241m;
        int iHashCode3 = (iC2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        m mVar = this.n;
        int iHashCode4 = (iHashCode3 + (mVar == null ? 0 : mVar.hashCode())) * 31;
        String str2 = this.o;
        int iC3 = defpackage.w.c((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.p);
        String str3 = this.q;
        int iC4 = defpackage.w.c((iC3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.r);
        String str4 = this.s;
        return this.x.hashCode() + defpackage.w.b(com.swiggy.gandalf.widgets.v2.h.e(this.v, com.swiggy.gandalf.widgets.v2.h.e(this.u, defpackage.w.c((iC4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.t), 31), 31), 31, this.w);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.A;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.z;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f73231c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.y;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("HorizontalMenuItemUiItem(id=", this.f73231c, ", name=", this.f73232d, ", dietaryClassification=");
        sbW.append(this.f73233e);
        sbW.append(", price=");
        sbW.append(this.f73234f);
        sbW.append(", struckThroughPrice=");
        sbW.append(this.f73235g);
        sbW.append(", image=");
        sbW.append(this.f73236h);
        sbW.append(", rating=");
        sbW.append(this.f73237i);
        sbW.append(", menuTags=");
        sbW.append(this.f73238j);
        sbW.append(", itemOffer=");
        sbW.append(this.f73239k);
        sbW.append(", metaTags=");
        sbW.append(this.f73240l);
        sbW.append(", imageBadge=");
        sbW.append(this.f73241m);
        sbW.append(", priceComparison=");
        sbW.append(this.n);
        sbW.append(", infoLabel=");
        androidx.compose.ui.unit.a.A(sbW, this.o, ", isAvailable=", this.p, ", unavailableMessage=");
        androidx.compose.ui.unit.a.A(sbW, this.q, ", isCustomisable=", this.r, ", customisationLabel=");
        androidx.compose.ui.unit.a.A(sbW, this.s, ", considerTagsForHeight=", this.t, ", quantity=");
        sbW.append(this.u);
        sbW.append(", isActive=");
        sbW.append(this.v);
        sbW.append(", accessibilityLabel=");
        sbW.append(this.w);
        sbW.append(", onRenderedVisibility=");
        sbW.append(this.x);
        sbW.append(")");
        return sbW.toString();
    }
}
