package in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f71830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f71831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RatingAssetBracket f71832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f71834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f71835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f71836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f71837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f71838m;
    public final String n;
    public final String o;
    public final in.swiggy.android.widget.griddishfirst.view.di.a p;
    public final in.swiggy.android.widget.griddishfirst.view.di.a q;

    public d(String str, String str2, String str3, String str4, RatingAssetBracket ratingAssetBracket, String str5, String str6, c cVar, boolean z, boolean z2, b bVar, String str7, String str8, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        ratingAssetBracket.getClass();
        this.f71828c = str;
        this.f71829d = str2;
        this.f71830e = str3;
        this.f71831f = str4;
        this.f71832g = ratingAssetBracket;
        this.f71833h = str5;
        this.f71834i = str6;
        this.f71835j = cVar;
        this.f71836k = z;
        this.f71837l = z2;
        this.f71838m = bVar;
        this.n = str7;
        this.o = str8;
        this.p = aVar;
        this.q = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f71828c, dVar.f71828c) && Intrinsics.e(this.f71829d, dVar.f71829d) && Intrinsics.e(this.f71830e, dVar.f71830e) && Intrinsics.e(this.f71831f, dVar.f71831f) && this.f71832g == dVar.f71832g && Intrinsics.e(this.f71833h, dVar.f71833h) && Intrinsics.e(this.f71834i, dVar.f71834i) && Intrinsics.e(this.f71835j, dVar.f71835j) && this.f71836k == dVar.f71836k && this.f71837l == dVar.f71837l && Intrinsics.e(this.f71838m, dVar.f71838m) && Intrinsics.e(this.n, dVar.n) && Intrinsics.e(this.o, dVar.o) && Intrinsics.e(this.p, dVar.p) && Intrinsics.e(this.q, dVar.q);
    }

    public final int hashCode() {
        int iHashCode = this.f71828c.hashCode() * 31;
        String str = this.f71829d;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f71830e);
        String str2 = this.f71831f;
        int iB2 = w.b((this.f71832g.hashCode() + ((iB + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f71833h);
        String str3 = this.f71834i;
        int iHashCode2 = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        c cVar = this.f71835j;
        int iHashCode3 = (this.f71838m.hashCode() + w.c(w.c((iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.f71836k), 31, this.f71837l)) * 31;
        String str4 = this.n;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        return this.q.hashCode() + h.c(this.p, (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_grid_dinersone_restaurant";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71828c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.p;
    }

    public final String toString() {
        StringBuilder sbW = w.w("DinersoneRestaurantGridUiItem(id=", this.f71828c, ", imageUrl=", this.f71829d, ", name=");
        androidx.compose.ui.unit.a.z(sbW, this.f71830e, ", rating=", this.f71831f, ", ratingAssetBracket=");
        sbW.append(this.f71832g);
        sbW.append(", cuisine=");
        sbW.append(this.f71833h);
        sbW.append(", distance=");
        sbW.append(this.f71834i);
        sbW.append(", offer=");
        sbW.append(this.f71835j);
        sbW.append(", isPromoted=");
        com.airbnb.lottie.compose.a.A(sbW, this.f71836k, ", isFavourite=", this.f71837l, ", imageCornerRadius=");
        sbW.append(this.f71838m);
        sbW.append(", secondaryCtaText=");
        sbW.append(this.n);
        sbW.append(", contentDescription=");
        sbW.append(this.o);
        sbW.append(", widthDimension=");
        sbW.append(this.p);
        sbW.append(", heightDimension=");
        sbW.append(this.q);
        sbW.append(")");
        return sbW.toString();
    }
}
