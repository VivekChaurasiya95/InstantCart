package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.view.f f2658a;
    public final x1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f2660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f2661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f2662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2664h;

    public t(u uVar, x1 x1Var, Object obj, o oVar) {
        androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(uVar.f2673a);
        this.f2658a = fVar;
        this.b = x1Var;
        this.f2659c = obj;
        o oVar2 = (o) x1Var.f2695a.invoke(obj);
        this.f2660d = oVar2;
        this.f2661e = c.c(oVar);
        this.f2663g = x1Var.b.invoke(fVar.K(oVar2, oVar));
        if (((o) fVar.f370d) == null) {
            fVar.f370d = oVar2.c();
        }
        o oVar3 = (o) fVar.f370d;
        if (oVar3 == null) {
            Intrinsics.l("velocityVector");
            throw null;
        }
        int iB = oVar3.b();
        long jMax = 0;
        for (int i2 = 0; i2 < iB; i2++) {
            androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) fVar.b;
            oVar2.getClass();
            float fA = oVar.a(i2);
            androidx.compose.animation.j0 j0Var = (androidx.compose.animation.j0) vVar.b;
            j0Var.getClass();
            float[] fArr = androidx.compose.animation.d.f2701a;
            jMax = Math.max(jMax, ((long) (Math.exp(androidx.compose.animation.d.a(fA, j0Var.f2801a * j0Var.b) / (((double) androidx.compose.animation.k0.f2802a) - 1.0d)) * 1000.0d)) * Constants.Network.MAX_PAYLOAD_SIZE);
        }
        this.f2664h = jMax;
        o oVarC = c.c(this.f2658a.O(jMax, this.f2660d, oVar));
        this.f2662f = oVarC;
        int iB2 = oVarC.b();
        for (int i3 = 0; i3 < iB2; i3++) {
            o oVar4 = this.f2662f;
            float fA2 = oVar4.a(i3);
            this.f2658a.getClass();
            this.f2658a.getClass();
            oVar4.e(kotlin.ranges.r.c(fA2, -0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), i3);
        }
    }

    @Override // androidx.compose.animation.core.f
    public final boolean a() {
        return false;
    }

    @Override // androidx.compose.animation.core.f
    public final o b(long j2) {
        if (c(j2)) {
            return this.f2662f;
        }
        return this.f2658a.O(j2, this.f2660d, this.f2661e);
    }

    @Override // androidx.compose.animation.core.f
    public final long d() {
        return this.f2664h;
    }

    @Override // androidx.compose.animation.core.f
    public final x1 e() {
        return this.b;
    }

    @Override // androidx.compose.animation.core.f
    public final Object f(long j2) {
        if (c(j2)) {
            return this.f2663g;
        }
        Function1 function1 = this.b.b;
        androidx.appcompat.view.f fVar = this.f2658a;
        o oVar = (o) fVar.f369c;
        o oVar2 = this.f2660d;
        if (oVar == null) {
            fVar.f369c = oVar2.c();
        }
        o oVar3 = (o) fVar.f369c;
        if (oVar3 == null) {
            Intrinsics.l("valueVector");
            throw null;
        }
        int iB = oVar3.b();
        int i2 = 0;
        while (true) {
            o oVar4 = (o) fVar.f369c;
            if (i2 >= iB) {
                if (oVar4 != null) {
                    return function1.invoke(oVar4);
                }
                Intrinsics.l("valueVector");
                throw null;
            }
            if (oVar4 == null) {
                Intrinsics.l("valueVector");
                throw null;
            }
            androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) fVar.b;
            float fA = oVar2.a(i2);
            float fA2 = this.f2661e.a(i2);
            long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
            androidx.compose.animation.i0 i0VarA = ((androidx.compose.animation.j0) vVar.b).a(fA2);
            long j4 = i0VarA.f2797c;
            oVar4.e((Math.signum(i0VarA.f2796a) * i0VarA.b * androidx.compose.animation.d.b(j4 > 0 ? j3 / j4 : 1.0f).f2379a) + fA, i2);
            i2++;
        }
    }

    @Override // androidx.compose.animation.core.f
    public final Object g() {
        return this.f2663g;
    }
}
