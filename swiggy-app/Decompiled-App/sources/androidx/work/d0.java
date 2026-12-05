package androidx.work;

import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f12366a;
    public final WorkInfo$State b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f12367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f12368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f12369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f12372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f12373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c0 f12374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12376l;

    public d0(UUID uuid, WorkInfo$State workInfo$State, HashSet hashSet, g gVar, g gVar2, int i2, int i3, e eVar, long j2, c0 c0Var, long j3, int i4) {
        uuid.getClass();
        workInfo$State.getClass();
        gVar.getClass();
        gVar2.getClass();
        eVar.getClass();
        this.f12366a = uuid;
        this.b = workInfo$State;
        this.f12367c = hashSet;
        this.f12368d = gVar;
        this.f12369e = gVar2;
        this.f12370f = i2;
        this.f12371g = i3;
        this.f12372h = eVar;
        this.f12373i = j2;
        this.f12374j = c0Var;
        this.f12375k = j3;
        this.f12376l = i4;
    }

    public final long a() {
        return this.f12375k;
    }

    public final int b() {
        return this.f12370f;
    }

    public final WorkInfo$State c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !d0.class.equals(obj.getClass())) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f12370f == d0Var.f12370f && this.f12371g == d0Var.f12371g && Intrinsics.e(this.f12366a, d0Var.f12366a) && this.b == d0Var.b && Intrinsics.e(this.f12368d, d0Var.f12368d) && Intrinsics.e(this.f12372h, d0Var.f12372h) && this.f12373i == d0Var.f12373i && Intrinsics.e(this.f12374j, d0Var.f12374j) && this.f12375k == d0Var.f12375k && this.f12376l == d0Var.f12376l && this.f12367c.equals(d0Var.f12367c)) {
            return Intrinsics.e(this.f12369e, d0Var.f12369e);
        }
        return false;
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c((this.f12372h.hashCode() + ((((((this.f12369e.hashCode() + ((this.f12367c.hashCode() + ((this.f12368d.hashCode() + ((this.b.hashCode() + (this.f12366a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f12370f) * 31) + this.f12371g) * 31)) * 31, 31, this.f12373i);
        c0 c0Var = this.f12374j;
        return Integer.hashCode(this.f12376l) + androidx.camera.camera2.internal.l.c((iC + (c0Var != null ? c0Var.hashCode() : 0)) * 31, 31, this.f12375k);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f12366a + "', state=" + this.b + ", outputData=" + this.f12368d + ", tags=" + this.f12367c + ", progress=" + this.f12369e + ", runAttemptCount=" + this.f12370f + ", generation=" + this.f12371g + ", constraints=" + this.f12372h + ", initialDelayMillis=" + this.f12373i + ", periodicityInfo=" + this.f12374j + ", nextScheduleTimeMillis=" + this.f12375k + "}, stopReason=" + this.f12376l;
    }
}
