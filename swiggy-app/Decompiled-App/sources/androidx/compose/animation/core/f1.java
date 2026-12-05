package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y1 f2517a;
    public final x1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f2520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f2521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f2522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f2524i;

    public f1(i iVar, x1 x1Var, Object obj, Object obj2, o oVar) {
        this.f2517a = iVar.a(x1Var);
        this.b = x1Var;
        this.f2518c = obj2;
        this.f2519d = obj;
        this.f2520e = (o) x1Var.f2695a.invoke(obj);
        Function1 function1 = x1Var.f2695a;
        this.f2521f = (o) function1.invoke(obj2);
        this.f2522g = oVar != null ? c.c(oVar) : ((o) function1.invoke(obj)).c();
        this.f2523h = -1L;
    }

    @Override // androidx.compose.animation.core.f
    public final boolean a() {
        return this.f2517a.a();
    }

    @Override // androidx.compose.animation.core.f
    public final o b(long j2) {
        if (!c(j2)) {
            return this.f2517a.f(j2, this.f2520e, this.f2521f, this.f2522g);
        }
        o oVar = this.f2524i;
        if (oVar != null) {
            return oVar;
        }
        o oVarD = this.f2517a.d(this.f2520e, this.f2521f, this.f2522g);
        this.f2524i = oVarD;
        return oVarD;
    }

    @Override // androidx.compose.animation.core.f
    public final long d() {
        if (this.f2523h < 0) {
            this.f2523h = this.f2517a.b(this.f2520e, this.f2521f, this.f2522g);
        }
        return this.f2523h;
    }

    @Override // androidx.compose.animation.core.f
    public final x1 e() {
        return this.b;
    }

    @Override // androidx.compose.animation.core.f
    public final Object f(long j2) {
        if (c(j2)) {
            return this.f2518c;
        }
        o oVarG = this.f2517a.g(j2, this.f2520e, this.f2521f, this.f2522g);
        int iB = oVarG.b();
        for (int i2 = 0; i2 < iB; i2++) {
            if (Float.isNaN(oVarG.a(i2))) {
                q0.b("AnimationVector cannot contain a NaN. " + oVarG + ". Animation: " + this + ", playTimeNanos: " + j2);
            }
        }
        return this.b.b.invoke(oVarG);
    }

    @Override // androidx.compose.animation.core.f
    public final Object g() {
        return this.f2518c;
    }

    public final void h(Object obj) {
        if (Intrinsics.e(obj, this.f2519d)) {
            return;
        }
        this.f2519d = obj;
        this.f2520e = (o) this.b.f2695a.invoke(obj);
        this.f2524i = null;
        this.f2523h = -1L;
    }

    public final void i(Object obj) {
        if (Intrinsics.e(this.f2518c, obj)) {
            return;
        }
        this.f2518c = obj;
        this.f2521f = (o) this.b.f2695a.invoke(obj);
        this.f2524i = null;
        this.f2523h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f2519d + " -> " + this.f2518c + ",initial velocity: " + this.f2522g + ", duration: " + (d() / Constants.Network.MAX_PAYLOAD_SIZE) + " ms,animationSpec: " + this.f2517a;
    }
}
