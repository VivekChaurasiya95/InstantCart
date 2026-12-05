package in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels;

import androidx.databinding.ObservableBoolean;
import defpackage.w;
import in.swiggy.android.dls.c;
import in.swiggy.android.widget_item_dinersone_restaurant.l;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82778a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RatingAssetBracket f82779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f82782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f82785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f82786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f82787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f82788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f82789m;
    public final Boolean n;
    public final in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a o;
    public final in.swiggy.dls.componentkit.highlights.datamodels.b p;
    public final in.swiggy.android.dls.a q;
    public final ObservableBoolean r;
    public final boolean s;
    public final DoTextInfoV2 t;
    public final DoTextInfoV2 u;
    public final DoTextInfoV2 v;
    public final String w;
    public final boolean x;
    public final List y;
    public final l z;

    public a(String str, String str2, RatingAssetBracket ratingAssetBracket, String str3, String str4, String str5, String str6, String str7, ArrayList arrayList, c cVar, boolean z, List list, Float f2, Boolean bool, in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar, in.swiggy.dls.componentkit.highlights.datamodels.b bVar, in.swiggy.android.dls.a aVar2, ObservableBoolean observableBoolean, boolean z2, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4, String str8, boolean z3, ArrayList arrayList2, l lVar) {
        ratingAssetBracket.getClass();
        cVar.getClass();
        list.getClass();
        this.f82778a = str;
        this.b = str2;
        this.f82779c = ratingAssetBracket;
        this.f82780d = str3;
        this.f82781e = str4;
        this.f82782f = str5;
        this.f82783g = str6;
        this.f82784h = str7;
        this.f82785i = arrayList;
        this.f82786j = cVar;
        this.f82787k = z;
        this.f82788l = list;
        this.f82789m = f2;
        this.n = bool;
        this.o = aVar;
        this.p = bVar;
        this.q = aVar2;
        this.r = observableBoolean;
        this.s = z2;
        this.t = doTextInfoV2;
        this.u = doTextInfoV3;
        this.v = doTextInfoV4;
        this.w = str8;
        this.x = z3;
        this.y = arrayList2;
        this.z = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f82778a, aVar.f82778a) && Intrinsics.e(this.b, aVar.b) && this.f82779c == aVar.f82779c && this.f82780d.equals(aVar.f82780d) && Intrinsics.e(this.f82781e, aVar.f82781e) && Intrinsics.e(this.f82782f, aVar.f82782f) && Intrinsics.e(this.f82783g, aVar.f82783g) && Intrinsics.e(this.f82784h, aVar.f82784h) && this.f82785i.equals(aVar.f82785i) && Intrinsics.e(this.f82786j, aVar.f82786j) && this.f82787k == aVar.f82787k && Intrinsics.e(this.f82788l, aVar.f82788l) && Intrinsics.e(this.f82789m, aVar.f82789m) && Intrinsics.e(this.n, aVar.n) && Intrinsics.e(this.o, aVar.o) && Intrinsics.e(this.p, aVar.p) && this.q.equals(aVar.q) && Intrinsics.e(this.r, aVar.r) && this.s == aVar.s && Intrinsics.e(this.t, aVar.t) && Intrinsics.e(this.u, aVar.u) && Intrinsics.e(this.v, aVar.v) && Intrinsics.e(this.w, aVar.w) && this.x == aVar.x && Intrinsics.e(this.y, aVar.y) && this.z == aVar.z;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f82778a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iB = w.b((this.f82779c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f82780d);
        String str3 = this.f82781e;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82782f;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f82783g;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f82784h;
        int iD = androidx.camera.camera2.internal.l.d(w.c((this.f82786j.hashCode() + androidx.activity.a.c(this.f82785i, (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31)) * 31, 31, this.f82787k), 31, this.f82788l);
        Float f2 = this.f82789m;
        int iHashCode5 = (iD + (f2 == null ? 0 : f2.hashCode())) * 31;
        Boolean bool = this.n;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar = this.o;
        int iHashCode7 = (iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.dls.componentkit.highlights.datamodels.b bVar = this.p;
        int iHashCode8 = (this.q.hashCode() + ((iHashCode7 + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31;
        ObservableBoolean observableBoolean = this.r;
        int iC = w.c((iHashCode8 + (observableBoolean == null ? 0 : observableBoolean.hashCode())) * 31, 31, this.s);
        DoTextInfoV2 doTextInfoV2 = this.t;
        int iHashCode9 = (iC + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV3 = this.u;
        int iHashCode10 = (iHashCode9 + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV4 = this.v;
        int iHashCode11 = (iHashCode10 + (doTextInfoV4 == null ? 0 : doTextInfoV4.hashCode())) * 31;
        String str7 = this.w;
        int iC2 = w.c((iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.x);
        List list = this.y;
        return this.z.hashCode() + ((iC2 + (list != null ? list.hashCode() : 0)) * 961);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DineoutRestaurantDataModel(title=", this.f82778a, ", rating=", this.b, ", ratingAssetBracket=");
        sbW.append(this.f82779c);
        sbW.append(", description1=");
        sbW.append(this.f82780d);
        sbW.append(", vegClassifier=");
        androidx.compose.ui.unit.a.z(sbW, this.f82781e, ", description2=", this.f82782f, ", subtext1=");
        androidx.compose.ui.unit.a.z(sbW, this.f82783g, ", subtext2=", this.f82784h, ", offerModelList=");
        sbW.append(this.f82785i);
        sbW.append(", favouriteInfo=");
        sbW.append(this.f82786j);
        sbW.append(", isPromoted=");
        com.airbnb.lottie.compose.a.z(sbW, this.f82787k, ", imageDataList=", this.f82788l, ", aspectRatio=");
        sbW.append(this.f82789m);
        sbW.append(", showBottomArc=");
        sbW.append(this.n);
        sbW.append(", ribbonStripDataModel=");
        sbW.append(this.o);
        sbW.append(", highlightsDataModel=");
        sbW.append(this.p);
        sbW.append(", accessibility=");
        sbW.append(this.q);
        sbW.append(", viewVisibilityEvent=");
        sbW.append(this.r);
        sbW.append(", isHorizontalCard=");
        sbW.append(this.s);
        sbW.append(", tittleStyle=");
        sbW.append(this.t);
        sbW.append(", description1Style=");
        sbW.append(this.u);
        sbW.append(", description2Style=");
        sbW.append(this.v);
        sbW.append(", markerComms=");
        androidx.compose.ui.unit.a.A(sbW, this.w, ", enableParallax=", this.x, ", ribbonStripDataModelV2=");
        sbW.append(this.y);
        sbW.append(", tooltipAnchorViewProvider=null, onClick=");
        sbW.append(this.z);
        sbW.append(")");
        return sbW.toString();
    }
}
