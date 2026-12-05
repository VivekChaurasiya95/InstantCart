package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements androidx.compose.ui.graphics.drawscope.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.drawscope.b f7814a = new androidx.compose.ui.graphics.drawscope.b();
    public o b;

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void A0(long j2, long j3, long j4, long j5, androidx.compose.ui.graphics.drawscope.e eVar, int i2) {
        this.f7814a.A0(j2, j3, j4, j5, eVar, i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.f7814a.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.f7814a.B0(j2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final long E0() {
        return this.f7814a.E0();
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.f7814a.H0(j2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void L(androidx.compose.ui.graphics.x0 x0Var, float f2, long j2, float f3, androidx.compose.ui.graphics.drawscope.e eVar, int i2) {
        this.f7814a.L(x0Var, f2, j2, f3, eVar, i2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void N(androidx.compose.ui.graphics.e1 e1Var, float f2, float f3, long j2, androidx.compose.ui.graphics.drawscope.h hVar) {
        this.f7814a.N(e1Var, f2, f3, j2, hVar);
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.f7814a.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.f7814a.U(j2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void V(androidx.compose.ui.graphics.w wVar, long j2, long j3, long j4, float f2, androidx.compose.ui.graphics.drawscope.e eVar) {
        this.f7814a.V(wVar, j2, j3, j4, f2, eVar);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void W(androidx.compose.ui.graphics.l lVar, androidx.compose.ui.graphics.w wVar, float f2, androidx.compose.ui.graphics.drawscope.e eVar, int i2) {
        this.f7814a.W(lVar, wVar, f2, eVar, i2);
    }

    public final void a() {
        androidx.compose.ui.graphics.drawscope.b bVar = this.f7814a;
        androidx.compose.ui.graphics.y yVarK = bVar.b.k();
        i iVar = this.b;
        if (iVar == null) {
            throw androidx.camera.camera2.internal.l.A("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) iVar;
        androidx.compose.ui.p pVarC = pVar.f7911a.f7915f;
        if (pVarC != null && (pVarC.f7913d & 4) != 0) {
            while (true) {
                if (pVarC != null) {
                    int i2 = pVarC.f7912c;
                    if ((i2 & 2) == 0) {
                        if ((i2 & 4) != 0) {
                            break;
                        } else {
                            pVarC = pVarC.f7915f;
                        }
                    }
                }
                pVarC = null;
                break;
            }
        } else {
            pVarC = null;
            break;
        }
        if (pVarC == null) {
            g1 g1VarG = k.g(iVar, 4);
            if (g1VarG.h1() == pVar.f7911a) {
                g1VarG = g1VarG.s;
                g1VarG.getClass();
            }
            g1VarG.w1(yVarK, (androidx.compose.ui.graphics.layer.b) bVar.b.f12685c);
            return;
        }
        androidx.compose.runtime.collection.c cVar = null;
        while (pVarC != null) {
            if (pVarC instanceof o) {
                o oVar = (o) pVarC;
                androidx.compose.ui.graphics.layer.b bVar2 = (androidx.compose.ui.graphics.layer.b) bVar.b.f12685c;
                g1 g1VarG2 = k.g(oVar, 4);
                long jG0 = com.facebook.appevents.cloudbridge.c.g0(g1VarG2.f7712c);
                f0 f0Var = g1VarG2.p;
                f0Var.getClass();
                i0.a(f0Var).getSharedDrawScope().b(yVarK, jG0, g1VarG2, oVar, bVar2);
            } else if ((pVarC.f7912c & 4) != 0 && (pVarC instanceof j)) {
                int i3 = 0;
                for (androidx.compose.ui.p pVar2 = ((j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                    if ((pVar2.f7912c & 4) != 0) {
                        i3++;
                        if (i3 == 1) {
                            pVarC = pVar2;
                        } else {
                            if (cVar == null) {
                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                            }
                            if (pVarC != null) {
                                cVar.b(pVarC);
                                pVarC = null;
                            }
                            cVar.b(pVar2);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            pVarC = k.c(cVar);
        }
    }

    public final void b(androidx.compose.ui.graphics.y yVar, long j2, g1 g1Var, o oVar, androidx.compose.ui.graphics.layer.b bVar) {
        o oVar2 = this.b;
        this.b = oVar;
        LayoutDirection layoutDirection = g1Var.p.A;
        androidx.compose.ui.graphics.drawscope.b bVar2 = this.f7814a;
        androidx.compose.ui.unit.d dVarQ = bVar2.b.q();
        androidx.work.impl.model.z zVar = bVar2.b;
        LayoutDirection layoutDirectionW = zVar.w();
        androidx.compose.ui.graphics.y yVarK = zVar.k();
        long jY = zVar.y();
        androidx.compose.ui.graphics.layer.b bVar3 = (androidx.compose.ui.graphics.layer.b) zVar.f12685c;
        zVar.P(g1Var);
        zVar.R(layoutDirection);
        zVar.O(yVar);
        zVar.T(j2);
        zVar.f12685c = bVar;
        yVar.save();
        try {
            oVar.c(this);
            yVar.a();
            zVar.P(dVarQ);
            zVar.R(layoutDirectionW);
            zVar.O(yVarK);
            zVar.T(jY);
            zVar.f12685c = bVar3;
            this.b = oVar2;
        } catch (Throwable th) {
            yVar.a();
            zVar.P(dVarQ);
            zVar.R(layoutDirectionW);
            zVar.O(yVarK);
            zVar.T(jY);
            zVar.f12685c = bVar3;
            throw th;
        }
    }

    public final void c(long j2, androidx.compose.ui.graphics.layer.b bVar, final Function1 function1) {
        final o oVar = this.b;
        bVar.e(this, getLayoutDirection(), j2, new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeDrawScope$record$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                o oVar2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                h0 h0Var = this.b;
                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var.f7814a;
                o oVar3 = h0Var.b;
                h0Var.b = oVar;
                try {
                    androidx.compose.ui.unit.d dVarQ = dVar.x0().q();
                    LayoutDirection layoutDirectionW = dVar.x0().w();
                    androidx.compose.ui.graphics.y yVarK = dVar.x0().k();
                    long jY = dVar.x0().y();
                    androidx.compose.ui.graphics.layer.b bVar3 = (androidx.compose.ui.graphics.layer.b) dVar.x0().f12685c;
                    Function1 function2 = function1;
                    androidx.compose.ui.unit.d dVarQ2 = bVar2.b.q();
                    LayoutDirection layoutDirectionW2 = bVar2.b.w();
                    androidx.compose.ui.graphics.y yVarK2 = bVar2.b.k();
                    long jY2 = bVar2.b.y();
                    androidx.work.impl.model.z zVar = bVar2.b;
                    try {
                        androidx.compose.ui.graphics.layer.b bVar4 = (androidx.compose.ui.graphics.layer.b) zVar.f12685c;
                        zVar.P(dVarQ);
                        zVar.R(layoutDirectionW);
                        zVar.O(yVarK);
                        zVar.T(jY);
                        zVar.f12685c = bVar3;
                        yVarK.save();
                        try {
                            function2.invoke(h0Var);
                            yVarK.a();
                            androidx.work.impl.model.z zVar2 = bVar2.b;
                            zVar2.P(dVarQ2);
                            zVar2.R(layoutDirectionW2);
                            zVar2.O(yVarK2);
                            zVar2.T(jY2);
                            zVar2.f12685c = bVar4;
                            h0Var.b = oVar3;
                            return Unit.f87273a;
                        } catch (Throwable th) {
                            oVar2 = oVar3;
                            try {
                                yVarK.a();
                                androidx.work.impl.model.z zVar3 = bVar2.b;
                                zVar3.P(dVarQ2);
                                zVar3.R(layoutDirectionW2);
                                zVar3.O(yVarK2);
                                zVar3.T(jY2);
                                zVar3.f12685c = bVar4;
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                h0Var.b = oVar2;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        oVar2 = oVar3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    oVar2 = oVar3;
                }
            }
        });
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void d0(long j2, long j3, long j4, float f2, androidx.compose.ui.graphics.drawscope.e eVar, androidx.compose.ui.graphics.b0 b0Var, int i2) {
        this.f7814a.d0(j2, j3, j4, f2, eVar, b0Var, i2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final LayoutDirection getLayoutDirection() {
        return this.f7814a.f7083a.b;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final long h() {
        return this.f7814a.h();
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void h0(long j2, float f2, long j3, androidx.compose.ui.graphics.drawscope.e eVar) {
        this.f7814a.h0(j2, f2, j3, eVar);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void l(androidx.compose.ui.graphics.i iVar, long j2, long j3, long j4, float f2, androidx.compose.ui.graphics.b0 b0Var, int i2) {
        this.f7814a.l(iVar, j2, j3, j4, f2, b0Var, i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7814a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.f7814a.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return f2 / this.f7814a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.f7814a.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.f7814a.q(j2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void s(androidx.compose.ui.graphics.l lVar, long j2, float f2, androidx.compose.ui.graphics.drawscope.e eVar) {
        this.f7814a.s(lVar, j2, f2, eVar);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7814a.s0();
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void t0(long j2, float f2, float f3, long j3, long j4, float f4, androidx.compose.ui.graphics.drawscope.e eVar) {
        this.f7814a.t0(j2, f2, f3, j3, j4, f4, eVar);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.f7814a.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.f7814a.l0() * f2;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void w(long j2, long j3, long j4, float f2, int i2, androidx.compose.ui.graphics.m mVar) {
        this.f7814a.w(j2, j3, j4, f2, i2, mVar);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final androidx.work.impl.model.z x0() {
        return this.f7814a.b;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void y0(androidx.compose.ui.graphics.w wVar, long j2, long j3, float f2, androidx.compose.ui.graphics.drawscope.e eVar, int i2) {
        this.f7814a.y0(wVar, j2, j3, f2, eVar, i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.f7814a.z(i2);
    }
}
