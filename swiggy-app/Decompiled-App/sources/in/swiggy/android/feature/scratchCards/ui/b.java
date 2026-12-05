package in.swiggy.android.feature.scratchCards.ui;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50103a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f50103a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f50103a, bVar.f50103a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f50103a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("OnClaim(ctaLink=", this.f50103a, ", couponCode=", this.b, ")");
    }
}
