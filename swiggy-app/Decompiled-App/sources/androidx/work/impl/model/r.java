package androidx.work.impl.model;

import androidx.work.BackoffPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.c0;
import androidx.work.d0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12642a;
    public final WorkInfo$State b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.g f12643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.e f12647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BackoffPolicy f12649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f12650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12653m;
    public final long n;
    public final int o;
    public final List p;
    public final List q;

    public r(String str, WorkInfo$State workInfo$State, androidx.work.g gVar, long j2, long j3, long j4, androidx.work.e eVar, int i2, BackoffPolicy backoffPolicy, long j5, long j6, int i3, int i4, long j7, int i5, ArrayList arrayList, ArrayList arrayList2) {
        str.getClass();
        workInfo$State.getClass();
        gVar.getClass();
        backoffPolicy.getClass();
        arrayList.getClass();
        arrayList2.getClass();
        this.f12642a = str;
        this.b = workInfo$State;
        this.f12643c = gVar;
        this.f12644d = j2;
        this.f12645e = j3;
        this.f12646f = j4;
        this.f12647g = eVar;
        this.f12648h = i2;
        this.f12649i = backoffPolicy;
        this.f12650j = j5;
        this.f12651k = j6;
        this.f12652l = i3;
        this.f12653m = i4;
        this.n = j7;
        this.o = i5;
        this.p = arrayList;
        this.q = arrayList2;
    }

    public final d0 a() {
        long j2;
        long J;
        List list = this.q;
        androidx.work.g gVar = !list.isEmpty() ? (androidx.work.g) list.get(0) : androidx.work.g.b;
        UUID uuidFromString = UUID.fromString(this.f12642a);
        uuidFromString.getClass();
        HashSet hashSet = new HashSet(this.p);
        long j3 = this.f12645e;
        c0 c0Var = j3 != 0 ? new c0(j3, this.f12646f) : null;
        WorkInfo$State workInfo$State = WorkInfo$State.ENQUEUED;
        int i2 = this.f12648h;
        long j4 = this.f12644d;
        WorkInfo$State workInfo$State2 = this.b;
        if (workInfo$State2 == workInfo$State) {
            String str = s.y;
            j2 = j4;
            J = com.google.android.play.core.appupdate.b.J(workInfo$State2 == workInfo$State && i2 > 0, i2, this.f12649i, this.f12650j, this.f12651k, this.f12652l, j3 != 0, j2, this.f12646f, j3, this.n);
        } else {
            j2 = j4;
            J = Long.MAX_VALUE;
        }
        return new d0(uuidFromString, this.b, hashSet, this.f12643c, gVar, i2, this.f12653m, this.f12647g, j2, c0Var, J, this.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f12642a, rVar.f12642a) && this.b == rVar.b && Intrinsics.e(this.f12643c, rVar.f12643c) && this.f12644d == rVar.f12644d && this.f12645e == rVar.f12645e && this.f12646f == rVar.f12646f && this.f12647g.equals(rVar.f12647g) && this.f12648h == rVar.f12648h && this.f12649i == rVar.f12649i && this.f12650j == rVar.f12650j && this.f12651k == rVar.f12651k && this.f12652l == rVar.f12652l && this.f12653m == rVar.f12653m && this.n == rVar.n && this.o == rVar.o && Intrinsics.e(this.p, rVar.p) && Intrinsics.e(this.q, rVar.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.o, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f12653m, androidx.camera.camera2.internal.l.b(this.f12652l, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f12649i.hashCode() + androidx.camera.camera2.internal.l.b(this.f12648h, (this.f12647g.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f12643c.hashCode() + ((this.b.hashCode() + (this.f12642a.hashCode() * 31)) * 31)) * 31, 31, this.f12644d), 31, this.f12645e), 31, this.f12646f)) * 31, 31)) * 31, 31, this.f12650j), 31, this.f12651k), 31), 31), 31, this.n), 31), 31, this.p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfoPojo(id=");
        sb.append(this.f12642a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", output=");
        sb.append(this.f12643c);
        sb.append(", initialDelay=");
        sb.append(this.f12644d);
        sb.append(", intervalDuration=");
        sb.append(this.f12645e);
        sb.append(", flexDuration=");
        sb.append(this.f12646f);
        sb.append(", constraints=");
        sb.append(this.f12647g);
        sb.append(", runAttemptCount=");
        sb.append(this.f12648h);
        sb.append(", backoffPolicy=");
        sb.append(this.f12649i);
        sb.append(", backoffDelayDuration=");
        sb.append(this.f12650j);
        sb.append(", lastEnqueueTime=");
        sb.append(this.f12651k);
        sb.append(", periodCount=");
        sb.append(this.f12652l);
        sb.append(", generation=");
        sb.append(this.f12653m);
        sb.append(", nextScheduleTimeOverride=");
        sb.append(this.n);
        sb.append(", stopReason=");
        sb.append(this.o);
        sb.append(", tags=");
        sb.append(this.p);
        sb.append(", progress=");
        return androidx.activity.a.p(sb, this.q, ')');
    }
}
