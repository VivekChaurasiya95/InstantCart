package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c2 implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f72651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f72652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f72653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f72654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f72655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f72656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f72657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f72658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a0 f72659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f72660m;
    public final kotlinx.collections.immutable.b n;
    public final kotlinx.collections.immutable.b o;
    public final p p;
    public final String q;
    public final String r;
    public final boolean s;
    public final Integer t;
    public final Integer u;
    public final in.swiggy.android.widget.griddishfirst.view.di.a v;
    public final in.swiggy.android.widget.griddishfirst.view.di.a w;
    public final String x;

    public k(String str, t tVar, z zVar, m mVar, y yVar, o oVar, q qVar, n nVar, boolean z, a0 a0Var, l lVar, kotlinx.collections.immutable.b bVar, kotlinx.collections.immutable.b bVar2, p pVar, String str2, String str3, boolean z2, Integer num, Integer num2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        bVar.getClass();
        bVar2.getClass();
        aVar2.getClass();
        this.f72650c = str;
        this.f72651d = tVar;
        this.f72652e = zVar;
        this.f72653f = mVar;
        this.f72654g = yVar;
        this.f72655h = oVar;
        this.f72656i = qVar;
        this.f72657j = nVar;
        this.f72658k = z;
        this.f72659l = a0Var;
        this.f72660m = lVar;
        this.n = bVar;
        this.o = bVar2;
        this.p = pVar;
        this.q = str2;
        this.r = str3;
        this.s = z2;
        this.t = num;
        this.u = num2;
        this.v = aVar;
        this.w = aVar2;
        BusinessLine businessLine = BusinessLine.HOME;
        this.x = "grid-open-item-v4";
    }

    public static k n(k kVar, t tVar, o oVar, q qVar, e2 e2Var, int i2) {
        String str = kVar.f72650c;
        t tVar2 = (i2 & 2) != 0 ? kVar.f72651d : tVar;
        z zVar = kVar.f72652e;
        m mVar = kVar.f72653f;
        y yVar = kVar.f72654g;
        o oVar2 = (i2 & 32) != 0 ? kVar.f72655h : oVar;
        q qVar2 = (i2 & 64) != 0 ? kVar.f72656i : qVar;
        n nVar = kVar.f72657j;
        boolean z = kVar.f72658k;
        a0 a0Var = kVar.f72659l;
        l lVar = kVar.f72660m;
        kotlinx.collections.immutable.b bVar = kVar.n;
        kotlinx.collections.immutable.b bVar2 = kVar.o;
        p pVar = kVar.p;
        String str2 = kVar.q;
        String str3 = kVar.r;
        boolean z2 = kVar.s;
        Integer num = kVar.t;
        Integer num2 = kVar.u;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = kVar.v;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = (i2 & 2097152) != 0 ? kVar.w : e2Var;
        str.getClass();
        tVar2.getClass();
        zVar.getClass();
        mVar.getClass();
        yVar.getClass();
        oVar2.getClass();
        qVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new k(str, tVar2, zVar, mVar, yVar, oVar2, qVar2, nVar, z, a0Var, lVar, bVar, bVar2, pVar, str2, str3, z2, num, num2, aVar, aVar2);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final int a() {
        return this.n.size();
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 b(q qVar) {
        return n(this, null, null, qVar, null, 4194239);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 c(o oVar) {
        return n(this, null, oVar, null, null, 4194271);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 d(e2 e2Var) {
        return n(this, null, null, null, e2Var, 2097151);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final y e() {
        return this.f72654g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f72650c, kVar.f72650c) && Intrinsics.e(this.f72651d, kVar.f72651d) && Intrinsics.e(this.f72652e, kVar.f72652e) && Intrinsics.e(this.f72653f, kVar.f72653f) && Intrinsics.e(this.f72654g, kVar.f72654g) && Intrinsics.e(this.f72655h, kVar.f72655h) && Intrinsics.e(this.f72656i, kVar.f72656i) && Intrinsics.e(this.f72657j, kVar.f72657j) && this.f72658k == kVar.f72658k && Intrinsics.e(this.f72659l, kVar.f72659l) && Intrinsics.e(this.f72660m, kVar.f72660m) && Intrinsics.e(this.n, kVar.n) && Intrinsics.e(this.o, kVar.o) && Intrinsics.e(this.p, kVar.p) && Intrinsics.e(this.q, kVar.q) && Intrinsics.e(this.r, kVar.r) && this.s == kVar.s && Intrinsics.e(this.t, kVar.t) && Intrinsics.e(this.u, kVar.u) && Intrinsics.e(this.v, kVar.v) && Intrinsics.e(this.w, kVar.w);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 f(in.swiggy.android.widget.grid.open.item.v4.compose.factory.b bVar) {
        t tVar = this.f72651d;
        t tVarP = in.swiggy.android.notificationkit.processors.b.P(tVar, bVar);
        return tVarP == tVar ? this : n(this, tVarP, null, null, null, 4194301);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final o g() {
        return this.f72655h;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final String getItemId() {
        return this.r;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final q h() {
        return this.f72656i;
    }

    public final int hashCode() {
        int iHashCode = (this.f72656i.hashCode() + ((this.f72655h.hashCode() + ((this.f72654g.hashCode() + ((this.f72653f.hashCode() + ((this.f72652e.hashCode() + ((this.f72651d.hashCode() + (this.f72650c.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        n nVar = this.f72657j;
        int iC = defpackage.w.c((iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31, 31, this.f72658k);
        a0 a0Var = this.f72659l;
        int iHashCode2 = (iC + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        l lVar = this.f72660m;
        int iHashCode3 = (this.o.hashCode() + ((this.n.hashCode() + ((iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31)) * 31)) * 31;
        p pVar = this.p;
        int iHashCode4 = (iHashCode3 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        String str = this.q;
        int iC2 = defpackage.w.c((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31, 31, false);
        String str2 = this.r;
        int iC3 = defpackage.w.c((iC2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.s);
        Integer num = this.t;
        int iHashCode5 = (iC3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.u;
        return this.w.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.v, (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.x;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.w;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72650c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.v;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridOpenItemV4UiItem(id=");
        sb.append(this.f72650c);
        sb.append(", media=");
        sb.append(this.f72651d);
        sb.append(", productInfo=");
        sb.append(this.f72652e);
        sb.append(", availability=");
        sb.append(this.f72653f);
        sb.append(", pricing=");
        sb.append(this.f72654g);
        sb.append(", commerce=");
        sb.append(this.f72655h);
        sb.append(", favourite=");
        sb.append(this.f72656i);
        sb.append(", badge=");
        sb.append(this.f72657j);
        sb.append(", showAdBadge=");
        sb.append(this.f72658k);
        sb.append(", ratingSla=");
        sb.append(this.f72659l);
        sb.append(", attribute=");
        sb.append(this.f72660m);
        sb.append(", variantTags=");
        sb.append(this.n);
        sb.append(", offers=");
        sb.append(this.o);
        sb.append(", emi=");
        sb.append(this.p);
        sb.append(", inventoryText=");
        androidx.compose.ui.unit.a.z(sb, this.q, ", hasViewSimilar=false, itemId=", this.r, ", isSwitchItem=");
        sb.append(this.s);
        sb.append(", switchBorderColorArgb=");
        sb.append(this.t);
        sb.append(", switchOfferPriceColorArgb=");
        sb.append(this.u);
        sb.append(", widthDimension=");
        sb.append(this.v);
        sb.append(", heightDimension=");
        sb.append(this.w);
        sb.append(")");
        return sb.toString();
    }
}
