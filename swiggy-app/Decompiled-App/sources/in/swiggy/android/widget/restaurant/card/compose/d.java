package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76825a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76826c;

    public d(boolean z, String str, String str2) {
        this.f76825a = z;
        this.b = str;
        this.f76826c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f76825a == dVar.f76825a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f76826c, dVar.f76826c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f76825a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f76826c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("ExpressLottieUiModel(isEligible=", ", url=", this.b, this.f76825a, ", dynamicKey="), this.f76826c, ")");
    }
}
