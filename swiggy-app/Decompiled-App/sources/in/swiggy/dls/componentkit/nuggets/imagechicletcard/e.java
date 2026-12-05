package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.widget.menu.header.compose.a0;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.nuggets.a f81217a;
    public final in.swiggy.android.dls.onelabel.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f81218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f81219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f81220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f81221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f81222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.meals.view.di.a f81223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.c f81224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f81225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f81226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f81227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f81228m;
    public final PromotedPosition n;
    public final Function1 o;

    public e(in.swiggy.dls.componentkit.nuggets.a aVar, in.swiggy.android.dls.onelabel.e eVar, c cVar, Boolean bool, f fVar, Boolean bool2, in.swiggy.android.widget.grid.meals.view.di.a aVar2, in.swiggy.android.dls.c cVar2, boolean z, Map map, boolean z2, PromotedPosition promotedPosition, a0 a0Var, int i2) {
        Boolean bool3 = Boolean.FALSE;
        in.swiggy.android.widget.grid.meals.view.di.a aVar3 = (i2 & 128) != 0 ? b.f81211e : aVar2;
        in.swiggy.android.dls.c cVar3 = (i2 & 256) != 0 ? null : cVar2;
        boolean z3 = (i2 & 512) != 0 ? false : z;
        boolean z4 = (i2 & Barcode.FORMAT_PDF417) != 0 ? true : z2;
        boolean z5 = (i2 & 4096) != 0;
        PromotedPosition promotedPosition2 = (i2 & 8192) != 0 ? PromotedPosition.DEFAULT : promotedPosition;
        Function1 eVar2 = (i2 & 16384) != 0 ? new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(23) : a0Var;
        map.getClass();
        promotedPosition2.getClass();
        this.f81217a = aVar;
        this.b = eVar;
        this.f81218c = cVar;
        this.f81219d = bool;
        this.f81220e = fVar;
        this.f81221f = bool2;
        this.f81222g = bool3;
        this.f81223h = aVar3;
        this.f81224i = cVar3;
        this.f81225j = z3;
        this.f81226k = map;
        this.f81227l = z4;
        this.f81228m = z5;
        this.n = promotedPosition2;
        this.o = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f81217a, eVar.f81217a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f81218c, eVar.f81218c) && Intrinsics.e(this.f81219d, eVar.f81219d) && Intrinsics.e(this.f81220e, eVar.f81220e) && Intrinsics.e(this.f81221f, eVar.f81221f) && Intrinsics.e(this.f81222g, eVar.f81222g) && Intrinsics.e(this.f81223h, eVar.f81223h) && Intrinsics.e(this.f81224i, eVar.f81224i) && this.f81225j == eVar.f81225j && Intrinsics.e(this.f81226k, eVar.f81226k) && this.f81227l == eVar.f81227l && this.f81228m == eVar.f81228m && this.n == eVar.n && Intrinsics.e(this.o, eVar.o);
    }

    public final int hashCode() {
        int iHashCode = this.f81217a.f81204a.hashCode() * 31;
        in.swiggy.android.dls.onelabel.e eVar = this.b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        c cVar = this.f81218c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Boolean bool = this.f81219d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        f fVar = this.f81220e;
        int iHashCode5 = (iHashCode4 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Boolean bool2 = this.f81221f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f81222g;
        int iHashCode7 = (this.f81223h.hashCode() + ((iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31)) * 31;
        in.swiggy.android.dls.c cVar2 = this.f81224i;
        return this.o.hashCode() + ((this.n.hashCode() + w.c(w.c(androidx.activity.a.d(this.f81226k, w.c((iHashCode7 + (cVar2 != null ? cVar2.hashCode() : 0)) * 31, 31, this.f81225j), 31), 31, this.f81227l), 31, this.f81228m)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageChicletCardDataModel(imageType=");
        sb.append(this.f81217a);
        sb.append(", oneBannerInfo=");
        sb.append(this.b);
        sb.append(", offerData=");
        sb.append(this.f81218c);
        sb.append(", isInactive=");
        sb.append(this.f81219d);
        sb.append(", inactiveStateInfo=");
        sb.append(this.f81220e);
        sb.append(", isPromoted=");
        sb.append(this.f81221f);
        sb.append(", isSpecial=");
        sb.append(this.f81222g);
        sb.append(", chicletOverlaySize=");
        sb.append(this.f81223h);
        sb.append(", favoriteInfo=");
        sb.append(this.f81224i);
        sb.append(", isFoodDegradationEnabled=");
        sb.append(this.f81225j);
        sb.append(", xpMetaData=");
        sb.append(this.f81226k);
        sb.append(", showFavourite=");
        sb.append(this.f81227l);
        sb.append(", shrinkOnClick=");
        sb.append(this.f81228m);
        sb.append(", promotedPosition=");
        sb.append(this.n);
        sb.append(", validateOffersVisibilityMismatch=");
        return androidx.activity.a.q(sb, this.o, ")");
    }
}
