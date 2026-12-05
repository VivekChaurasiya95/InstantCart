package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f36126a;
    public final e1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.search.query.compose.q f36128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.n f36130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.veg.f f36131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f36132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f36133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f36134j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f36135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f36136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f36137m;
    public final in.swiggy.android.compose.search.result.loading.g n;
    public final boolean o;
    public final boolean p;

    public p0(z0 z0Var, e1 e1Var, boolean z, in.swiggy.android.search.query.compose.q qVar, boolean z2, in.swiggy.android.compose.search.result.overlays.n nVar, in.swiggy.android.compose.search.result.veg.f fVar, String str, String str2, String str3, long j2, String str4, boolean z3, in.swiggy.android.compose.search.result.loading.g gVar, boolean z4, boolean z5) {
        z0Var.getClass();
        e1Var.getClass();
        qVar.getClass();
        nVar.getClass();
        fVar.getClass();
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f36126a = z0Var;
        this.b = e1Var;
        this.f36127c = z;
        this.f36128d = qVar;
        this.f36129e = z2;
        this.f36130f = nVar;
        this.f36131g = fVar;
        this.f36132h = str;
        this.f36133i = str2;
        this.f36134j = str3;
        this.f36135k = j2;
        this.f36136l = str4;
        this.f36137m = z3;
        this.n = gVar;
        this.o = z4;
        this.p = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.e(this.f36126a, p0Var.f36126a) && Intrinsics.e(this.b, p0Var.b) && this.f36127c == p0Var.f36127c && Intrinsics.e(this.f36128d, p0Var.f36128d) && this.f36129e == p0Var.f36129e && Intrinsics.e(this.f36130f, p0Var.f36130f) && Intrinsics.e(this.f36131g, p0Var.f36131g) && Intrinsics.e(this.f36132h, p0Var.f36132h) && Intrinsics.e(this.f36133i, p0Var.f36133i) && Intrinsics.e(this.f36134j, p0Var.f36134j) && this.f36135k == p0Var.f36135k && Intrinsics.e(this.f36136l, p0Var.f36136l) && this.f36137m == p0Var.f36137m && Intrinsics.e(this.n, p0Var.n) && this.o == p0Var.o && this.p == p0Var.p;
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.f36131g.hashCode() + ((this.f36130f.hashCode() + defpackage.w.c((this.f36128d.hashCode() + defpackage.w.c((this.b.hashCode() + (this.f36126a.hashCode() * 31)) * 31, 31, this.f36127c)) * 31, 31, this.f36129e)) * 31)) * 31, 31, this.f36132h), 31, this.f36133i), 31, this.f36134j), 31, this.f36135k);
        String str = this.f36136l;
        int iC2 = defpackage.w.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f36137m);
        in.swiggy.android.compose.search.result.loading.g gVar = this.n;
        return Boolean.hashCode(this.p) + defpackage.w.c((iC2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31, this.o);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchBarState(input=");
        sb.append(this.f36126a);
        sb.append(", surface=");
        sb.append(this.b);
        sb.append(", isPreSearchRemovalEnabled=");
        sb.append(this.f36127c);
        sb.append(", queryHint=");
        sb.append(this.f36128d);
        sb.append(", hasPreSearchContent=");
        sb.append(this.f36129e);
        sb.append(", categories=");
        sb.append(this.f36130f);
        sb.append(", vegMode=");
        sb.append(this.f36131g);
        sb.append(", launchId=");
        sb.append(this.f36132h);
        sb.append(", queryTrackingId=");
        androidx.compose.ui.unit.a.z(sb, this.f36133i, ", journeyId=", this.f36134j, ", imeSearchRequestId=");
        sb.append(this.f36135k);
        sb.append(", cartAnimationUrl=");
        sb.append(this.f36136l);
        sb.append(", resultContentLoaded=");
        sb.append(this.f36137m);
        sb.append(", resultLoading=");
        sb.append(this.n);
        sb.append(", cartCroutonShownOnScroll=");
        sb.append(this.o);
        sb.append(", isImeSubmissionPending=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
