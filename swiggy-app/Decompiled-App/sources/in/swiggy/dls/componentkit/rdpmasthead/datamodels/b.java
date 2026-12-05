package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public final in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.d A;
    public final in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e B;
    public final in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e C;
    public final in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e D;
    public final ObservableBoolean E;
    public final d F;
    public final d G;
    public final Integer H;
    public final boolean I;
    public final in.swiggy.android.dls.imageloading.e J;
    public final in.swiggy.android.dls.imageloading.e K;
    public final String L;
    public final String M;
    public final a N;
    public final Boolean O;
    public final in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81613a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f81615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f81619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f81620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f81621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f81622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DoTextInfoV2 f81623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DoTextInfoV2 f81624m;
    public final String n;
    public final String o;
    public final String p;
    public final RatingAssetBracket q;
    public final in.swiggy.android.dls.imageloading.e r;
    public final e s;
    public final e t;
    public final OutletTimingData u;
    public final MastHeadEntityType v;
    public final String w;
    public final boolean x;
    public final boolean y;
    public final in.swiggy.android.feature.collection.compose.b z;

    public b(List list, int i2, String str, DoTextInfoV2 doTextInfoV2, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4, String str8, String str9, String str10, RatingAssetBracket ratingAssetBracket, in.swiggy.android.dls.imageloading.e eVar, e eVar2, e eVar3, OutletTimingData outletTimingData, MastHeadEntityType mastHeadEntityType, String str11, boolean z, boolean z2, in.swiggy.android.feature.collection.compose.b bVar, in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.d dVar, in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar4, in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar5, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar6, ObservableBoolean observableBoolean, d dVar2, d dVar3, Integer num, boolean z3, in.swiggy.android.dls.imageloading.e eVar7, in.swiggy.android.dls.imageloading.e eVar8, String str12, String str13, a aVar, Boolean bool2, in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar9) {
        this.f81613a = list;
        this.b = i2;
        this.f81614c = str;
        this.f81615d = doTextInfoV2;
        this.f81616e = str2;
        this.f81617f = str3;
        this.f81618g = str4;
        this.f81619h = str5;
        this.f81620i = bool;
        this.f81621j = str6;
        this.f81622k = str7;
        this.f81623l = doTextInfoV3;
        this.f81624m = doTextInfoV4;
        this.n = str8;
        this.o = str9;
        this.p = str10;
        this.q = ratingAssetBracket;
        this.r = eVar;
        this.s = eVar2;
        this.t = eVar3;
        this.u = outletTimingData;
        this.v = mastHeadEntityType;
        this.w = str11;
        this.x = z;
        this.y = z2;
        this.z = bVar;
        this.A = dVar;
        this.B = eVar4;
        this.C = eVar5;
        this.D = eVar6;
        this.E = observableBoolean;
        this.F = dVar2;
        this.G = dVar3;
        this.H = num;
        this.I = z3;
        this.J = eVar7;
        this.K = eVar8;
        this.L = str12;
        this.M = str13;
        this.N = aVar;
        this.O = bool2;
        this.P = eVar9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f81613a, bVar.f81613a) && this.b == bVar.b && Intrinsics.e(this.f81614c, bVar.f81614c) && this.f81615d.equals(bVar.f81615d) && Intrinsics.e(this.f81616e, bVar.f81616e) && Intrinsics.e(this.f81617f, bVar.f81617f) && Intrinsics.e(this.f81618g, bVar.f81618g) && Intrinsics.e(this.f81619h, bVar.f81619h) && this.f81620i.equals(bVar.f81620i) && Intrinsics.e(this.f81621j, bVar.f81621j) && Intrinsics.e(this.f81622k, bVar.f81622k) && this.f81623l.equals(bVar.f81623l) && Intrinsics.e(this.f81624m, bVar.f81624m) && Intrinsics.e(this.n, bVar.n) && Intrinsics.e(this.o, bVar.o) && Intrinsics.e(this.p, bVar.p) && this.q == bVar.q && Intrinsics.e(this.r, bVar.r) && this.s.equals(bVar.s) && this.t.equals(bVar.t) && Intrinsics.e(this.u, bVar.u) && this.v == bVar.v && Intrinsics.e(this.w, bVar.w) && this.x == bVar.x && this.y == bVar.y && this.z == bVar.z && this.A == bVar.A && this.B == bVar.B && this.C == bVar.C && this.D == bVar.D && Intrinsics.e(this.E, bVar.E) && this.F.equals(bVar.F) && this.G.equals(bVar.G) && Intrinsics.e(this.H, bVar.H) && this.I == bVar.I && Intrinsics.e(this.J, bVar.J) && Intrinsics.e(this.K, bVar.K) && Intrinsics.e(this.L, bVar.L) && Intrinsics.e(this.M, bVar.M) && this.N.equals(bVar.N) && Intrinsics.e(this.O, bVar.O) && this.P == bVar.P;
        }
        return false;
    }

    public final int hashCode() {
        List list = this.f81613a;
        int iB = l.b(this.b, (list == null ? 0 : list.hashCode()) * 31, 31);
        String str = this.f81614c;
        int iA = n0.a(this.f81615d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f81616e;
        int iHashCode = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f81617f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f81618g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f81619h;
        int iHashCode4 = (this.f81620i.hashCode() + ((iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        String str6 = this.f81621j;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f81622k;
        int iA2 = n0.a(this.f81623l, (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        DoTextInfoV2 doTextInfoV2 = this.f81624m;
        int iHashCode6 = (iA2 + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        RatingAssetBracket ratingAssetBracket = this.q;
        int iHashCode10 = (iHashCode9 + (ratingAssetBracket == null ? 0 : ratingAssetBracket.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.r;
        int iHashCode11 = (this.t.hashCode() + ((this.s.hashCode() + ((iHashCode10 + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31)) * 31;
        OutletTimingData outletTimingData = this.u;
        int iHashCode12 = (iHashCode11 + (outletTimingData == null ? 0 : outletTimingData.hashCode())) * 31;
        MastHeadEntityType mastHeadEntityType = this.v;
        int iHashCode13 = (iHashCode12 + (mastHeadEntityType == null ? 0 : mastHeadEntityType.hashCode())) * 31;
        String str11 = this.w;
        int iHashCode14 = (this.D.hashCode() + ((this.C.hashCode() + ((this.B.hashCode() + ((this.A.hashCode() + ((this.z.hashCode() + w.c(w.c((iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.x), 31, this.y)) * 31)) * 31)) * 31)) * 31)) * 31;
        ObservableBoolean observableBoolean = this.E;
        int iHashCode15 = (this.G.hashCode() + ((this.F.hashCode() + ((iHashCode14 + (observableBoolean == null ? 0 : observableBoolean.hashCode())) * 31)) * 31)) * 31;
        Integer num = this.H;
        int iC = w.c((iHashCode15 + (num == null ? 0 : num.hashCode())) * 31, 31, this.I);
        in.swiggy.android.dls.imageloading.e eVar2 = this.J;
        int iHashCode16 = (iC + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.K;
        int iHashCode17 = (iHashCode16 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31;
        String str12 = this.L;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.M;
        int iHashCode19 = (this.N.hashCode() + ((iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31)) * 31;
        Boolean bool = this.O;
        return this.P.hashCode() + ((iHashCode19 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntityMastHeadDataModel(imageDataList=");
        sb.append(this.f81613a);
        sb.append(", autoScrollDuration=");
        sb.append(this.b);
        sb.append(", restaurantName=");
        sb.append(this.f81614c);
        sb.append(", titleV2=");
        sb.append(this.f81615d);
        sb.append(", distance=");
        androidx.compose.ui.unit.a.z(sb, this.f81616e, ", addressInfo=", this.f81617f, ", navigationUrl=");
        androidx.compose.ui.unit.a.z(sb, this.f81618g, ", vegClassifier=", this.f81619h, ", isDialerVisible=");
        k.A(sb, this.f81620i, ", cuisineInfo=", this.f81621j, ", costInfo=");
        sb.append(this.f81622k);
        sb.append(", status=");
        sb.append(this.f81623l);
        sb.append(", message=");
        sb.append(this.f81624m);
        sb.append(", ratingValue=");
        sb.append(this.n);
        sb.append(", userCountRatings=");
        androidx.compose.ui.unit.a.z(sb, this.o, ", ratingStyle=", this.p, ", ratingAssetBracket=");
        sb.append(this.q);
        sb.append(", ratingImageData=");
        sb.append(this.r);
        sb.append(", rxShortInfoStyle=");
        sb.append(this.s);
        sb.append(", rxMastheadStyle=");
        sb.append(this.t);
        sb.append(", outletTimingData=");
        sb.append(this.u);
        sb.append(", mastHeadEntityType=");
        sb.append(this.v);
        sb.append(", secondaryText=");
        androidx.compose.ui.unit.a.A(sb, this.w, ", isEvents=", this.x, ", enableParallax=");
        sb.append(this.y);
        sb.append(", showOutletTiming=");
        sb.append(this.z);
        sb.append(", showAdditionalInfoHalfCard=");
        sb.append(this.A);
        sb.append(", galleryClick=");
        sb.append(this.B);
        sb.append(", videoMuteClick=");
        sb.append(this.C);
        sb.append(", addressChevronClick=");
        sb.append(this.D);
        sb.append(", viewVisibilityEvent=");
        sb.append(this.E);
        sb.append(", locationInfo=");
        sb.append(this.F);
        sb.append(", timingInfo=");
        sb.append(this.G);
        sb.append(", statusBarHeight=");
        sb.append(this.H);
        sb.append(", isDarkTheme=");
        sb.append(this.I);
        sb.append(", callIcon=");
        sb.append(this.J);
        sb.append(", directionIcon=");
        sb.append(this.K);
        sb.append(", addressChevronIcon=");
        sb.append(this.L);
        sb.append(", distanceAndAddress=");
        sb.append(this.M);
        sb.append(", callOutData=");
        sb.append(this.N);
        sb.append(", hasCallOutData=");
        sb.append(this.O);
        sb.append(", onCallOutAnimationPlayed=");
        sb.append(this.P);
        sb.append(")");
        return sb.toString();
    }
}
