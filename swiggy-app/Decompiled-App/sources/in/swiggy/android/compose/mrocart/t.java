package in.swiggy.android.compose.mrocart;

import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33806a;
    public final in.swiggy.dls.componentkit.basecrouton.models.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f33807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThemeColorMode f33810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33811g;

    public t(boolean z, in.swiggy.dls.componentkit.basecrouton.models.i iVar, z zVar, boolean z2, boolean z3, ThemeColorMode themeColorMode, boolean z4) {
        themeColorMode.getClass();
        this.f33806a = z;
        this.b = iVar;
        this.f33807c = zVar;
        this.f33808d = z2;
        this.f33809e = z3;
        this.f33810f = themeColorMode;
        this.f33811g = z4;
    }

    public static t a(t tVar, boolean z, in.swiggy.dls.componentkit.basecrouton.models.i iVar, z zVar, boolean z2, boolean z3, ThemeColorMode themeColorMode, boolean z4, int i2) {
        if ((i2 & 1) != 0) {
            z = tVar.f33806a;
        }
        boolean z5 = z;
        if ((i2 & 2) != 0) {
            iVar = tVar.b;
        }
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = iVar;
        if ((i2 & 4) != 0) {
            zVar = tVar.f33807c;
        }
        z zVar2 = zVar;
        if ((i2 & 8) != 0) {
            z2 = tVar.f33808d;
        }
        boolean z6 = z2;
        if ((i2 & 16) != 0) {
            z3 = tVar.f33809e;
        }
        boolean z7 = z3;
        if ((i2 & 32) != 0) {
            themeColorMode = tVar.f33810f;
        }
        ThemeColorMode themeColorMode2 = themeColorMode;
        if ((i2 & 64) != 0) {
            z4 = tVar.f33811g;
        }
        tVar.getClass();
        themeColorMode2.getClass();
        return new t(z5, iVar2, zVar2, z6, z7, themeColorMode2, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f33806a == tVar.f33806a && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f33807c, tVar.f33807c) && this.f33808d == tVar.f33808d && this.f33809e == tVar.f33809e && this.f33810f == tVar.f33810f && this.f33811g == tVar.f33811g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f33806a) * 31;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = this.b;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        z zVar = this.f33807c;
        return Boolean.hashCode(this.f33811g) + ((this.f33810f.hashCode() + defpackage.w.c(defpackage.w.c((iHashCode2 + (zVar != null ? zVar.hashCode() : 0)) * 31, 31, this.f33808d), 31, this.f33809e)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MroCartUiState(visible=");
        sb.append(this.f33806a);
        sb.append(", croutonModel=");
        sb.append(this.b);
        sb.append(", sheetModel=");
        sb.append(this.f33807c);
        sb.append(", expanded=");
        sb.append(this.f33808d);
        sb.append(", dismissInProgress=");
        sb.append(this.f33809e);
        sb.append(", themeColorMode=");
        sb.append(this.f33810f);
        sb.append(", isDark=");
        return defpackage.w.q(sb, this.f33811g, ")");
    }
}
