package in.swiggy.android.widget.cart.crouton.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f69174a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f69176d;

    public d(androidx.compose.ui.text.h hVar, String str, String str2, f fVar) {
        this.f69174a = hVar;
        this.b = str;
        this.f69175c = str2;
        this.f69176d = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f69174a.equals(dVar.f69174a) && this.b.equals(dVar.b) && Intrinsics.e(this.f69175c, dVar.f69175c) && Intrinsics.e(this.f69176d, dVar.f69176d);
    }

    public final int hashCode() {
        int iB = w.b(this.f69174a.hashCode() * 31, 31, this.b);
        String str = this.f69175c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        f fVar = this.f69176d;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "CartCroutonCouponLessNudgeState(text=" + ((Object) this.f69174a) + ", ctaText=" + this.b + ", ctaLink=" + this.f69175c + ", image=" + this.f69176d + ")";
    }
}
