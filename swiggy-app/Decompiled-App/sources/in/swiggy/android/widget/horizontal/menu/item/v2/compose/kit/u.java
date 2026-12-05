package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HorizontalMenuItemV2DietaryClassification f73356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f73359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f73360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f73361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f73362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f73363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f73364m;
    public final f n;
    public final e0 o;
    public final boolean p;
    public final String q;
    public final boolean r;
    public final String s;
    public final boolean t;
    public final e0 u;
    public final String v;
    public final androidx.navigation.internal.f w;
    public final e2 x;
    public final l2 y;
    public final String z;

    public u(String str, String str2, HorizontalMenuItemV2DietaryClassification horizontalMenuItemV2DietaryClassification, String str3, String str4, h hVar, q qVar, ArrayList arrayList, j jVar, ArrayList arrayList2, g gVar, f fVar, e0 e0Var, boolean z, String str5, boolean z2, String str6, boolean z3, e0 e0Var2, String str7, androidx.navigation.internal.f fVar2) {
        horizontalMenuItemV2DietaryClassification.getClass();
        str7.getClass();
        this.f73354c = str;
        this.f73355d = str2;
        this.f73356e = horizontalMenuItemV2DietaryClassification;
        this.f73357f = str3;
        this.f73358g = str4;
        this.f73359h = hVar;
        this.f73360i = qVar;
        this.f73361j = arrayList;
        this.f73362k = jVar;
        this.f73363l = arrayList2;
        this.f73364m = gVar;
        this.n = fVar;
        this.o = e0Var;
        this.p = z;
        this.q = str5;
        this.r = z2;
        this.s = str6;
        this.t = z3;
        this.u = e0Var2;
        this.v = str7;
        this.w = fVar2;
        this.x = new e2(312.0f);
        this.y = l2.b;
        this.z = "horizontal_menu_item_v2";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f73354c, uVar.f73354c) && Intrinsics.e(this.f73355d, uVar.f73355d) && this.f73356e == uVar.f73356e && Intrinsics.e(this.f73357f, uVar.f73357f) && Intrinsics.e(this.f73358g, uVar.f73358g) && Intrinsics.e(this.f73359h, uVar.f73359h) && Intrinsics.e(this.f73360i, uVar.f73360i) && Intrinsics.e(this.f73361j, uVar.f73361j) && Intrinsics.e(this.f73362k, uVar.f73362k) && Intrinsics.e(this.f73363l, uVar.f73363l) && Intrinsics.e(this.f73364m, uVar.f73364m) && Intrinsics.e(this.n, uVar.n) && Intrinsics.e(this.o, uVar.o) && this.p == uVar.p && Intrinsics.e(this.q, uVar.q) && this.r == uVar.r && Intrinsics.e(this.s, uVar.s) && this.t == uVar.t && Intrinsics.e(this.u, uVar.u) && Intrinsics.e(this.v, uVar.v) && Intrinsics.e(this.w, uVar.w);
    }

    public final int hashCode() {
        int iB = w.b((this.f73356e.hashCode() + w.b(this.f73354c.hashCode() * 31, 31, this.f73355d)) * 31, 31, this.f73357f);
        String str = this.f73358g;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        h hVar = this.f73359h;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        q qVar = this.f73360i;
        int iC = androidx.activity.a.c(this.f73361j, (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31, 31);
        j jVar = this.f73362k;
        int iC2 = androidx.activity.a.c(this.f73363l, (iC + (jVar == null ? 0 : jVar.hashCode())) * 31, 31);
        g gVar = this.f73364m;
        int iHashCode3 = (iC2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        f fVar = this.n;
        int iC3 = w.c(com.swiggy.gandalf.widgets.v2.h.e(this.o, (iHashCode3 + (fVar == null ? 0 : fVar.hashCode())) * 31, 31), 31, this.p);
        String str2 = this.q;
        int iC4 = w.c((iC3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.r);
        String str3 = this.s;
        return this.w.hashCode() + w.b(com.swiggy.gandalf.widgets.v2.h.e(this.u, w.c((iC4 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.t), 31), 31, this.v);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.z;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.y;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f73354c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.x;
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalMenuItemV2UiItem(id=", this.f73354c, ", name=", this.f73355d, ", dietaryClassification=");
        sbW.append(this.f73356e);
        sbW.append(", price=");
        sbW.append(this.f73357f);
        sbW.append(", struckThroughPrice=");
        sbW.append(this.f73358g);
        sbW.append(", image=");
        sbW.append(this.f73359h);
        sbW.append(", rating=");
        sbW.append(this.f73360i);
        sbW.append(", menuTags=");
        sbW.append(this.f73361j);
        sbW.append(", itemOffer=");
        sbW.append(this.f73362k);
        sbW.append(", metaTags=");
        sbW.append(this.f73363l);
        sbW.append(", imageBadge=");
        sbW.append(this.f73364m);
        sbW.append(", extraOffer=");
        sbW.append(this.n);
        sbW.append(", isExtraOfferUnlocked=");
        sbW.append(this.o);
        sbW.append(", isAvailable=");
        sbW.append(this.p);
        sbW.append(", unavailableMessage=");
        androidx.compose.ui.unit.a.A(sbW, this.q, ", isCustomisable=", this.r, ", customisationLabel=");
        androidx.compose.ui.unit.a.A(sbW, this.s, ", considerTagsForHeight=", this.t, ", quantity=");
        sbW.append(this.u);
        sbW.append(", accessibilityLabel=");
        sbW.append(this.v);
        sbW.append(", onRenderedVisibility=");
        sbW.append(this.w);
        sbW.append(")");
        return sbW.toString();
    }
}
