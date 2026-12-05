package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends c2 implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f72640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f72641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f72642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f72643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f72644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f72645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f72646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f72647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a0 f72648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f72649m;
    public final kotlinx.collections.immutable.b n;
    public final kotlinx.collections.immutable.b o;
    public final w p;
    public final String q;
    public final float r;
    public final String s;
    public final boolean t;
    public final Integer u;
    public final Integer v;
    public final in.swiggy.android.widget.griddishfirst.view.di.a w;
    public final in.swiggy.android.widget.griddishfirst.view.di.a x;
    public final String y;

    public j(String str, kotlinx.collections.immutable.b bVar, z zVar, m mVar, y yVar, o oVar, q qVar, n nVar, boolean z, a0 a0Var, kotlinx.collections.immutable.b bVar2, kotlinx.collections.immutable.b bVar3, kotlinx.collections.immutable.b bVar4, w wVar, String str2, float f2, String str3, boolean z2, Integer num, Integer num2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str.getClass();
        bVar.getClass();
        zVar.getClass();
        mVar.getClass();
        oVar.getClass();
        qVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        aVar2.getClass();
        this.f72639c = str;
        this.f72640d = bVar;
        this.f72641e = zVar;
        this.f72642f = mVar;
        this.f72643g = yVar;
        this.f72644h = oVar;
        this.f72645i = qVar;
        this.f72646j = nVar;
        this.f72647k = z;
        this.f72648l = a0Var;
        this.f72649m = bVar2;
        this.n = bVar3;
        this.o = bVar4;
        this.p = wVar;
        this.q = str2;
        this.r = f2;
        this.s = str3;
        this.t = z2;
        this.u = num;
        this.v = num2;
        this.w = aVar;
        this.x = aVar2;
        BusinessLine businessLine = BusinessLine.HOME;
        this.y = "grid-open-item-v4-price-first";
    }

    public static j n(j jVar, kotlinx.collections.immutable.b bVar, o oVar, q qVar, e2 e2Var, int i2) {
        String str = jVar.f72639c;
        kotlinx.collections.immutable.b bVar2 = (i2 & 2) != 0 ? jVar.f72640d : bVar;
        z zVar = jVar.f72641e;
        m mVar = jVar.f72642f;
        y yVar = jVar.f72643g;
        o oVar2 = (i2 & 32) != 0 ? jVar.f72644h : oVar;
        q qVar2 = (i2 & 64) != 0 ? jVar.f72645i : qVar;
        n nVar = jVar.f72646j;
        boolean z = jVar.f72647k;
        a0 a0Var = jVar.f72648l;
        kotlinx.collections.immutable.b bVar3 = jVar.f72649m;
        kotlinx.collections.immutable.b bVar4 = jVar.n;
        kotlinx.collections.immutable.b bVar5 = jVar.o;
        w wVar = jVar.p;
        String str2 = jVar.q;
        float f2 = jVar.r;
        String str3 = jVar.s;
        boolean z2 = jVar.t;
        Integer num = jVar.u;
        Integer num2 = jVar.v;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = jVar.w;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = (i2 & 4194304) != 0 ? jVar.x : e2Var;
        str.getClass();
        bVar2.getClass();
        zVar.getClass();
        mVar.getClass();
        yVar.getClass();
        oVar2.getClass();
        qVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new j(str, bVar2, zVar, mVar, yVar, oVar2, qVar2, nVar, z, a0Var, bVar3, bVar4, bVar5, wVar, str2, f2, str3, z2, num, num2, aVar, aVar2);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final int a() {
        return this.f72649m.size();
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 b(q qVar) {
        return n(this, null, null, qVar, null, 8388543);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 c(o oVar) {
        return n(this, null, oVar, null, null, 8388575);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 d(e2 e2Var) {
        return n(this, null, null, null, e2Var, 4194303);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final y e() {
        return this.f72643g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f72639c, jVar.f72639c) && Intrinsics.e(this.f72640d, jVar.f72640d) && Intrinsics.e(this.f72641e, jVar.f72641e) && Intrinsics.e(this.f72642f, jVar.f72642f) && Intrinsics.e(this.f72643g, jVar.f72643g) && Intrinsics.e(this.f72644h, jVar.f72644h) && Intrinsics.e(this.f72645i, jVar.f72645i) && Intrinsics.e(this.f72646j, jVar.f72646j) && this.f72647k == jVar.f72647k && Intrinsics.e(this.f72648l, jVar.f72648l) && Intrinsics.e(this.f72649m, jVar.f72649m) && Intrinsics.e(this.n, jVar.n) && Intrinsics.e(this.o, jVar.o) && Intrinsics.e(this.p, jVar.p) && Intrinsics.e(this.q, jVar.q) && Float.compare(this.r, jVar.r) == 0 && Intrinsics.e(this.s, jVar.s) && this.t == jVar.t && Intrinsics.e(this.u, jVar.u) && Intrinsics.e(this.v, jVar.v) && Intrinsics.e(this.w, jVar.w) && Intrinsics.e(this.x, jVar.x);
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final c2 f(in.swiggy.android.widget.grid.open.item.v4.compose.factory.b bVar) {
        kotlinx.collections.immutable.b<t> bVar2 = this.f72640d;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(bVar2, 10));
        boolean z = false;
        for (t tVar : bVar2) {
            t tVarP = in.swiggy.android.notificationkit.processors.b.P(tVar, bVar);
            if (tVarP != tVar) {
                z = true;
            }
            arrayList.add(tVarP);
        }
        return z ? n(this, org.slf4j.helpers.g.j0(arrayList), null, null, null, 8388605) : this;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final o g() {
        return this.f72644h;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final String getItemId() {
        return this.s;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0
    public final q h() {
        return this.f72645i;
    }

    public final int hashCode() {
        int iHashCode = (this.f72645i.hashCode() + ((this.f72644h.hashCode() + ((this.f72643g.hashCode() + ((this.f72642f.hashCode() + ((this.f72641e.hashCode() + ((this.f72640d.hashCode() + (this.f72639c.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        n nVar = this.f72646j;
        int iC = defpackage.w.c((iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31, 31, this.f72647k);
        a0 a0Var = this.f72648l;
        int iHashCode2 = (this.o.hashCode() + ((this.n.hashCode() + ((this.f72649m.hashCode() + ((iC + (a0Var == null ? 0 : a0Var.hashCode())) * 31)) * 31)) * 31)) * 31;
        w wVar = this.p;
        int iHashCode3 = (iHashCode2 + (wVar == null ? 0 : wVar.hashCode())) * 31;
        String str = this.q;
        int iC2 = a1.c(this.r, defpackage.w.c((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, false), 31);
        String str2 = this.s;
        int iC3 = defpackage.w.c((iC2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.t);
        Integer num = this.u;
        int iHashCode4 = (iC3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.v;
        return this.x.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.w, (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.y;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.x;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72639c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.w;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridOpenItemV4PriceFirstUiItem(id=");
        sb.append(this.f72639c);
        sb.append(", mediaItems=");
        sb.append(this.f72640d);
        sb.append(", productInfo=");
        sb.append(this.f72641e);
        sb.append(", availability=");
        sb.append(this.f72642f);
        sb.append(", pricing=");
        sb.append(this.f72643g);
        sb.append(", commerce=");
        sb.append(this.f72644h);
        sb.append(", favourite=");
        sb.append(this.f72645i);
        sb.append(", badge=");
        sb.append(this.f72646j);
        sb.append(", showAdBadge=");
        sb.append(this.f72647k);
        sb.append(", ratingSla=");
        sb.append(this.f72648l);
        sb.append(", quantityTags=");
        sb.append(this.f72649m);
        sb.append(", variationTags=");
        sb.append(this.n);
        sb.append(", offers=");
        sb.append(this.o);
        sb.append(", offerCallout=");
        sb.append(this.p);
        sb.append(", inventoryText=");
        sb.append(this.q);
        sb.append(", hasViewSimilar=false, largerAddButtonWidthThresholdDp=");
        sb.append(this.r);
        sb.append(", itemId=");
        androidx.compose.ui.unit.a.A(sb, this.s, ", isSwitchItem=", this.t, ", switchBorderColorArgb=");
        a1.A(sb, this.u, ", switchOfferPriceColorArgb=", this.v, ", widthDimension=");
        sb.append(this.w);
        sb.append(", heightDimension=");
        sb.append(this.x);
        sb.append(")");
        return sb.toString();
    }
}
