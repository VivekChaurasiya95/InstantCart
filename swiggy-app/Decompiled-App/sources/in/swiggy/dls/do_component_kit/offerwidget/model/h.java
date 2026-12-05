package in.swiggy.dls.do_component_kit.offerwidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82995a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f82996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f83000g;

    public /* synthetic */ h(String str, String str2, k kVar, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, in.swiggy.android.dls.imageloading.e eVar3, int i2) {
        this(str, str2, (i2 & 4) != 0 ? null : kVar, (i2 & 8) != 0 ? null : eVar, (i2 & 16) != 0 ? null : eVar2, (i2 & 32) != 0 ? null : eVar3, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f82995a, hVar.f82995a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f82996c, hVar.f82996c) && Intrinsics.e(this.f82997d, hVar.f82997d) && Intrinsics.e(this.f82998e, hVar.f82998e) && Intrinsics.e(this.f82999f, hVar.f82999f) && this.f83000g == hVar.f83000g;
    }

    public final int hashCode() {
        int iB = w.b(this.f82995a.hashCode() * 31, 31, this.b);
        k kVar = this.f82996c;
        int iHashCode = (iB + (kVar == null ? 0 : kVar.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f82997d;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f82998e;
        int iHashCode3 = (iHashCode2 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar3 = this.f82999f;
        return Boolean.hashCode(this.f83000g) + ((iHashCode3 + (eVar3 != null ? eVar3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OfferTabData(tabId=", this.f82995a, ", title=", this.b, ", tabStyle=");
        sbW.append(this.f82996c);
        sbW.append(", selectedImageData=");
        sbW.append(this.f82997d);
        sbW.append(", unselectedImageData=");
        sbW.append(this.f82998e);
        sbW.append(", disabledImageData=");
        sbW.append(this.f82999f);
        sbW.append(", isDisabled=");
        return w.q(sbW, this.f83000g, ")");
    }

    public h(String str, String str2, k kVar, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, in.swiggy.android.dls.imageloading.e eVar3, boolean z) {
        str.getClass();
        str2.getClass();
        this.f82995a = str;
        this.b = str2;
        this.f82996c = kVar;
        this.f82997d = eVar;
        this.f82998e = eVar2;
        this.f82999f = eVar3;
        this.f83000g = z;
    }
}
