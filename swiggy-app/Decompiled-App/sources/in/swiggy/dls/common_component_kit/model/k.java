package in.swiggy.dls.common_component_kit.model;

import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {
    public final String A;
    public final DoTextInfoV2 B;
    public final TextColor C;
    public final Integer D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f79659a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f79663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f79664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f79665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f79666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f79668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f79669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CornerRadius f79670m;
    public final c n;
    public final c o;
    public final Boolean p;
    public final String q;
    public final FloatyWidgetPosition r;
    public final FloatyWidgetPosition s;
    public final CreativePositionInfo t;
    public final Function1 u;
    public final NudgeVariant v;
    public final l w;
    public final a x;
    public final boolean y;
    public final DoTextInfoV2 z;

    public k(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, in.swiggy.android.dls.imageloading.e eVar3, Boolean bool, g gVar, g gVar2, g gVar3, String str, i iVar, String str2, CornerRadius cornerRadius, c cVar, c cVar2, Boolean bool2, String str3, FloatyWidgetPosition floatyWidgetPosition, FloatyWidgetPosition floatyWidgetPosition2, CreativePositionInfo creativePositionInfo, Function1 function1, NudgeVariant nudgeVariant, l lVar, a aVar, boolean z, DoTextInfoV2 doTextInfoV4, String str4, DoTextInfoV2 doTextInfoV5, TextColor textColor, Integer num) {
        nudgeVariant.getClass();
        this.f79659a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f79660c = eVar;
        this.f79661d = eVar2;
        this.f79662e = eVar3;
        this.f79663f = bool;
        this.f79664g = gVar;
        this.f79665h = gVar2;
        this.f79666i = gVar3;
        this.f79667j = str;
        this.f79668k = iVar;
        this.f79669l = str2;
        this.f79670m = cornerRadius;
        this.n = cVar;
        this.o = cVar2;
        this.p = bool2;
        this.q = str3;
        this.r = floatyWidgetPosition;
        this.s = floatyWidgetPosition2;
        this.t = creativePositionInfo;
        this.u = function1;
        this.v = nudgeVariant;
        this.w = lVar;
        this.x = aVar;
        this.y = z;
        this.z = doTextInfoV4;
        this.A = str4;
        this.B = doTextInfoV5;
        this.C = textColor;
        this.D = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f79659a.equals(kVar.f79659a) && this.b.equals(kVar.b) && Intrinsics.e(this.f79660c, kVar.f79660c) && Intrinsics.e(this.f79661d, kVar.f79661d) && Intrinsics.e(this.f79662e, kVar.f79662e) && this.f79663f.equals(kVar.f79663f) && this.f79664g.equals(kVar.f79664g) && this.f79665h.equals(kVar.f79665h) && this.f79666i.equals(kVar.f79666i) && Intrinsics.e(this.f79667j, kVar.f79667j) && this.f79668k.equals(kVar.f79668k) && Intrinsics.e(this.f79669l, kVar.f79669l) && this.f79670m.equals(kVar.f79670m) && this.n.equals(kVar.n) && this.o.equals(kVar.o) && Intrinsics.e(this.p, kVar.p) && Intrinsics.e(this.q, kVar.q) && this.r == kVar.r && this.s == kVar.s && this.t == kVar.t && this.u.equals(kVar.u) && this.v == kVar.v && Intrinsics.e(this.w, kVar.w) && Intrinsics.e(this.x, kVar.x) && this.y == kVar.y && Intrinsics.e(this.z, kVar.z) && Intrinsics.e(this.A, kVar.A) && Intrinsics.e(this.B, kVar.B) && this.C == kVar.C && Intrinsics.e(this.D, kVar.D);
    }

    public final int hashCode() {
        int iA = n0.a(this.b, this.f79659a.hashCode() * 31, 31);
        in.swiggy.android.dls.imageloading.e eVar = this.f79660c;
        int iHashCode = (iA + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f79661d;
        int iHashCode2 = (iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.f79662e;
        int iHashCode3 = (this.f79666i.hashCode() + ((this.f79665h.hashCode() + ((this.f79664g.hashCode() + ((this.f79663f.hashCode() + ((iHashCode2 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f79667j;
        int iHashCode4 = (this.f79668k.hashCode() + ((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f79669l;
        int iHashCode5 = (this.o.hashCode() + ((this.n.hashCode() + ((this.f79670m.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.p;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.q;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FloatyWidgetPosition floatyWidgetPosition = this.r;
        int iHashCode8 = (iHashCode7 + (floatyWidgetPosition == null ? 0 : floatyWidgetPosition.hashCode())) * 31;
        FloatyWidgetPosition floatyWidgetPosition2 = this.s;
        int iHashCode9 = (iHashCode8 + (floatyWidgetPosition2 == null ? 0 : floatyWidgetPosition2.hashCode())) * 31;
        CreativePositionInfo creativePositionInfo = this.t;
        int iHashCode10 = (this.v.hashCode() + androidx.activity.a.b((iHashCode9 + (creativePositionInfo == null ? 0 : creativePositionInfo.hashCode())) * 31, 31, this.u)) * 31;
        l lVar = this.w;
        int iHashCode11 = (iHashCode10 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        a aVar = this.x;
        int iC = w.c((iHashCode11 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.y);
        DoTextInfoV2 doTextInfoV2 = this.z;
        int iHashCode12 = (iC + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        String str4 = this.A;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV3 = this.B;
        int iHashCode14 = (iHashCode13 + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        TextColor textColor = this.C;
        int iHashCode15 = (iHashCode14 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        Integer num = this.D;
        return iHashCode15 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "NudgeCallOutDataModel(info=" + this.f79659a + ", subInfo=" + this.b + ", infoImageData=" + this.f79660c + ", subInfoImageData=" + this.f79661d + ", backgroundImageData=" + this.f79662e + ", showChevron=" + this.f79663f + ", backgroundDimension=" + this.f79664g + ", infoIconDimension=" + this.f79665h + ", subInfoIconDimension=" + this.f79666i + ", backgroundColor=" + this.f79667j + ", backgroundGradientColor=" + this.f79668k + ", defaultBackgroundColor=" + this.f79669l + ", cornerRadius=" + this.f79670m + ", cta=" + this.n + ", secondaryCta=" + this.o + ", textIconSeparator=" + this.p + ", chevronColor=" + this.q + ", infoIconPosition=" + this.r + ", subInfoIconPosition=" + this.s + ", chevronPosition=" + this.t + ", onNudgeClick=" + this.u + ", variant=" + this.v + ", margin=" + this.w + ", autoHide=" + this.x + ", applyTopMarginOffset=" + this.y + ", description=" + this.z + ", infoLottieUrl=" + this.A + ", ctaText=" + this.B + ", ctaBgColor=" + this.C + ", backgroundColorAttr=" + this.D + ")";
    }
}
