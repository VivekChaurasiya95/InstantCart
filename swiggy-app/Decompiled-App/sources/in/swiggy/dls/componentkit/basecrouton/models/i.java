package in.swiggy.dls.componentkit.basecrouton.models;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.icon.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f80036a;
    public final o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f80037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u0 f80038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f80039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f80040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n0 f80041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f80042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f80043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Icon f80044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f80045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f80046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f80047m;

    public /* synthetic */ i(s0 s0Var, o0 o0Var, g0 g0Var, u0 u0Var, a aVar, i0 i0Var, n0 n0Var, d dVar, h0 h0Var, Icon icon, in.swiggy.android.dls.cardcontainer.a aVar2, String str, int i2) {
        this(s0Var, (i2 & 2) != 0 ? null : o0Var, (i2 & 4) != 0 ? null : g0Var, (i2 & 8) != 0 ? null : u0Var, (i2 & 16) != 0 ? null : aVar, (i2 & 32) != 0 ? null : i0Var, (i2 & 64) != 0 ? null : n0Var, dVar, (i2 & 256) != 0 ? null : h0Var, (i2 & 512) != 0 ? null : icon, (i2 & 1024) != 0 ? null : aVar2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str, (h) null);
    }

    public static i a(i iVar, h hVar) {
        s0 s0Var = iVar.f80036a;
        o0 o0Var = iVar.b;
        g0 g0Var = iVar.f80037c;
        u0 u0Var = iVar.f80038d;
        a aVar = iVar.f80039e;
        i0 i0Var = iVar.f80040f;
        n0 n0Var = iVar.f80041g;
        d dVar = iVar.f80042h;
        h0 h0Var = iVar.f80043i;
        Icon icon = iVar.f80044j;
        in.swiggy.android.dls.cardcontainer.a aVar2 = iVar.f80045k;
        String str = iVar.f80046l;
        iVar.getClass();
        s0Var.getClass();
        return new i(s0Var, o0Var, g0Var, u0Var, aVar, i0Var, n0Var, dVar, h0Var, icon, aVar2, str, hVar);
    }

    public final i0 b() {
        return this.f80040f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f80036a, iVar.f80036a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f80037c, iVar.f80037c) && Intrinsics.e(this.f80038d, iVar.f80038d) && Intrinsics.e(this.f80039e, iVar.f80039e) && Intrinsics.e(this.f80040f, iVar.f80040f) && Intrinsics.e(this.f80041g, iVar.f80041g) && Intrinsics.e(this.f80042h, iVar.f80042h) && Intrinsics.e(this.f80043i, iVar.f80043i) && this.f80044j == iVar.f80044j && Intrinsics.e(this.f80045k, iVar.f80045k) && Intrinsics.e(this.f80046l, iVar.f80046l) && Intrinsics.e(this.f80047m, iVar.f80047m);
    }

    public final int hashCode() {
        int iHashCode = this.f80036a.hashCode() * 31;
        o0 o0Var = this.b;
        int iHashCode2 = (iHashCode + (o0Var == null ? 0 : o0Var.hashCode())) * 31;
        g0 g0Var = this.f80037c;
        int iHashCode3 = (iHashCode2 + (g0Var == null ? 0 : g0Var.hashCode())) * 31;
        u0 u0Var = this.f80038d;
        int iHashCode4 = (iHashCode3 + (u0Var == null ? 0 : u0Var.hashCode())) * 31;
        a aVar = this.f80039e;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        i0 i0Var = this.f80040f;
        int iHashCode6 = (iHashCode5 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        n0 n0Var = this.f80041g;
        int iHashCode7 = (iHashCode6 + (n0Var == null ? 0 : n0Var.hashCode())) * 31;
        d dVar = this.f80042h;
        int iHashCode8 = (iHashCode7 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        h0 h0Var = this.f80043i;
        int iHashCode9 = (iHashCode8 + (h0Var == null ? 0 : h0Var.hashCode())) * 31;
        Icon icon = this.f80044j;
        int iHashCode10 = (iHashCode9 + (icon == null ? 0 : icon.hashCode())) * 31;
        in.swiggy.android.dls.cardcontainer.a aVar2 = this.f80045k;
        int iHashCode11 = (iHashCode10 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        String str = this.f80046l;
        int iHashCode12 = (iHashCode11 + (str == null ? 0 : str.hashCode())) * 31;
        h hVar = this.f80047m;
        return iHashCode12 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "CroutonDataModel(titleConfig=" + this.f80036a + ", subtitleConfig=" + this.b + ", leadingImageConfig=" + this.f80037c + ", trailingIconConfig=" + this.f80038d + ", buttonConfig=" + this.f80039e + ", nudgeConfig=" + this.f80040f + ", specialComponentConfig=" + this.f80041g + ", clickHandlersConfig=" + this.f80042h + ", layoutConfig=" + this.f80043i + ", titleTrailingIcon=" + this.f80044j + ", cardContainerDataModel=" + this.f80045k + ", itemKey=" + this.f80046l + ", bannerConfig=" + this.f80047m + ")";
    }

    public i(s0 s0Var, o0 o0Var, g0 g0Var, u0 u0Var, a aVar, i0 i0Var, n0 n0Var, d dVar, h0 h0Var, Icon icon, in.swiggy.android.dls.cardcontainer.a aVar2, String str, h hVar) {
        s0Var.getClass();
        this.f80036a = s0Var;
        this.b = o0Var;
        this.f80037c = g0Var;
        this.f80038d = u0Var;
        this.f80039e = aVar;
        this.f80040f = i0Var;
        this.f80041g = n0Var;
        this.f80042h = dVar;
        this.f80043i = h0Var;
        this.f80044j = icon;
        this.f80045k = aVar2;
        this.f80046l = str;
        this.f80047m = hVar;
    }
}
