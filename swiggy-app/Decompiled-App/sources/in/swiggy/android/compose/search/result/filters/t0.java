package in.swiggy.android.compose.search.result.filters;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36828a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f36833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f36834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f36835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f36836j;

    public t0(boolean z, String str, int i2, int i3, boolean z2, boolean z3, boolean z4, float f2, boolean z5, in.swiggy.android.dls.imageloading.a aVar) {
        aVar.getClass();
        this.f36828a = z;
        this.b = str;
        this.f36829c = i2;
        this.f36830d = i3;
        this.f36831e = z2;
        this.f36832f = z3;
        this.f36833g = z4;
        this.f36834h = f2;
        this.f36835i = z5;
        this.f36836j = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f36828a == t0Var.f36828a && this.b.equals(t0Var.b) && this.f36829c == t0Var.f36829c && this.f36830d == t0Var.f36830d && this.f36831e == t0Var.f36831e && this.f36832f == t0Var.f36832f && this.f36833g == t0Var.f36833g && Float.compare(this.f36834h, t0Var.f36834h) == 0 && this.f36835i == t0Var.f36835i && Intrinsics.e(this.f36836j, t0Var.f36836j);
    }

    public final int hashCode() {
        return this.f36836j.hashCode() + defpackage.w.c(a1.c(this.f36834h, defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f36830d, androidx.camera.camera2.internal.l.b(this.f36829c, defpackage.w.b(Boolean.hashCode(this.f36828a) * 31, 31, this.b), 31), 31), 31, this.f36831e), 31, this.f36832f), 31, this.f36833g), 31), 31, this.f36835i);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("SearchSmartFilterPMMState(visible=", ", imageUrl=", this.b, this.f36828a, ", imageHeightPx=");
        androidx.camera.camera2.internal.l.B(this.f36829c, this.f36830d, ", backgroundHeightPx=", ", showBackground=", sbH);
        com.airbnb.lottie.compose.a.A(sbH, this.f36831e, ", animateDismissal=", this.f36832f, ", isFadeInComplete=");
        sbH.append(this.f36833g);
        sbH.append(", facetAlphaOverride=");
        sbH.append(this.f36834h);
        sbH.append(", canDismiss=");
        sbH.append(this.f36835i);
        sbH.append(", imageBuilder=");
        sbH.append(this.f36836j);
        sbH.append(")");
        return sbH.toString();
    }
}
