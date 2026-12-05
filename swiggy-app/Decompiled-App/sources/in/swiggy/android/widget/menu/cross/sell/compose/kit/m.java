package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75108a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuCrossSellDietaryType f75109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuCrossSellDishBadge f75110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f75114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f75115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f75116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f75117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f75118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f75119m;
    public final boolean n;
    public final int o;
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.m p;

    public m(String str, String str2, MenuCrossSellDietaryType menuCrossSellDietaryType, MenuCrossSellDishBadge menuCrossSellDishBadge, String str3, String str4, String str5, s sVar, p pVar, String str6, boolean z, int i2, a aVar, boolean z2, int i3, in.swiggy.android.widget.grid.dish.first.compose.kit.m mVar) {
        menuCrossSellDietaryType.getClass();
        this.f75108a = str;
        this.b = str2;
        this.f75109c = menuCrossSellDietaryType;
        this.f75110d = menuCrossSellDishBadge;
        this.f75111e = str3;
        this.f75112f = str4;
        this.f75113g = str5;
        this.f75114h = sVar;
        this.f75115i = pVar;
        this.f75116j = str6;
        this.f75117k = z;
        this.f75118l = i2;
        this.f75119m = aVar;
        this.n = z2;
        this.o = i3;
        this.p = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f75108a.equals(mVar.f75108a) && this.b.equals(mVar.b) && this.f75109c == mVar.f75109c && this.f75110d == mVar.f75110d && Intrinsics.e(this.f75111e, mVar.f75111e) && this.f75112f.equals(mVar.f75112f) && Intrinsics.e(this.f75113g, mVar.f75113g) && Intrinsics.e(this.f75114h, mVar.f75114h) && Intrinsics.e(this.f75115i, mVar.f75115i) && Intrinsics.e(this.f75116j, mVar.f75116j) && this.f75117k == mVar.f75117k && this.f75118l == mVar.f75118l && this.f75119m.equals(mVar.f75119m) && this.n == mVar.n && this.o == mVar.o && Intrinsics.e(this.p, mVar.p);
    }

    public final int hashCode() {
        int iHashCode = (this.f75109c.hashCode() + w.b(this.f75108a.hashCode() * 31, 31, this.b)) * 31;
        MenuCrossSellDishBadge menuCrossSellDishBadge = this.f75110d;
        int iHashCode2 = (iHashCode + (menuCrossSellDishBadge == null ? 0 : menuCrossSellDishBadge.hashCode())) * 31;
        String str = this.f75111e;
        int iB = w.b((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f75112f);
        String str2 = this.f75113g;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        s sVar = this.f75114h;
        int iHashCode4 = (iHashCode3 + (sVar == null ? 0 : sVar.hashCode())) * 31;
        p pVar = this.f75115i;
        int iHashCode5 = (iHashCode4 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        String str3 = this.f75116j;
        int iB2 = androidx.camera.camera2.internal.l.b(this.o, w.c((this.f75119m.hashCode() + androidx.camera.camera2.internal.l.b(this.f75118l, w.c((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f75117k), 31)) * 31, 31, this.n), 31);
        in.swiggy.android.widget.grid.dish.first.compose.kit.m mVar = this.p;
        return iB2 + (mVar != null ? mVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuCrossSellDishUiData(id=", this.f75108a, ", name=", this.b, ", dietaryType=");
        sbW.append(this.f75109c);
        sbW.append(", badge=");
        sbW.append(this.f75110d);
        sbW.append(", offer=");
        androidx.compose.ui.unit.a.z(sbW, this.f75111e, ", price=", this.f75112f, ", struckPrice=");
        sbW.append(this.f75113g);
        sbW.append(", valueSaver=");
        sbW.append(this.f75114h);
        sbW.append(", rating=");
        sbW.append(this.f75115i);
        sbW.append(", imageId=");
        sbW.append(this.f75116j);
        sbW.append(", isAvailable=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f75117k, ", quantity=", this.f75118l, ", addButton=");
        sbW.append(this.f75119m);
        sbW.append(", isRestaurantClosed=");
        sbW.append(this.n);
        sbW.append(", cardHeightDp=");
        sbW.append(this.o);
        sbW.append(", compact=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
