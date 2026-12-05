package in.swiggy.android.composer.feature.referral.data;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38285a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f38287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.referral.k f38288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f38290g = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(13));

    public v(String str, String str2, String str3, k kVar, in.swiggy.android.referral.k kVar2) {
        this.f38285a = str;
        this.b = str2;
        this.f38286c = str3;
        this.f38287d = kVar;
        this.f38288e = kVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            return Intrinsics.e(this.f38285a, vVar.f38285a) && Intrinsics.e(this.b, vVar.b) && Intrinsics.e(this.f38286c, vVar.f38286c) && this.f38287d.equals(vVar.f38287d) && this.f38288e == vVar.f38288e;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f38285a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38286c;
        return this.f38288e.hashCode() + ((this.f38287d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ReferralErrorState(title=", this.f38285a, ", subtitle=", this.b, ", imageId=");
        sbW.append(this.f38286c);
        sbW.append(", cta=");
        sbW.append(this.f38287d);
        sbW.append(", logImpressionEvent=");
        sbW.append(this.f38288e);
        sbW.append(")");
        return sbW.toString();
    }
}
