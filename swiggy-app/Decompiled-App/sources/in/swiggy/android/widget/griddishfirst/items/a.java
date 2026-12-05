package in.swiggy.android.widget.griddishfirst.items;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.widget.griddishfirst.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridDishFirstSection f73083a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AppType f73090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f73092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f73093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f73094m;
    public final String n;
    public final String o;
    public final IFeatureFlags p;
    public final boolean q;
    public final GridDishFirstSection.Source r;
    public final String s;
    public final int t;
    public final f u;

    public a(GridDishFirstSection gridDishFirstSection, boolean z, boolean z2, boolean z3, int i2, String str, int i3, int i4, AppType appType, String str2, boolean z4, e eVar, String str3, String str4, String str5, IFeatureFlags iFeatureFlags, boolean z5, GridDishFirstSection.Source source, String str6, int i5, f fVar) {
        gridDishFirstSection.getClass();
        str.getClass();
        appType.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        source.getClass();
        this.f73083a = gridDishFirstSection;
        this.b = z;
        this.f73084c = z2;
        this.f73085d = z3;
        this.f73086e = i2;
        this.f73087f = str;
        this.f73088g = i3;
        this.f73089h = i4;
        this.f73090i = appType;
        this.f73091j = str2;
        this.f73092k = z4;
        this.f73093l = eVar;
        this.f73094m = str3;
        this.n = str4;
        this.o = str5;
        this.p = iFeatureFlags;
        this.q = z5;
        this.r = source;
        this.s = str6;
        this.t = i5;
        this.u = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f73083a, aVar.f73083a) && this.b == aVar.b && this.f73084c == aVar.f73084c && this.f73085d == aVar.f73085d && this.f73086e == aVar.f73086e && Intrinsics.e(this.f73087f, aVar.f73087f) && this.f73088g == aVar.f73088g && this.f73089h == aVar.f73089h && this.f73090i == aVar.f73090i && Intrinsics.e(this.f73091j, aVar.f73091j) && this.f73092k == aVar.f73092k && this.f73093l == aVar.f73093l && Intrinsics.e(this.f73094m, aVar.f73094m) && Intrinsics.e(this.n, aVar.n) && Intrinsics.e(this.o, aVar.o) && this.p.equals(aVar.p) && this.q == aVar.q && this.r == aVar.r && Intrinsics.e(this.s, aVar.s) && this.t == aVar.t && Intrinsics.e(this.u, aVar.u)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f73090i.hashCode() + l.b(this.f73089h, l.b(this.f73088g, w.b(l.b(this.f73086e, w.c(w.c(w.c(this.f73083a.hashCode() * 31, 31, this.b), 31, this.f73084c), 31, this.f73085d), 31), 31, this.f73087f), 31), 31)) * 31;
        String str = this.f73091j;
        int iHashCode2 = (this.r.hashCode() + w.c((this.p.hashCode() + w.b(w.b(w.b((this.f73093l.hashCode() + w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f73092k)) * 31, 31, this.f73094m), 31, this.n), 31, this.o)) * 31, 31, this.q)) * 31;
        String str2 = this.s;
        int iB = l.b(this.t, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        f fVar = this.u;
        return iB + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishFirstItemContext(section=");
        sb.append(this.f73083a);
        sb.append(", hasRating=");
        sb.append(this.b);
        sb.append(", isEnlarged=");
        com.airbnb.lottie.compose.a.A(sb, this.f73084c, ", isBlackUser=", this.f73085d, ", position=");
        androidx.compose.ui.unit.a.x(sb, this.f73086e, ", screenName=", this.f73087f, ", dimensionWidth=");
        l.B(this.f73088g, this.f73089h, ", dimensionHeight=", ", appType=", sb);
        sb.append(this.f73090i);
        sb.append(", requestId=");
        sb.append(this.f73091j);
        sb.append(", hideDescriptionForAll=");
        sb.append(this.f73092k);
        sb.append(", sectionViewModel=");
        sb.append(this.f73093l);
        sb.append(", theme=");
        androidx.compose.ui.unit.a.z(sb, this.f73094m, ", collectionId=", this.n, ", widgetId=");
        sb.append(this.o);
        sb.append(", featureFlags=");
        sb.append(this.p);
        sb.append(", hasFinalPrice=");
        sb.append(this.q);
        sb.append(", source=");
        sb.append(this.r);
        sb.append(", menuCategoryIdentifier=");
        androidx.compose.ui.unit.a.y(sb, this.s, ", menuCategoryCount=", this.t, ", flowUtil=");
        sb.append(this.u);
        sb.append(")");
        return sb.toString();
    }
}
