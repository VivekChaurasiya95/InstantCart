package in.swiggy.android.widget.grid.dish.first.compose.kit;

import in.swiggy.android.widget.compose.kit.l2;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l2 f72238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f72240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m0 f72241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f72242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f72243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f72244k;

    public n0(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.dls.imageloading.a aVar2, a aVar3, m0 m0Var) {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f72236c = str;
        this.f72237d = aVar;
        this.f72238e = l2.b;
        this.f72239f = aVar2;
        this.f72240g = aVar3;
        this.f72241h = m0Var;
        this.f72242i = "";
        this.f72243j = emptyList;
        this.f72244k = "GridDishFirstValueOfferUiItem";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f72236c, n0Var.f72236c) && Intrinsics.e(this.f72237d, n0Var.f72237d) && Intrinsics.e(this.f72238e, n0Var.f72238e) && Intrinsics.e(this.f72239f, n0Var.f72239f) && Intrinsics.e(this.f72240g, n0Var.f72240g) && Intrinsics.e(this.f72241h, n0Var.f72241h) && Intrinsics.e(this.f72242i, n0Var.f72242i) && Intrinsics.e(this.f72243j, n0Var.f72243j);
    }

    public final int hashCode() {
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f72237d, this.f72236c.hashCode() * 31, 31);
        this.f72238e.getClass();
        int i2 = (341920149 + iC) * 31;
        in.swiggy.android.dls.imageloading.a aVar = this.f72239f;
        return this.f72243j.hashCode() + defpackage.w.b((this.f72241h.hashCode() + ((this.f72240g.hashCode() + ((i2 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31)) * 31, 28629151, this.f72242i);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72244k;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72238e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72236c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72237d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridDishFirstValueOfferUiItem(id=", this.f72236c, ", widthDimension=", this.f72237d, ", heightDimension=");
        sbW.append(this.f72238e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f72239f);
        sbW.append(", data=");
        sbW.append(this.f72240g);
        sbW.append(", valueOffer=");
        sbW.append(this.f72241h);
        sbW.append(", contentDescription=");
        return com.swiggy.gandalf.widgets.v2.h.q(sbW, this.f72242i, ", menuTag=null, menuOverlayTag=null, imageOfferOverlay=null, imageBadge=null, metaTags=", this.f72243j, ")");
    }
}
