package in.swiggy.android.compose.search.core;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f36096a;
    public final e1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.search.query.compose.q f36098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f36099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.f0 f36101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f36102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f36103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f36104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f36105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f36106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f36107m;
    public final Long n;
    public final boolean o;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f1(z0 z0Var, e1 e1Var, boolean z, in.swiggy.android.search.query.compose.q qVar, boolean z2, in.swiggy.android.compose.search.result.f0 f0Var, boolean z3, String str, String str2, int i2) {
        boolean z4 = (i2 & 32) != 0 ? false : z2;
        in.swiggy.android.compose.search.result.f0 f0Var2 = (i2 & 64) != 0 ? null : f0Var;
        boolean z5 = (i2 & 128) != 0 ? false : z3;
        String str3 = (i2 & 256) != 0 ? "" : str;
        this(z0Var, e1Var, z, qVar, d.f36086a, z4, f0Var2, z5, str3, (i2 & 512) != 0 ? "" : str2, str3, 0L, null, null, false);
    }

    public static f1 a(f1 f1Var, z0 z0Var, e1 e1Var, boolean z, in.swiggy.android.search.query.compose.q qVar, f fVar, in.swiggy.android.compose.search.result.f0 f0Var, String str, String str2, String str3, long j2, String str4, Long l2, boolean z2, int i2) {
        z0 z0Var2 = (i2 & 1) != 0 ? f1Var.f36096a : z0Var;
        e1 e1Var2 = (i2 & 2) != 0 ? f1Var.b : e1Var;
        boolean z3 = (i2 & 4) != 0 ? f1Var.f36097c : z;
        in.swiggy.android.search.query.compose.q qVar2 = (i2 & 8) != 0 ? f1Var.f36098d : qVar;
        f fVar2 = (i2 & 16) != 0 ? f1Var.f36099e : fVar;
        boolean z4 = (i2 & 32) != 0 ? f1Var.f36100f : false;
        in.swiggy.android.compose.search.result.f0 f0Var2 = (i2 & 64) != 0 ? f1Var.f36101g : f0Var;
        boolean z5 = f1Var.f36102h;
        String str5 = (i2 & 256) != 0 ? f1Var.f36103i : str;
        String str6 = (i2 & 512) != 0 ? f1Var.f36104j : str2;
        String str7 = (i2 & 1024) != 0 ? f1Var.f36105k : str3;
        long j3 = (i2 & Barcode.FORMAT_PDF417) != 0 ? f1Var.f36106l : j2;
        String str8 = (i2 & 4096) != 0 ? f1Var.f36107m : str4;
        Long l3 = (i2 & 8192) != 0 ? f1Var.n : l2;
        boolean z6 = (i2 & 16384) != 0 ? f1Var.o : z2;
        f1Var.getClass();
        z0Var2.getClass();
        e1Var2.getClass();
        qVar2.getClass();
        fVar2.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new f1(z0Var2, e1Var2, z3, qVar2, fVar2, z4, f0Var2, z5, str5, str6, str7, j3, str8, l3, z6);
    }

    public final in.swiggy.android.compose.search.result.f0 b() {
        return this.f36101g;
    }

    public final e1 c() {
        return this.b;
    }

    public final boolean d() {
        return this.f36097c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return Intrinsics.e(this.f36096a, f1Var.f36096a) && Intrinsics.e(this.b, f1Var.b) && this.f36097c == f1Var.f36097c && Intrinsics.e(this.f36098d, f1Var.f36098d) && Intrinsics.e(this.f36099e, f1Var.f36099e) && this.f36100f == f1Var.f36100f && Intrinsics.e(this.f36101g, f1Var.f36101g) && this.f36102h == f1Var.f36102h && Intrinsics.e(this.f36103i, f1Var.f36103i) && Intrinsics.e(this.f36104j, f1Var.f36104j) && Intrinsics.e(this.f36105k, f1Var.f36105k) && this.f36106l == f1Var.f36106l && Intrinsics.e(this.f36107m, f1Var.f36107m) && Intrinsics.e(this.n, f1Var.n) && this.o == f1Var.o;
    }

    public final int hashCode() {
        int iC = defpackage.w.c((this.f36099e.hashCode() + ((this.f36098d.hashCode() + defpackage.w.c((this.b.hashCode() + (this.f36096a.hashCode() * 31)) * 31, 31, this.f36097c)) * 31)) * 31, 31, this.f36100f);
        in.swiggy.android.compose.search.result.f0 f0Var = this.f36101g;
        int iC2 = androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c((iC + (f0Var == null ? 0 : f0Var.hashCode())) * 31, 31, this.f36102h), 31, this.f36103i), 31, this.f36104j), 31, this.f36105k), 31, this.f36106l);
        String str = this.f36107m;
        int iHashCode = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.n;
        return Boolean.hashCode(this.o) + ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchUiState(input=");
        sb.append(this.f36096a);
        sb.append(", surface=");
        sb.append(this.b);
        sb.append(", isPreSearchRemovalEnabled=");
        sb.append(this.f36097c);
        sb.append(", queryHint=");
        sb.append(this.f36098d);
        sb.append(", preSearch=");
        sb.append(this.f36099e);
        sb.append(", entryMotionPending=");
        sb.append(this.f36100f);
        sb.append(", result=");
        sb.append(this.f36101g);
        sb.append(", resultRequestSetupLoading=");
        sb.append(this.f36102h);
        sb.append(", launchId=");
        androidx.compose.ui.unit.a.z(sb, this.f36103i, ", queryTrackingId=", this.f36104j, ", journeyId=");
        com.appsflyer.internal.k.r(this.f36106l, this.f36105k, ", imeSearchRequestId=", sb);
        sb.append(", pendingImeSearchLaunchId=");
        sb.append(this.f36107m);
        sb.append(", pendingImeSearchInputRevision=");
        sb.append(this.n);
        return com.airbnb.lottie.compose.a.q(sb, ", isVoiceSubmissionPending=", this.o, ")");
    }

    public f1(z0 z0Var, e1 e1Var, boolean z, in.swiggy.android.search.query.compose.q qVar, f fVar, boolean z2, in.swiggy.android.compose.search.result.f0 f0Var, boolean z3, String str, String str2, String str3, long j2, String str4, Long l2, boolean z4) {
        qVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f36096a = z0Var;
        this.b = e1Var;
        this.f36097c = z;
        this.f36098d = qVar;
        this.f36099e = fVar;
        this.f36100f = z2;
        this.f36101g = f0Var;
        this.f36102h = z3;
        this.f36103i = str;
        this.f36104j = str2;
        this.f36105k = str3;
        this.f36106l = j2;
        this.f36107m = str4;
        this.n = l2;
        this.o = z4;
    }
}
