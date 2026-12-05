package androidx.work.impl.model;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkInfo$State;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final String y = androidx.work.r.g("WorkSpec");
    public static final p z = new p(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12654a;
    public WorkInfo$State b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.g f12657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.g f12658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f12659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f12661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.work.e f12662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BackoffPolicy f12664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f12665m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public OutOfQuotaPolicy r;
    public final int s;
    public final int t;
    public long u;
    public int v;
    public final int w;
    public String x;

    public /* synthetic */ s(String str, WorkInfo$State workInfo$State, String str2, String str3, androidx.work.g gVar, androidx.work.g gVar2, long j2, long j3, long j4, androidx.work.e eVar, int i2, BackoffPolicy backoffPolicy, long j5, long j6, long j7, long j8, boolean z2, OutOfQuotaPolicy outOfQuotaPolicy, int i3, long j9, int i4, int i5, String str4, int i6) {
        this(str, (i6 & 2) != 0 ? WorkInfo$State.ENQUEUED : workInfo$State, str2, (i6 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i6 & 16) != 0 ? androidx.work.g.b : gVar, (i6 & 32) != 0 ? androidx.work.g.b : gVar2, (i6 & 64) != 0 ? 0L : j2, (i6 & 128) != 0 ? 0L : j3, (i6 & 256) != 0 ? 0L : j4, (i6 & 512) != 0 ? androidx.work.e.f12377j : eVar, (i6 & 1024) != 0 ? 0 : i2, (i6 & Barcode.FORMAT_PDF417) != 0 ? BackoffPolicy.EXPONENTIAL : backoffPolicy, (i6 & 4096) != 0 ? 30000L : j5, (i6 & 8192) != 0 ? -1L : j6, (i6 & 16384) == 0 ? j7 : 0L, (32768 & i6) != 0 ? -1L : j8, (65536 & i6) != 0 ? false : z2, (131072 & i6) != 0 ? OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST : outOfQuotaPolicy, (262144 & i6) != 0 ? 0 : i3, 0, (1048576 & i6) != 0 ? Long.MAX_VALUE : j9, (2097152 & i6) != 0 ? 0 : i4, (4194304 & i6) != 0 ? -256 : i5, (i6 & 8388608) != 0 ? null : str4);
    }

    public static s b(s sVar, String str, WorkInfo$State workInfo$State, String str2, androidx.work.g gVar, int i2, long j2, int i3, int i4, long j3, int i5, int i6) {
        String str3 = (i6 & 1) != 0 ? sVar.f12654a : str;
        WorkInfo$State workInfo$State2 = (i6 & 2) != 0 ? sVar.b : workInfo$State;
        String str4 = (i6 & 4) != 0 ? sVar.f12655c : str2;
        String str5 = sVar.f12656d;
        androidx.work.g gVar2 = (i6 & 16) != 0 ? sVar.f12657e : gVar;
        androidx.work.g gVar3 = sVar.f12658f;
        long j4 = sVar.f12659g;
        long j5 = sVar.f12660h;
        long j6 = sVar.f12661i;
        androidx.work.e eVar = sVar.f12662j;
        int i7 = (i6 & 1024) != 0 ? sVar.f12663k : i2;
        BackoffPolicy backoffPolicy = sVar.f12664l;
        long j7 = sVar.f12665m;
        long j8 = (i6 & 8192) != 0 ? sVar.n : j2;
        long j9 = sVar.o;
        long j10 = sVar.p;
        boolean z2 = sVar.q;
        OutOfQuotaPolicy outOfQuotaPolicy = sVar.r;
        int i8 = (i6 & 262144) != 0 ? sVar.s : i3;
        int i9 = (i6 & 524288) != 0 ? sVar.t : i4;
        long j11 = (i6 & 1048576) != 0 ? sVar.u : j3;
        int i10 = (i6 & 2097152) != 0 ? sVar.v : i5;
        int i11 = sVar.w;
        String str6 = sVar.x;
        sVar.getClass();
        str3.getClass();
        workInfo$State2.getClass();
        str4.getClass();
        str5.getClass();
        gVar2.getClass();
        gVar3.getClass();
        eVar.getClass();
        backoffPolicy.getClass();
        outOfQuotaPolicy.getClass();
        return new s(str3, workInfo$State2, str4, str5, gVar2, gVar3, j4, j5, j6, eVar, i7, backoffPolicy, j7, j8, j9, j10, z2, outOfQuotaPolicy, i8, i9, j11, i10, i11, str6);
    }

    public final long a() {
        return com.google.android.play.core.appupdate.b.J(this.b == WorkInfo$State.ENQUEUED && this.f12663k > 0, this.f12663k, this.f12664l, this.f12665m, this.n, this.s, d(), this.f12659g, this.f12661i, this.f12660h, this.u);
    }

    public final boolean c() {
        return !Intrinsics.e(androidx.work.e.f12377j, this.f12662j);
    }

    public final boolean d() {
        return this.f12660h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f12654a, sVar.f12654a) && this.b == sVar.b && Intrinsics.e(this.f12655c, sVar.f12655c) && Intrinsics.e(this.f12656d, sVar.f12656d) && Intrinsics.e(this.f12657e, sVar.f12657e) && Intrinsics.e(this.f12658f, sVar.f12658f) && this.f12659g == sVar.f12659g && this.f12660h == sVar.f12660h && this.f12661i == sVar.f12661i && Intrinsics.e(this.f12662j, sVar.f12662j) && this.f12663k == sVar.f12663k && this.f12664l == sVar.f12664l && this.f12665m == sVar.f12665m && this.n == sVar.n && this.o == sVar.o && this.p == sVar.p && this.q == sVar.q && this.r == sVar.r && this.s == sVar.s && this.t == sVar.t && this.u == sVar.u && this.v == sVar.v && this.w == sVar.w && Intrinsics.e(this.x, sVar.x);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.w, androidx.camera.camera2.internal.l.b(this.v, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.t, androidx.camera.camera2.internal.l.b(this.s, (this.r.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f12664l.hashCode() + androidx.camera.camera2.internal.l.b(this.f12663k, (this.f12662j.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f12658f.hashCode() + ((this.f12657e.hashCode() + defpackage.w.b(defpackage.w.b((this.b.hashCode() + (this.f12654a.hashCode() * 31)) * 31, 31, this.f12655c), 31, this.f12656d)) * 31)) * 31, 31, this.f12659g), 31, this.f12660h), 31, this.f12661i)) * 31, 31)) * 31, 31, this.f12665m), 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31, 31), 31), 31, this.u), 31), 31);
        String str = this.x;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("{WorkSpec: "), this.f12654a, '}');
    }

    public s(String str, WorkInfo$State workInfo$State, String str2, String str3, androidx.work.g gVar, androidx.work.g gVar2, long j2, long j3, long j4, androidx.work.e eVar, int i2, BackoffPolicy backoffPolicy, long j5, long j6, long j7, long j8, boolean z2, OutOfQuotaPolicy outOfQuotaPolicy, int i3, int i4, long j9, int i5, int i6, String str4) {
        str.getClass();
        workInfo$State.getClass();
        str2.getClass();
        str3.getClass();
        gVar.getClass();
        gVar2.getClass();
        eVar.getClass();
        backoffPolicy.getClass();
        outOfQuotaPolicy.getClass();
        this.f12654a = str;
        this.b = workInfo$State;
        this.f12655c = str2;
        this.f12656d = str3;
        this.f12657e = gVar;
        this.f12658f = gVar2;
        this.f12659g = j2;
        this.f12660h = j3;
        this.f12661i = j4;
        this.f12662j = eVar;
        this.f12663k = i2;
        this.f12664l = backoffPolicy;
        this.f12665m = j5;
        this.n = j6;
        this.o = j7;
        this.p = j8;
        this.q = z2;
        this.r = outOfQuotaPolicy;
        this.s = i3;
        this.t = i4;
        this.u = j9;
        this.v = i5;
        this.w = i6;
        this.x = str4;
    }
}
