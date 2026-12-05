package in.swiggy.android.widget.commons.mediapolicy;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69592a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f69593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69594d;

    public /* synthetic */ c(int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i2 & 1) == 0) {
            this.f69592a = false;
        } else {
            this.f69592a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f69593c = false;
        } else {
            this.f69593c = z3;
        }
        if ((i2 & 8) == 0) {
            this.f69594d = false;
        } else {
            this.f69594d = z4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f69592a == cVar.f69592a && this.b == cVar.b && this.f69593c == cVar.f69593c && this.f69594d == cVar.f69594d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f69594d) + w.c(w.c(Boolean.hashCode(this.f69592a) * 31, 31, this.b), 31, this.f69593c);
    }

    public final String toString() {
        return k.k(x0.q("ImAnimationGDConfig(imShimmerOptimizationEnabled=", ", isContextualListOptimizationEnabled=", ", isCroutonOptimizationEnabled=", this.f69592a, this.b), this.f69593c, ", isBrowsablePdpOptimizationEnabled=", this.f69594d, ")");
    }

    public c() {
        this.f69592a = false;
        this.b = false;
        this.f69593c = false;
        this.f69594d = false;
    }
}
