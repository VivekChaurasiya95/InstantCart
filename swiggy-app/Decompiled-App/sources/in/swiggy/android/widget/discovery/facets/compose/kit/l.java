package in.swiggy.android.widget.discovery.facets.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f70691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f70692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f70693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DiscoveryFacetsTheme f70694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f70695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f70696i;

    public /* synthetic */ l(String str, k kVar, k kVar2, a aVar, DiscoveryFacetsTheme discoveryFacetsTheme, int i2) {
        this(str, (i2 & 2) != 0 ? null : kVar, kVar2, (i2 & 8) != 0 ? null : aVar, (i2 & 16) != 0 ? DiscoveryFacetsTheme.Light : discoveryFacetsTheme, new k2(1.0f), l2.b);
    }

    public static l n(l lVar, k kVar, k kVar2, int i2) {
        String str = lVar.f70690c;
        if ((i2 & 2) != 0) {
            kVar = lVar.f70691d;
        }
        a aVar = lVar.f70693f;
        DiscoveryFacetsTheme discoveryFacetsTheme = lVar.f70694g;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = lVar.f70695h;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = lVar.f70696i;
        str.getClass();
        discoveryFacetsTheme.getClass();
        aVar2.getClass();
        aVar3.getClass();
        return new l(str, kVar, kVar2, aVar, discoveryFacetsTheme, aVar2, aVar3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f70690c, lVar.f70690c) && Intrinsics.e(this.f70691d, lVar.f70691d) && Intrinsics.e(this.f70692e, lVar.f70692e) && Intrinsics.e(this.f70693f, lVar.f70693f) && this.f70694g == lVar.f70694g && Intrinsics.e(this.f70695h, lVar.f70695h) && Intrinsics.e(this.f70696i, lVar.f70696i);
    }

    public final int hashCode() {
        int iHashCode = this.f70690c.hashCode() * 31;
        k kVar = this.f70691d;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        k kVar2 = this.f70692e;
        int iHashCode3 = (iHashCode2 + (kVar2 == null ? 0 : kVar2.hashCode())) * 31;
        a aVar = this.f70693f;
        return this.f70696i.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f70695h, (this.f70694g.hashCode() + ((iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f70696i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70690c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f70695h;
    }

    public final String toString() {
        return "DiscoveryFacetsUiItem(id=" + this.f70690c + ", fixedRow=" + this.f70691d + ", row=" + this.f70692e + ", analytics=" + this.f70693f + ", theme=" + this.f70694g + ", widthDimension=" + this.f70695h + ", heightDimension=" + this.f70696i + ")";
    }

    public l(String str, k kVar, k kVar2, a aVar, DiscoveryFacetsTheme discoveryFacetsTheme, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3) {
        str.getClass();
        discoveryFacetsTheme.getClass();
        this.f70690c = str;
        this.f70691d = kVar;
        this.f70692e = kVar2;
        this.f70693f = aVar;
        this.f70694g = discoveryFacetsTheme;
        this.f70695h = aVar2;
        this.f70696i = aVar3;
    }
}
