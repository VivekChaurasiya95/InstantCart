package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;

/* JADX INFO: loaded from: classes.dex */
public final class j implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f2571a;
    public final androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f2572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2575f;

    public j(x1 x1Var, Object obj, o oVar, long j2, long j3, boolean z) {
        o oVarC;
        this.f2571a = x1Var;
        this.b = androidx.compose.runtime.t.p(obj);
        if (oVar != null) {
            oVarC = c.c(oVar);
        } else {
            oVarC = (o) x1Var.f2695a.invoke(obj);
            oVarC.d();
        }
        this.f2572c = oVarC;
        this.f2573d = j2;
        this.f2574e = j3;
        this.f2575f = z;
    }

    public final Object b() {
        return this.f2571a.b.invoke(this.f2572c);
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return ((w2) this.b).getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(((w2) this.b).getValue());
        sb.append(", velocity=");
        sb.append(b());
        sb.append(", isRunning=");
        sb.append(this.f2575f);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.f2573d);
        sb.append(", finishedTimeNanos=");
        return androidx.activity.a.n(sb, this.f2574e, ')');
    }

    public /* synthetic */ j(x1 x1Var, Object obj, o oVar, int i2) {
        this(x1Var, obj, (i2 & 4) != 0 ? null : oVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
