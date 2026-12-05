package in.swiggy.dls.do_component_kit.vouchercard.datamodel;

import defpackage.w;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends h {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f83293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f83295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f83296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f83297g;

    public b(String str, DoTextInfoV2 doTextInfoV2, in.swiggy.android.dls.imageloading.e eVar, DoTextInfoV2 doTextInfoV3, boolean z, String str2) {
        this.b = str;
        this.f83293c = doTextInfoV2;
        this.f83294d = eVar;
        this.f83295e = doTextInfoV3;
        this.f83296f = z;
        this.f83297g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f83293c, bVar.f83293c) && Intrinsics.e(this.f83294d, bVar.f83294d) && Intrinsics.e(this.f83295e, bVar.f83295e) && this.f83296f == bVar.f83296f && Intrinsics.e(this.f83297g, bVar.f83297g);
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DoTextInfoV2 doTextInfoV2 = this.f83293c;
        int iHashCode2 = (iHashCode + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f83294d;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        DoTextInfoV2 doTextInfoV3 = this.f83295e;
        int iC = w.c((iHashCode3 + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31, 31, this.f83296f);
        String str2 = this.f83297g;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "Active(strikePrice=" + this.b + ", dineCashPriceText=" + this.f83293c + ", dineCashPriceIcon=" + this.f83294d + ", insufficientBalanceText=" + this.f83295e + ", showGetButton=" + this.f83296f + ", getButtonLabel=" + this.f83297g + ")";
    }
}
