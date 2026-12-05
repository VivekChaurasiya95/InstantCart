package androidx.compose.ui.input.pointer;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7554a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f7563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f7565m;
    public final long n;
    public boolean o;
    public boolean p;
    public q q;

    public q(long j2, long j3, long j4, boolean z, float f2, long j5, long j6, boolean z2, boolean z3, int i2, long j7, float f3, long j8) {
        this.f7554a = j2;
        this.b = j3;
        this.f7555c = j4;
        this.f7556d = z;
        this.f7557e = f2;
        this.f7558f = j5;
        this.f7559g = j6;
        this.f7560h = z2;
        this.f7561i = i2;
        this.f7562j = j7;
        this.f7563k = f3;
        this.f7564l = j8;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public static q b(q qVar, long j2, long j3, ArrayList arrayList) {
        q qVar2 = qVar;
        q qVar3 = new q(qVar2.f7554a, qVar2.b, j2, qVar2.f7556d, qVar2.f7557e, qVar2.f7558f, j3, qVar2.f7560h, qVar2.f7561i, arrayList, qVar2.f7562j, qVar2.f7563k, qVar2.f7564l, qVar2.n);
        q qVar4 = qVar2.q;
        if (qVar4 == null) {
            qVar4 = qVar2;
        }
        qVar3.q = qVar4;
        q qVar5 = qVar2.q;
        if (qVar5 != null) {
            qVar2 = qVar5;
        }
        qVar3.q = qVar2;
        return qVar3;
    }

    public final void a() {
        q qVar = this.q;
        if (qVar == null) {
            this.o = true;
            this.p = true;
        } else if (qVar != null) {
            qVar.a();
        }
    }

    public final List c() {
        List list = this.f7565m;
        return list == null ? EmptyList.f87280a : list;
    }

    public final long d() {
        return this.f7554a;
    }

    public final long e() {
        return this.f7555c;
    }

    public final boolean f() {
        return this.f7556d;
    }

    public final float g() {
        return this.f7557e;
    }

    public final long h() {
        return this.f7559g;
    }

    public final boolean i() {
        return this.f7560h;
    }

    public final int j() {
        return this.f7561i;
    }

    public final long k() {
        return this.b;
    }

    public final boolean l() {
        q qVar = this.q;
        if (qVar != null) {
            return qVar.l();
        }
        return this.o || this.p;
    }

    public final String toString() {
        return "PointerInputChange(id=" + ((Object) in.swiggy.android.listingkit.e.Q(this.f7554a)) + ", uptimeMillis=" + this.b + ", position=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7555c)) + ", pressed=" + this.f7556d + ", pressure=" + this.f7557e + ", previousUptimeMillis=" + this.f7558f + ", previousPosition=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7559g)) + ", previousPressed=" + this.f7560h + ", isConsumed=" + l() + ", type=" + ((Object) a0.c(this.f7561i)) + ", historical=" + c() + ", scrollDelta=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7562j)) + ", scaleFactor=" + this.f7563k + ", panOffset=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7564l)) + ')';
    }

    public /* synthetic */ q(long j2, long j3, long j4, float f2, long j5, long j6, boolean z, boolean z2, int i2) {
        this(j2, j3, j4, false, f2, j5, j6, z, z2, i2, 0L, 1.0f, 0L);
    }

    public q(long j2, long j3, long j4, boolean z, float f2, long j5, long j6, boolean z2, int i2, List list, long j7, float f3, long j8, long j9) {
        this(j2, j3, j4, z, f2, j5, j6, z2, false, i2, j7, f3, j8);
        this.f7565m = list;
        this.n = j9;
    }
}
