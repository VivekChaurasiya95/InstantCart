package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f2515a;
    public final RepeatMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2516c;

    public f0(v vVar, RepeatMode repeatMode, long j2) {
        this.f2515a = vVar;
        this.b = repeatMode;
        this.f2516c = j2;
        if (vVar instanceof w1) {
            w1 w1Var = (w1) vVar;
            if (w1Var.f2690a != 0 || w1Var.b != 0) {
                return;
            }
        } else if (vVar instanceof v0) {
            if (((v0) vVar).f2686a != 0) {
                return;
            }
        } else if (!(vVar instanceof m0) || ((m0) vVar).f2594a.f2591a != 0) {
            return;
        }
        com.google.gson.internal.c.t("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // androidx.compose.animation.core.i
    public final y1 a(x1 x1Var) {
        a2 a2VarA = this.f2515a.a(x1Var);
        d2 d2Var = new d2();
        d2Var.f2506c = a2VarA;
        d2Var.f2507d = this.b;
        d2Var.f2505a = ((long) (a2VarA.e() + a2VarA.c())) * Constants.Network.MAX_PAYLOAD_SIZE;
        d2Var.b = this.f2516c * Constants.Network.MAX_PAYLOAD_SIZE;
        return d2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (f0Var.f2515a.equals(this.f2515a) && f0Var.b == this.b && f0Var.f2516c == this.f2516c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2516c) + ((this.b.hashCode() + (this.f2515a.hashCode() * 31)) * 31);
    }
}
