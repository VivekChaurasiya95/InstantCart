package in.swiggy.android.composer.feature.onboarding.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38119a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38121d;

    public d(String str, String str2, String str3, String str4) {
        this.f38119a = str;
        this.b = str2;
        this.f38120c = str3;
        this.f38121d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f38119a, dVar.f38119a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f38120c, dVar.f38120c) && Intrinsics.e(this.f38121d, dVar.f38121d);
    }

    public final int hashCode() {
        String str = this.f38119a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38120c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f38121d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return l.w(w.w("Offer(title=", this.f38119a, ", subTitle=", this.b, ", prefixOfferText="), this.f38120c, ", couponCode=", this.f38121d, ")");
    }
}
