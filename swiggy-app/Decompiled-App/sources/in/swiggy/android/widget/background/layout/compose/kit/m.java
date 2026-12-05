package in.swiggy.android.widget.background.layout.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f69039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f69040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f69041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BackgroundLayoutLoadingState f69042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f69043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f69044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BackgroundLayoutChildAlignment f69045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f69046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f69047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f69048m;
    public final in.swiggy.android.widget.griddishfirst.view.di.a n;

    public m(String str, kotlinx.collections.immutable.b bVar, g gVar, String str2, BackgroundLayoutLoadingState backgroundLayoutLoadingState, l lVar, k kVar, BackgroundLayoutChildAlignment backgroundLayoutChildAlignment, boolean z, boolean z2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        bVar.getClass();
        backgroundLayoutLoadingState.getClass();
        backgroundLayoutChildAlignment.getClass();
        aVar2.getClass();
        this.f69038c = str;
        this.f69039d = bVar;
        this.f69040e = gVar;
        this.f69041f = str2;
        this.f69042g = backgroundLayoutLoadingState;
        this.f69043h = lVar;
        this.f69044i = kVar;
        this.f69045j = backgroundLayoutChildAlignment;
        this.f69046k = z;
        this.f69047l = z2;
        this.f69048m = aVar;
        this.n = aVar2;
    }

    public static m n(m mVar, kotlinx.collections.immutable.b bVar, e eVar, BackgroundLayoutLoadingState backgroundLayoutLoadingState, int i2) {
        String str = mVar.f69038c;
        if ((i2 & 2) != 0) {
            bVar = mVar.f69039d;
        }
        kotlinx.collections.immutable.b bVar2 = bVar;
        g gVar = eVar;
        if ((i2 & 4) != 0) {
            gVar = mVar.f69040e;
        }
        g gVar2 = gVar;
        String str2 = mVar.f69041f;
        BackgroundLayoutLoadingState backgroundLayoutLoadingState2 = (i2 & 16) != 0 ? mVar.f69042g : backgroundLayoutLoadingState;
        l lVar = mVar.f69043h;
        k kVar = mVar.f69044i;
        BackgroundLayoutChildAlignment backgroundLayoutChildAlignment = mVar.f69045j;
        boolean z = mVar.f69046k;
        boolean z2 = mVar.f69047l;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = mVar.f69048m;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = mVar.n;
        str.getClass();
        bVar2.getClass();
        gVar2.getClass();
        backgroundLayoutLoadingState2.getClass();
        lVar.getClass();
        kVar.getClass();
        backgroundLayoutChildAlignment.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new m(str, bVar2, gVar2, str2, backgroundLayoutLoadingState2, lVar, kVar, backgroundLayoutChildAlignment, z, z2, aVar, aVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f69038c, mVar.f69038c) && Intrinsics.e(this.f69039d, mVar.f69039d) && Intrinsics.e(this.f69040e, mVar.f69040e) && Intrinsics.e(this.f69041f, mVar.f69041f) && this.f69042g == mVar.f69042g && Intrinsics.e(this.f69043h, mVar.f69043h) && Intrinsics.e(this.f69044i, mVar.f69044i) && this.f69045j == mVar.f69045j && this.f69046k == mVar.f69046k && this.f69047l == mVar.f69047l && Intrinsics.e(this.f69048m, mVar.f69048m) && Intrinsics.e(this.n, mVar.n);
    }

    public final int hashCode() {
        int iHashCode = (this.f69040e.hashCode() + ((this.f69039d.hashCode() + (this.f69038c.hashCode() * 31)) * 31)) * 31;
        String str = this.f69041f;
        return this.n.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f69048m, w.c(w.c((this.f69045j.hashCode() + ((this.f69044i.hashCode() + ((this.f69043h.hashCode() + ((this.f69042g.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f69046k), 31, this.f69047l), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f69038c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f69048m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundLayoutUiItem(id=");
        sb.append(this.f69038c);
        sb.append(", children=");
        sb.append(this.f69039d);
        sb.append(", background=");
        sb.append(this.f69040e);
        sb.append(", fallbackColorHex=");
        sb.append(this.f69041f);
        sb.append(", loadingState=");
        sb.append(this.f69042g);
        sb.append(", margin=");
        sb.append(this.f69043h);
        sb.append(", cornerRadii=");
        sb.append(this.f69044i);
        sb.append(", childAlignment=");
        sb.append(this.f69045j);
        sb.append(", showShimmer=");
        com.airbnb.lottie.compose.a.A(sb, this.f69046k, ", animateReveal=", this.f69047l, ", widthDimension=");
        sb.append(this.f69048m);
        sb.append(", heightDimension=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
