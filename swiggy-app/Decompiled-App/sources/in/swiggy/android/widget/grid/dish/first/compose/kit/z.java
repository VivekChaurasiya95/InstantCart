package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72280a;
    public final GridDishFirstDietaryType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f72284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f72285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f72286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y f72287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f72288j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f72289k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f72290l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f72291m;
    public final kotlinx.coroutines.flow.e0 n;
    public final w o;

    public z(String str, GridDishFirstDietaryType gridDishFirstDietaryType, boolean z, String str2, String str3, p pVar, float f2, Float f3, y yVar, String str4, boolean z2, String str5, kotlinx.coroutines.flow.e0 e0Var, kotlinx.coroutines.flow.e0 e0Var2, w wVar) {
        gridDishFirstDietaryType.getClass();
        this.f72280a = str;
        this.b = gridDishFirstDietaryType;
        this.f72281c = z;
        this.f72282d = str2;
        this.f72283e = str3;
        this.f72284f = pVar;
        this.f72285g = f2;
        this.f72286h = f3;
        this.f72287i = yVar;
        this.f72288j = str4;
        this.f72289k = z2;
        this.f72290l = str5;
        this.f72291m = e0Var;
        this.n = e0Var2;
        this.o = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f72280a.equals(zVar.f72280a) && this.b == zVar.b && this.f72281c == zVar.f72281c && Intrinsics.e(this.f72282d, zVar.f72282d) && Intrinsics.e(this.f72283e, zVar.f72283e) && Intrinsics.e(this.f72284f, zVar.f72284f) && Float.compare(this.f72285g, zVar.f72285g) == 0 && Intrinsics.e(this.f72286h, zVar.f72286h) && Intrinsics.e(this.f72287i, zVar.f72287i) && Intrinsics.e(this.f72288j, zVar.f72288j) && this.f72289k == zVar.f72289k && Intrinsics.e(this.f72290l, zVar.f72290l) && this.f72291m == zVar.f72291m && this.n == zVar.n && Intrinsics.e(this.o, zVar.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = defpackage.w.c((this.b.hashCode() + (this.f72280a.hashCode() * 31)) * 31, 31, this.f72281c);
        String str = this.f72282d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f72283e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        p pVar = this.f72284f;
        int iC2 = a1.c(this.f72285g, (iHashCode2 + (pVar == null ? 0 : pVar.hashCode())) * 31, 31);
        Float f2 = this.f72286h;
        int iHashCode3 = (iC2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        y yVar = this.f72287i;
        int iHashCode4 = (iHashCode3 + (yVar == null ? 0 : yVar.hashCode())) * 31;
        String str3 = this.f72288j;
        int iC3 = defpackage.w.c((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f72289k);
        String str4 = this.f72290l;
        int iE = com.swiggy.gandalf.widgets.v2.h.e(this.n, com.swiggy.gandalf.widgets.v2.h.e(this.f72291m, (iC3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31);
        w wVar = this.o;
        return iE + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridDishFirstToingBoldV2UiData(title=");
        sb.append(this.f72280a);
        sb.append(", dietaryType=");
        sb.append(this.b);
        sb.append(", useToingDietaryIcons=");
        androidx.compose.ui.unit.a.B(sb, this.f72281c, ", imageId=", this.f72282d, ", imageOverlayId=");
        sb.append(this.f72283e);
        sb.append(", imageBadge=");
        sb.append(this.f72284f);
        sb.append(", imageHeightToWidthRatio=");
        sb.append(this.f72285g);
        sb.append(", absoluteImageHeightDp=");
        sb.append(this.f72286h);
        sb.append(", rating=");
        sb.append(this.f72287i);
        sb.append(", restaurantName=");
        sb.append(this.f72288j);
        sb.append(", isUnavailable=");
        androidx.compose.ui.unit.a.B(sb, this.f72289k, ", outOfStockText=", this.f72290l, ", quantity=");
        sb.append(this.f72291m);
        sb.append(", pricing=");
        sb.append(this.n);
        sb.append(", priceComparison=");
        sb.append(this.o);
        sb.append(")");
        return sb.toString();
    }
}
