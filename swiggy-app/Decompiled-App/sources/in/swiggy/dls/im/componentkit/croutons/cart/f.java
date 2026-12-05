package in.swiggy.dls.im.componentkit.croutons.cart;

import com.swiggy.assure.v1.x0;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f83516a;
    public final in.swiggy.android.commonsui.utils.dls.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f83517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f83518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f83519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f83520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f83521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f83522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function2 f83523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.a f83524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f83525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f83526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.compose.filterchip.c f83527m;
    public final in.swiggy.android.swiggylynx.utils.f n;
    public final Function0 o;

    public f(Double d2, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar, i0 i0Var, h0 h0Var, h hVar, List list, boolean z, Function2 function2, in.swiggy.android.dls.a aVar2, boolean z2, boolean z3, in.swiggy.android.dls.compose.filterchip.c cVar, in.swiggy.android.swiggylynx.utils.f fVar, Function0 function0) {
        hVar.getClass();
        this.f83516a = d2;
        this.b = aVar;
        this.f83517c = gVar;
        this.f83518d = i0Var;
        this.f83519e = h0Var;
        this.f83520f = hVar;
        this.f83521g = list;
        this.f83522h = z;
        this.f83523i = function2;
        this.f83524j = aVar2;
        this.f83525k = z2;
        this.f83526l = z3;
        this.f83527m = cVar;
        this.n = fVar;
        this.o = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Intrinsics.e(this.f83516a, fVar.f83516a) && this.b == fVar.b && this.f83517c == fVar.f83517c && Intrinsics.e(this.f83518d, fVar.f83518d) && Intrinsics.e(this.f83519e, fVar.f83519e) && Intrinsics.e(this.f83520f, fVar.f83520f) && Intrinsics.e(this.f83521g, fVar.f83521g) && this.f83522h == fVar.f83522h && this.f83523i.equals(fVar.f83523i) && this.f83524j.equals(fVar.f83524j) && this.f83525k == fVar.f83525k && this.f83526l == fVar.f83526l && this.f83527m == fVar.f83527m && Intrinsics.e(this.n, fVar.n) && this.o.equals(fVar.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d2 = this.f83516a;
        int iHashCode = (this.f83517c.hashCode() + ((this.b.hashCode() + ((d2 == null ? 0 : d2.hashCode()) * 31)) * 31)) * 31;
        i0 i0Var = this.f83518d;
        int iHashCode2 = (iHashCode + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        h0 h0Var = this.f83519e;
        int iHashCode3 = (this.f83520f.hashCode() + ((iHashCode2 + (h0Var == null ? 0 : h0Var.hashCode())) * 31)) * 31;
        List list = this.f83521g;
        int iHashCode4 = (this.f83527m.hashCode() + defpackage.w.c(defpackage.w.c((this.f83524j.hashCode() + ((this.f83523i.hashCode() + defpackage.w.c((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31, this.f83522h)) * 31)) * 31, 31, this.f83525k), 31, this.f83526l)) * 31;
        in.swiggy.android.swiggylynx.utils.f fVar = this.n;
        return this.o.hashCode() + ((iHashCode4 + (fVar != null ? fVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImCartCroutonDataV2(itemTotal=");
        sb.append(this.f83516a);
        sb.append(", imageUrlBuilder=");
        sb.append(this.b);
        sb.append(", imageLoader=");
        sb.append(this.f83517c);
        sb.append(", progressNudgeData=");
        sb.append(this.f83518d);
        sb.append(", progressBarConfig=");
        sb.append(this.f83519e);
        sb.append(", stackedItemData=");
        sb.append(this.f83520f);
        sb.append(", postNudge=");
        sb.append(this.f83521g);
        sb.append(", isItemInCart=");
        sb.append(this.f83522h);
        sb.append(", getColoredText=");
        sb.append(this.f83523i);
        sb.append(", componentAccessibilityInfo=");
        sb.append(this.f83524j);
        sb.append(", showAppearAnimation=");
        com.airbnb.lottie.compose.a.A(sb, this.f83525k, ", shouldUpdateCroutonExpansionState=", this.f83526l, ", doesLottieCacheExist=");
        sb.append(this.f83527m);
        sb.append(", croutonOps=");
        sb.append(this.n);
        sb.append(", clearPostNudgeState=");
        return x0.o(sb, this.o, ")");
    }
}
