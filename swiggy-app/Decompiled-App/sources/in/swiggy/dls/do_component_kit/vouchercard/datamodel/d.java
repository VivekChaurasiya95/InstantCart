package in.swiggy.dls.do_component_kit.vouchercard.datamodel;

import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dochatbot.viewmodels.f;
import in.swiggy.android.dovoucher.viewmodels.h;
import in.swiggy.android.dovoucher.viewmodels.i;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.model.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public final String A;
    public final in.swiggy.android.dls.imageloading.e B;
    public final String C;
    public final h D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f83300a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f83301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f83302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f83303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f83304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DoTextInfoV2 f83305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f83306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f83308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f83310l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f83311m;
    public final f n;
    public final h o;
    public final ObservableInt p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final w t;
    public final boolean u;
    public final String v;
    public final ExpiryTimerDataModel w;
    public final Boolean x;
    public final Boolean y;
    public final DoTextInfoV2 z;

    public d(Boolean bool, double d2, double d3, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, Boolean bool2, DoTextInfoV2 doTextInfoV4, String str, in.swiggy.android.dls.imageloading.e eVar, g gVar, in.swiggy.android.dls.imageloading.e eVar2, i iVar, i iVar2, f fVar, h hVar, ObservableInt observableInt, ObservableField observableField, ObservableField observableField2, ObservableField observableField3, w wVar, boolean z, String str2, ExpiryTimerDataModel expiryTimerDataModel, Boolean bool3, Boolean bool4, DoTextInfoV2 doTextInfoV5, String str3, in.swiggy.android.dls.imageloading.e eVar3, String str4, h hVar2) {
        this.f83300a = bool;
        this.b = d2;
        this.f83301c = d3;
        this.f83302d = doTextInfoV2;
        this.f83303e = doTextInfoV3;
        this.f83304f = bool2;
        this.f83305g = doTextInfoV4;
        this.f83306h = str;
        this.f83307i = eVar;
        this.f83308j = gVar;
        this.f83309k = eVar2;
        this.f83310l = iVar;
        this.f83311m = iVar2;
        this.n = fVar;
        this.o = hVar;
        this.p = observableInt;
        this.q = observableField;
        this.r = observableField2;
        this.s = observableField3;
        this.t = wVar;
        this.u = z;
        this.v = str2;
        this.w = expiryTimerDataModel;
        this.x = bool3;
        this.y = bool4;
        this.z = doTextInfoV5;
        this.A = str3;
        this.B = eVar3;
        this.C = str4;
        this.D = hVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f83300a.equals(dVar.f83300a) && Double.compare(this.b, dVar.b) == 0 && Double.compare(this.f83301c, dVar.f83301c) == 0 && this.f83302d.equals(dVar.f83302d) && this.f83303e.equals(dVar.f83303e) && Intrinsics.e(this.f83304f, dVar.f83304f) && this.f83305g.equals(dVar.f83305g) && Intrinsics.e(this.f83306h, dVar.f83306h) && Intrinsics.e(this.f83307i, dVar.f83307i) && this.f83308j.equals(dVar.f83308j) && Intrinsics.e(this.f83309k, dVar.f83309k) && this.f83310l == dVar.f83310l && this.f83311m == dVar.f83311m && this.n == dVar.n && this.o == dVar.o && Intrinsics.e(this.p, dVar.p) && Intrinsics.e(this.q, dVar.q) && Intrinsics.e(this.r, dVar.r) && Intrinsics.e(this.s, dVar.s) && this.t.equals(dVar.t) && this.u == dVar.u && Intrinsics.e(this.v, dVar.v) && Intrinsics.e(this.w, dVar.w) && this.x.equals(dVar.x) && this.y.equals(dVar.y) && Intrinsics.e(this.z, dVar.z) && Intrinsics.e(this.A, dVar.A) && Intrinsics.e(this.B, dVar.B) && Intrinsics.e(this.C, dVar.C) && this.D == dVar.D;
        }
        return false;
    }

    public final int hashCode() {
        int iC = defpackage.w.c(n0.a(this.f83303e, n0.a(this.f83302d, a1.b(this.f83301c, a1.b(this.b, this.f83300a.hashCode() * 31, 31), 31), 31), 31), 31, true);
        Boolean bool = this.f83304f;
        int iA = n0.a(this.f83305g, (iC + (bool == null ? 0 : bool.hashCode())) * 31, 31);
        String str = this.f83306h;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f83307i;
        int iHashCode2 = (this.f83308j.hashCode() + ((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f83309k;
        int iHashCode3 = (this.o.hashCode() + ((this.n.hashCode() + ((this.f83311m.hashCode() + ((this.f83310l.hashCode() + ((iHashCode2 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        ObservableInt observableInt = this.p;
        int iHashCode4 = (iHashCode3 + (observableInt == null ? 0 : observableInt.hashCode())) * 31;
        ObservableField observableField = this.q;
        int iHashCode5 = (iHashCode4 + (observableField == null ? 0 : observableField.hashCode())) * 31;
        ObservableField observableField2 = this.r;
        int iHashCode6 = (iHashCode5 + (observableField2 == null ? 0 : observableField2.hashCode())) * 31;
        ObservableField observableField3 = this.s;
        int iC2 = defpackage.w.c((this.t.hashCode() + ((iHashCode6 + (observableField3 == null ? 0 : observableField3.hashCode())) * 31)) * 31, 31, this.u);
        String str2 = this.v;
        int iHashCode7 = (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ExpiryTimerDataModel expiryTimerDataModel = this.w;
        int iHashCode8 = (this.y.hashCode() + ((this.x.hashCode() + ((iHashCode7 + (expiryTimerDataModel == null ? 0 : expiryTimerDataModel.hashCode())) * 31)) * 31)) * 31;
        DoTextInfoV2 doTextInfoV2 = this.z;
        int iHashCode9 = (iHashCode8 + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        String str3 = this.A;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.B;
        int iHashCode11 = (iHashCode10 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31;
        String str4 = this.C;
        return this.D.hashCode() + ((iHashCode11 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoucherCardDataModel(isOutOfStock=");
        sb.append(this.f83300a);
        sb.append(", mrp=");
        sb.append(this.b);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", offerPrice=", this.f83301c, ", vendorName=");
        sb.append(this.f83302d);
        sb.append(", distance=");
        sb.append(this.f83303e);
        sb.append(", useInlineDietaryIcon=true, showBrandInfo=");
        sb.append(this.f83304f);
        sb.append(", dishItem=");
        sb.append(this.f83305g);
        sb.append(", rating=");
        sb.append(this.f83306h);
        sb.append(", heroImage=");
        sb.append(this.f83307i);
        sb.append(", heroImageDimensions=");
        sb.append(this.f83308j);
        sb.append(", brandLogo=");
        sb.append(this.f83309k);
        sb.append(", onIncrementClick=");
        sb.append(this.f83310l);
        sb.append(", onDecrementClick=");
        sb.append(this.f83311m);
        sb.append(", onCartClick=");
        sb.append(this.n);
        sb.append(", onCardClick=");
        sb.append(this.o);
        sb.append(", quantityObservable=");
        sb.append(this.p);
        sb.append(", maxLimitMessageObservable=");
        sb.append(this.q);
        sb.append(", minLimitMessageObservable=");
        sb.append(this.r);
        sb.append(", soldOutToastMessageObservable=");
        sb.append(this.s);
        sb.append(", buttonSizeV2=");
        sb.append(this.t);
        sb.append(", hideAddButton=");
        sb.append(this.u);
        sb.append(", outOfStockLabel=");
        sb.append(this.v);
        sb.append(", expiryTimer=");
        sb.append(this.w);
        sb.append(", isVeg=");
        a1.z(sb, this.x, ", isNonVeg=", this.y, ", badgeText=");
        sb.append(this.z);
        sb.append(", badgeBackgroundColor=");
        sb.append(this.A);
        sb.append(", badgeIcon=");
        sb.append(this.B);
        sb.append(", voucherCardRating=");
        sb.append(this.C);
        sb.append(", onTimerExpired=");
        sb.append(this.D);
        sb.append(")");
        return sb.toString();
    }
}
