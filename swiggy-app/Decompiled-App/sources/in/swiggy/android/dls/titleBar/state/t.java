package in.swiggy.android.dls.titleBar.state;

import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f45320a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f45321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.clustercard.di.a f45322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f45323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.a f45324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f45325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f45326h;

    public t(r rVar, r rVar2, g gVar, in.swiggy.android.widget.clustercard.di.a aVar, ThemeType themeType, k kVar, b0 b0Var, int i2) {
        this((i2 & 1) != 0 ? null : rVar, (i2 & 2) != 0 ? null : rVar2, gVar, aVar, (i2 & 16) != 0 ? ThemeType.LIGHT : themeType, (in.swiggy.android.dls.a) null, (i2 & 64) != 0 ? new k((Spacing) null, 3) : kVar, b0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f45320a, tVar.f45320a) && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f45321c, tVar.f45321c) && Intrinsics.e(this.f45322d, tVar.f45322d) && this.f45323e == tVar.f45323e && Intrinsics.e(this.f45324f, tVar.f45324f) && Intrinsics.e(this.f45325g, tVar.f45325g) && Intrinsics.e(this.f45326h, tVar.f45326h);
    }

    public final int hashCode() {
        r rVar = this.f45320a;
        int iHashCode = (rVar == null ? 0 : rVar.hashCode()) * 31;
        r rVar2 = this.b;
        int iHashCode2 = (this.f45323e.hashCode() + ((this.f45322d.hashCode() + ((this.f45321c.hashCode() + ((iHashCode + (rVar2 == null ? 0 : rVar2.hashCode())) * 31)) * 31)) * 31)) * 31;
        in.swiggy.android.dls.a aVar = this.f45324f;
        return this.f45326h.hashCode() + ((this.f45325g.hashCode() + ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "TitleBarState(title=" + this.f45320a + ", subtitle=" + this.b + ", iconContainer=" + this.f45321c + ", background=" + this.f45322d + ", themeType=" + this.f45323e + ", accessibilityInfo=" + this.f45324f + ", layoutSpacing=" + this.f45325g + ", scrollBehavior=" + this.f45326h + ")";
    }

    public t(r rVar, r rVar2, g gVar, in.swiggy.android.widget.clustercard.di.a aVar, ThemeType themeType, in.swiggy.android.dls.a aVar2, k kVar, b0 b0Var) {
        gVar.getClass();
        aVar.getClass();
        themeType.getClass();
        kVar.getClass();
        b0Var.getClass();
        this.f45320a = rVar;
        this.b = rVar2;
        this.f45321c = gVar;
        this.f45322d = aVar;
        this.f45323e = themeType;
        this.f45324f = aVar2;
        this.f45325g = kVar;
        this.f45326h = b0Var;
    }
}
