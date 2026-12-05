package in.swiggy.android.overlays.trackCrouton;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61482a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f61488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f61489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f61490j;

    public f(boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f61482a = z;
        this.b = z2;
        this.f61483c = z3;
        this.f61484d = str;
        this.f61485e = z4;
        this.f61486f = z5;
        this.f61487g = z6;
        this.f61488h = z7;
        this.f61489i = z8;
        this.f61490j = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f61482a == fVar.f61482a && this.b == fVar.b && this.f61483c == fVar.f61483c && Intrinsics.e(this.f61484d, fVar.f61484d) && this.f61485e == fVar.f61485e && this.f61486f == fVar.f61486f && this.f61487g == fVar.f61487g && this.f61488h == fVar.f61488h && this.f61489i == fVar.f61489i && this.f61490j == fVar.f61490j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61490j) + w.c(w.c(w.c(w.c(w.c(w.b(w.c(w.c(Boolean.hashCode(this.f61482a) * 31, 31, this.b), 31, this.f61483c), 31, this.f61484d), 31, this.f61485e), 31, this.f61486f), 31, this.f61487g), 31, this.f61488h), 31, this.f61489i);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("VisibilityConditions(shouldVisible=", ", shouldVisibleDash=", ", shouldVisibleGifting=", this.f61482a, this.b);
        androidx.compose.ui.unit.a.B(sbQ, this.f61483c, ", bottomBarTab=", this.f61484d, ", loggedIn=");
        com.airbnb.lottie.compose.a.A(sbQ, this.f61485e, ", splashEnded=", this.f61486f, ", isInstamartCartCroutonVisible=");
        com.airbnb.lottie.compose.a.A(sbQ, this.f61487g, ", isGiftingCartCroutonVisible=", this.f61488h, ", isLocalCartVisible=");
        return k.k(sbQ, this.f61489i, ", isHomeOrFoodPage=", this.f61490j, ")");
    }
}
