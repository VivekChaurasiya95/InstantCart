package in.swiggy.android.partialcart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61698a;
    public final String b;

    public p(String str, String str2) {
        this.f61698a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f61698a, pVar.f61698a) && this.b.equals(pVar.b);
    }

    public final int hashCode() {
        String str = this.f61698a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("AipRestaurantClosingPillState(message=", this.f61698a, ", timerText=", this.b, ")");
    }
}
