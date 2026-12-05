package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f71667a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f71668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f71669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l1 f71670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f71671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f71673h;

    public n(i iVar, i iVar2, z zVar, k kVar, l1 l1Var, l1 l1Var2, boolean z, g gVar) {
        this.f71667a = iVar;
        this.b = iVar2;
        this.f71668c = zVar;
        this.f71669d = kVar;
        this.f71670e = l1Var;
        this.f71671f = l1Var2;
        this.f71672g = z;
        this.f71673h = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f71667a.equals(nVar.f71667a) && this.b.equals(nVar.b) && this.f71668c.equals(nVar.f71668c) && this.f71669d.equals(nVar.f71669d) && Intrinsics.e(this.f71670e, nVar.f71670e) && Intrinsics.e(this.f71671f, nVar.f71671f) && this.f71672g == nVar.f71672g && Intrinsics.e(this.f71673h, nVar.f71673h);
    }

    public final int hashCode() {
        int iHashCode = (this.f71669d.hashCode() + ((this.f71668c.hashCode() + ((this.b.hashCode() + (this.f71667a.hashCode() * 31)) * 31)) * 31)) * 31;
        l1 l1Var = this.f71670e;
        int iHashCode2 = (iHashCode + (l1Var == null ? 0 : l1Var.hashCode())) * 31;
        l1 l1Var2 = this.f71671f;
        int iC = defpackage.w.c((iHashCode2 + (l1Var2 == null ? 0 : l1Var2.hashCode())) * 31, 31, this.f71672g);
        g gVar = this.f71673h;
        return iC + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        return "GridChromeUiModel(widgetBackground=" + this.f71667a + ", containerBackground=" + this.b + ", corners=" + this.f71668c + ", borders=" + this.f71669d + ", topSeparator=" + this.f71670e + ", bottomSeparator=" + this.f71671f + ", showCellSeparators=" + this.f71672g + ", foregroundAsset=" + this.f71673h + ")";
    }
}
