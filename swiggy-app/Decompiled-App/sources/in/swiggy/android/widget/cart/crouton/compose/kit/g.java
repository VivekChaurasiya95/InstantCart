package in.swiggy.android.widget.cart.crouton.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69179a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69181d;

    public g(String str, f fVar, String str2, String str3) {
        this.f69179a = str;
        this.b = fVar;
        this.f69180c = str2;
        this.f69181d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f69179a.equals(gVar.f69179a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f69180c, gVar.f69180c) && Intrinsics.e(this.f69181d, gVar.f69181d);
    }

    public final int hashCode() {
        int iHashCode = this.f69179a.hashCode() * 31;
        f fVar = this.b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str = this.f69180c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69181d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartCroutonOfferToastState(text=");
        sb.append(this.f69179a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", ctaText=");
        return androidx.camera.camera2.internal.l.w(sb, this.f69180c, ", ctaLink=", this.f69181d, ")");
    }
}
