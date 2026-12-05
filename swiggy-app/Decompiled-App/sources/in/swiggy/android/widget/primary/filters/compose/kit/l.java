package in.swiggy.android.widget.primary.filters.compose.kit;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f76390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f76391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeColorMode f76393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f76394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f76395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f76396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p0 f76397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PrimaryFilterLoadingBehavior f76398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f76399m;
    public final int n;
    public final in.swiggy.android.widget.griddishfirst.view.di.a o;
    public final in.swiggy.android.widget.griddishfirst.view.di.a p;
    public final c q;
    public final c r;

    public l(String str, k kVar, float f2, String str2, ThemeColorMode themeColorMode, List list, e eVar, a aVar, p0 p0Var, PrimaryFilterLoadingBehavior primaryFilterLoadingBehavior, String str3, int i2, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3, c cVar, c cVar2) {
        str.getClass();
        list.getClass();
        primaryFilterLoadingBehavior.getClass();
        aVar3.getClass();
        this.f76389c = str;
        this.f76390d = kVar;
        this.f76391e = f2;
        this.f76392f = str2;
        this.f76393g = themeColorMode;
        this.f76394h = list;
        this.f76395i = eVar;
        this.f76396j = aVar;
        this.f76397k = p0Var;
        this.f76398l = primaryFilterLoadingBehavior;
        this.f76399m = str3;
        this.n = i2;
        this.o = aVar2;
        this.p = aVar3;
        this.q = cVar;
        this.r = cVar2;
    }

    public static l n(l lVar, List list, p0 p0Var, String str, int i2, int i3) {
        String str2 = lVar.f76389c;
        k kVar = lVar.f76390d;
        float f2 = lVar.f76391e;
        String str3 = lVar.f76392f;
        ThemeColorMode themeColorMode = lVar.f76393g;
        List list2 = (i3 & 32) != 0 ? lVar.f76394h : list;
        e eVar = lVar.f76395i;
        List list3 = list2;
        a aVar = lVar.f76396j;
        p0 p0Var2 = (i3 & 256) != 0 ? lVar.f76397k : p0Var;
        PrimaryFilterLoadingBehavior primaryFilterLoadingBehavior = lVar.f76398l;
        String str4 = (i3 & 1024) != 0 ? lVar.f76399m : str;
        int i4 = (i3 & Barcode.FORMAT_PDF417) != 0 ? lVar.n : i2;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = lVar.o;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = lVar.p;
        c cVar = lVar.q;
        c cVar2 = lVar.r;
        str2.getClass();
        kVar.getClass();
        list3.getClass();
        primaryFilterLoadingBehavior.getClass();
        aVar2.getClass();
        aVar3.getClass();
        return new l(str2, kVar, f2, str3, themeColorMode, list3, eVar, aVar, p0Var2, primaryFilterLoadingBehavior, str4, i4, aVar2, aVar3, cVar, cVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f76389c, lVar.f76389c) && Intrinsics.e(this.f76390d, lVar.f76390d) && Float.compare(this.f76391e, lVar.f76391e) == 0 && Intrinsics.e(this.f76392f, lVar.f76392f) && this.f76393g == lVar.f76393g && Intrinsics.e(this.f76394h, lVar.f76394h) && Intrinsics.e(this.f76395i, lVar.f76395i) && Intrinsics.e(this.f76396j, lVar.f76396j) && Intrinsics.e(this.f76397k, lVar.f76397k) && this.f76398l == lVar.f76398l && Intrinsics.e(this.f76399m, lVar.f76399m) && this.n == lVar.n && Intrinsics.e(this.o, lVar.o) && Intrinsics.e(this.p, lVar.p) && Intrinsics.e(this.q, lVar.q) && Intrinsics.e(this.r, lVar.r);
    }

    public final int hashCode() {
        int iC = a1.c(this.f76391e, (this.f76390d.hashCode() + (this.f76389c.hashCode() * 31)) * 31, 31);
        String str = this.f76392f;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        ThemeColorMode themeColorMode = this.f76393g;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (themeColorMode == null ? 0 : themeColorMode.hashCode())) * 31, 31, this.f76394h);
        e eVar = this.f76395i;
        int iHashCode2 = (iD + (eVar == null ? 0 : eVar.hashCode())) * 31;
        a aVar = this.f76396j;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        p0 p0Var = this.f76397k;
        int iHashCode4 = (this.f76398l.hashCode() + ((iHashCode3 + (p0Var == null ? 0 : p0Var.hashCode())) * 31)) * 31;
        String str2 = this.f76399m;
        int iC2 = com.swiggy.gandalf.widgets.v2.h.c(this.p, com.swiggy.gandalf.widgets.v2.h.c(this.o, androidx.camera.camera2.internal.l.b(this.n, (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        c cVar = this.q;
        int iHashCode5 = (iC2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        c cVar2 = this.r;
        return iHashCode5 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76389c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimaryFiltersUiItem(id=");
        sb.append(this.f76389c);
        sb.append(", widgetPadding=");
        sb.append(this.f76390d);
        sb.append(", itemSpacingDp=");
        sb.append(this.f76391e);
        sb.append(", widgetBackgroundColorHex=");
        sb.append(this.f76392f);
        sb.append(", themeColorMode=");
        sb.append(this.f76393g);
        sb.append(", facets=");
        sb.append(this.f76394h);
        sb.append(", vegModeFacet=");
        sb.append(this.f76395i);
        sb.append(", analytics=");
        sb.append(this.f76396j);
        sb.append(", horizontalScrollState=");
        sb.append(this.f76397k);
        sb.append(", loadingBehavior=");
        sb.append(this.f76398l);
        sb.append(", facetIdToCenter=");
        androidx.compose.ui.unit.a.y(sb, this.f76399m, ", facetCenterTrigger=", this.n, ", widthDimension=");
        sb.append(this.o);
        sb.append(", heightDimension=");
        sb.append(this.p);
        sb.append(", topSeparator=");
        sb.append(this.q);
        sb.append(", bottomSeparator=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
