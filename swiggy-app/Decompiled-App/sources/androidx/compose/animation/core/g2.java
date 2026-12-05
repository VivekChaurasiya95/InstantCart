package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2540a;
    public final a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RepeatMode f2541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2543e;

    public g2(int i2, a2 a2Var, RepeatMode repeatMode, long j2) {
        this.f2540a = i2;
        this.b = a2Var;
        this.f2541c = repeatMode;
        if (i2 < 1) {
            com.google.gson.internal.c.t("Iterations count can't be less than 1");
            throw null;
        }
        this.f2542d = ((long) (a2Var.e() + a2Var.c())) * Constants.Network.MAX_PAYLOAD_SIZE;
        this.f2543e = j2 * Constants.Network.MAX_PAYLOAD_SIZE;
    }

    @Override // androidx.compose.animation.core.y1
    public final long b(o oVar, o oVar2, o oVar3) {
        return (((long) this.f2540a) * this.f2542d) - this.f2543e;
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        return this.b.f(h(j2), oVar, oVar2, i(j2, oVar, oVar3, oVar2));
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        return this.b.g(h(j2), oVar, oVar2, i(j2, oVar, oVar3, oVar2));
    }

    public final long h(long j2) {
        long j3 = this.f2543e;
        if (j2 + j3 <= 0) {
            return 0L;
        }
        long j4 = j2 + j3;
        long j5 = this.f2542d;
        long jMin = Math.min(j4 / j5, ((long) this.f2540a) - 1);
        return (this.f2541c == RepeatMode.Restart || jMin % 2 == 0) ? j4 - (jMin * j5) : ((jMin + 1) * j5) - j4;
    }

    public final o i(long j2, o oVar, o oVar2, o oVar3) {
        long j3 = this.f2543e;
        long j4 = j2 + j3;
        long j5 = this.f2542d;
        return j4 > j5 ? f(j5 - j3, oVar, oVar2, oVar3) : oVar2;
    }
}
