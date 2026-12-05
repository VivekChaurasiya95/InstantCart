package in.swiggy.dls.do_component_kit.vouchercard.datamodel;

import defpackage.w;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.model.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83281a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExpiryTimerDataModel f83283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f83284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DoTextInfoV2 f83287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f83288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DoTextInfoV2 f83289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DoTextInfoV2 f83290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f83291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f83292m;
    public final h n;
    public final String o;
    public final in.swiggy.android.dovoucher.viewmodels.c p;
    public final in.swiggy.android.dovoucher.viewmodels.c q;
    public final int r;

    public a(in.swiggy.android.dls.imageloading.e eVar, g gVar, in.swiggy.android.dls.imageloading.e eVar2, ExpiryTimerDataModel expiryTimerDataModel, DoTextInfoV2 doTextInfoV2, String str, in.swiggy.android.dls.imageloading.e eVar3, DoTextInfoV2 doTextInfoV3, String str2, DoTextInfoV2 doTextInfoV4, DoTextInfoV2 doTextInfoV5, boolean z, boolean z2, h hVar, String str3, in.swiggy.android.dovoucher.viewmodels.c cVar, in.swiggy.android.dovoucher.viewmodels.c cVar2, int i2) {
        this.f83281a = eVar;
        this.b = gVar;
        this.f83282c = eVar2;
        this.f83283d = expiryTimerDataModel;
        this.f83284e = doTextInfoV2;
        this.f83285f = str;
        this.f83286g = eVar3;
        this.f83287h = doTextInfoV3;
        this.f83288i = str2;
        this.f83289j = doTextInfoV4;
        this.f83290k = doTextInfoV5;
        this.f83291l = z;
        this.f83292m = z2;
        this.n = hVar;
        this.o = str3;
        this.p = cVar;
        this.q = cVar2;
        this.r = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f83281a, aVar.f83281a) && this.b.equals(aVar.b) && Intrinsics.e(this.f83282c, aVar.f83282c) && Intrinsics.e(this.f83283d, aVar.f83283d) && Intrinsics.e(this.f83284e, aVar.f83284e) && Intrinsics.e(this.f83285f, aVar.f83285f) && Intrinsics.e(this.f83286g, aVar.f83286g) && Intrinsics.e(this.f83287h, aVar.f83287h) && Intrinsics.e(this.f83288i, aVar.f83288i) && Intrinsics.e(this.f83289j, aVar.f83289j) && Intrinsics.e(this.f83290k, aVar.f83290k) && this.f83291l == aVar.f83291l && this.f83292m == aVar.f83292m && this.n.equals(aVar.n) && Intrinsics.e(this.o, aVar.o) && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f83281a;
        int iHashCode = (this.b.hashCode() + ((eVar == null ? 0 : eVar.hashCode()) * 31)) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f83282c;
        int iHashCode2 = (iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        ExpiryTimerDataModel expiryTimerDataModel = this.f83283d;
        int iHashCode3 = (iHashCode2 + (expiryTimerDataModel == null ? 0 : expiryTimerDataModel.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV2 = this.f83284e;
        int iHashCode4 = (iHashCode3 + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        String str = this.f83285f;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.f83286g;
        int iHashCode6 = (iHashCode5 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV3 = this.f83287h;
        int iHashCode7 = (iHashCode6 + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        String str2 = this.f83288i;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV4 = this.f83289j;
        int iHashCode9 = (iHashCode8 + (doTextInfoV4 == null ? 0 : doTextInfoV4.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV5 = this.f83290k;
        int iHashCode10 = (this.n.hashCode() + w.c(w.c((iHashCode9 + (doTextInfoV5 == null ? 0 : doTextInfoV5.hashCode())) * 31, 31, this.f83291l), 31, this.f83292m)) * 31;
        String str3 = this.o;
        return Integer.hashCode(this.r) + ((this.q.hashCode() + ((this.p.hashCode() + ((iHashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DineCashVoucherCardDataModel(heroImage=" + this.f83281a + ", heroImageDimensions=" + this.b + ", categoryIcon=" + this.f83282c + ", expiryTimer=" + this.f83283d + ", badgeText=" + this.f83284e + ", badgeBackgroundColor=" + this.f83285f + ", badgeIcon=" + this.f83286g + ", title=" + this.f83287h + ", rating=" + this.f83288i + ", offerHeading=" + this.f83289j + ", subtext=" + this.f83290k + ", isGrayscale=" + this.f83291l + ", showContentDivider=" + this.f83292m + ", footerState=" + this.n + ", backgroundColor=" + this.o + ", onCardClick=" + this.p + ", onTimerExpired=" + this.q + ", heroImagePlaceholderResId=" + this.r + ")";
    }
}
