package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.node.b2;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.y1;
import androidx.compose.ui.p;
import androidx.compose.ui.unit.q;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p implements b2, a {
    public a o;
    public b p;
    public e q;
    public final String r;

    public e(a aVar, b bVar) {
        this.o = aVar;
        this.p = bVar == null ? new b() : bVar;
        this.r = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long C(int i2, long j2) {
        e eVarB1 = this.n ? b1() : null;
        long jC = eVarB1 != null ? eVarB1.C(i2, j2) : 0L;
        return androidx.compose.ui.geometry.b.g(jC, this.o.C(i2, androidx.compose.ui.geometry.b.f(j2, jC)));
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        long jR = this.o.R(i2, j2, j3);
        e eVarB1 = this.n ? b1() : null;
        return androidx.compose.ui.geometry.b.g(jR, eVarB1 != null ? eVarB1.R(i2, androidx.compose.ui.geometry.b.g(j2, jR), androidx.compose.ui.geometry.b.f(j3, jR)) : 0L);
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        b bVar = this.p;
        bVar.f7489a = this;
        bVar.b = null;
        this.q = null;
        bVar.f7490c = new NestedScrollNode$updateDispatcherFields$1(this);
        bVar.f7491d = O0();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        k.m(this, new Function1<b2, Boolean>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt$findNearestAttachedAncestor$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                i iVar = (b2) obj;
                if (((p) iVar).f7911a.n) {
                    ref$ObjectRef.f87429a = iVar;
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        e eVar = (e) ((b2) ref$ObjectRef.f87429a);
        this.q = eVar;
        b bVar = this.p;
        bVar.b = eVar;
        if (bVar.f7489a == this) {
            bVar.f7489a = null;
        }
    }

    public final d0 a1() {
        e eVarB1 = b1();
        d0 d0VarA1 = eVarB1 != null ? eVarB1.a1() : null;
        if (d0VarA1 != null && n.u(d0VarA1)) {
            return d0VarA1;
        }
        d0 d0Var = this.p.f7491d;
        if (d0Var != null) {
            return d0Var;
        }
        defpackage.e.f("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final e b1() {
        c1 c1Var;
        b2 b2Var = null;
        if (!this.n) {
            return null;
        }
        if (!this.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        p pVar = this.f7911a.f7914e;
        f0 f0VarJ = k.j(this);
        loop0: while (f0VarJ != null) {
            if ((((p) f0VarJ.G.f7783g).f7913d & 262144) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 262144) != 0) {
                        p pVarC = pVar;
                        androidx.compose.runtime.collection.c cVar = null;
                        while (pVarC != null) {
                            if (pVarC instanceof b2) {
                                b2 b2Var2 = (b2) pVarC;
                                if (Intrinsics.e(this.r, b2Var2.m()) && e.class == b2Var2.getClass()) {
                                    b2Var = b2Var2;
                                    break loop0;
                                }
                            }
                            if ((pVarC.f7912c & 262144) != 0 && (pVarC instanceof j)) {
                                int i2 = 0;
                                for (p pVar2 = ((j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                    if ((pVar2.f7912c & 262144) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            pVarC = pVar2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new androidx.compose.runtime.collection.c(new p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar.b(pVar2);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            pVarC = k.c(cVar);
                        }
                    }
                    pVar = pVar.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        return (e) b2Var;
    }

    @Override // androidx.compose.ui.node.b2
    public final Object m() {
        return this.r;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o(long j2, long j3, kotlin.coroutines.d dVar) {
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$1;
        long j4;
        long jI;
        long jI2;
        long j5;
        if (dVar instanceof NestedScrollNode$onPostFling$1) {
            nestedScrollNode$onPostFling$1 = (NestedScrollNode$onPostFling$1) dVar;
            int i2 = nestedScrollNode$onPostFling$1.f7485e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPostFling$1.f7485e = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, (ContinuationImpl) dVar);
        }
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$2 = nestedScrollNode$onPostFling$1;
        Object objO = nestedScrollNode$onPostFling$2.f7483c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = nestedScrollNode$onPostFling$2.f7485e;
        e eVarB1 = null;
        if (i3 == 0) {
            l.b(objO);
            a aVar = this.o;
            nestedScrollNode$onPostFling$2.f7482a = j2;
            nestedScrollNode$onPostFling$2.b = j3;
            nestedScrollNode$onPostFling$2.f7485e = 1;
            objO = aVar.o(j2, j3, nestedScrollNode$onPostFling$2);
            if (objO != coroutineSingletons) {
                j4 = j3;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            long j6 = nestedScrollNode$onPostFling$2.b;
            long j7 = nestedScrollNode$onPostFling$2.f7482a;
            l.b(objO);
            j4 = j6;
            j2 = j7;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j5 = nestedScrollNode$onPostFling$2.f7482a;
            l.b(objO);
        }
        jI2 = ((q) objO).i();
        jI = j5;
        return q.a(q.f(jI, jI2));
        jI = ((q) objO).i();
        boolean z = this.n;
        if (!z) {
            eVarB1 = this.q;
        } else if (z) {
            eVarB1 = b1();
        }
        a aVar2 = eVarB1;
        if (aVar2 != null) {
            long jF = q.f(j2, jI);
            long jE = q.e(j4, jI);
            nestedScrollNode$onPostFling$2.f7482a = jI;
            nestedScrollNode$onPostFling$2.f7485e = 2;
            objO = aVar2.o(jF, jE, nestedScrollNode$onPostFling$2);
            if (objO != coroutineSingletons) {
                j5 = jI;
                jI2 = ((q) objO).i();
                jI = j5;
            }
            return coroutineSingletons;
        }
        jI2 = 0;
        return q.a(q.f(jI, jI2));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r9 == r1) goto L27;
     */
    @Override // androidx.compose.ui.input.nestedscroll.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z0(long j2, kotlin.coroutines.d dVar) {
        NestedScrollNode$onPreFling$1 nestedScrollNode$onPreFling$1;
        long jI;
        long j3;
        if (dVar instanceof NestedScrollNode$onPreFling$1) {
            nestedScrollNode$onPreFling$1 = (NestedScrollNode$onPreFling$1) dVar;
            int i2 = nestedScrollNode$onPreFling$1.f7488d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPreFling$1.f7488d = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPreFling$1 = new NestedScrollNode$onPreFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            nestedScrollNode$onPreFling$1 = new NestedScrollNode$onPreFling$1(this, (ContinuationImpl) dVar);
        }
        Object objZ0 = nestedScrollNode$onPreFling$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = nestedScrollNode$onPreFling$1.f7488d;
        if (i3 != 0) {
            if (i3 == 1) {
                j2 = nestedScrollNode$onPreFling$1.f7486a;
                l.b(objZ0);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = nestedScrollNode$onPreFling$1.f7486a;
                l.b(objZ0);
            }
            return q.a(q.f(j3, ((q) objZ0).i()));
        }
        l.b(objZ0);
        e eVarB1 = this.n ? b1() : null;
        if (eVarB1 != null) {
            nestedScrollNode$onPreFling$1.f7486a = j2;
            nestedScrollNode$onPreFling$1.f7488d = 1;
            objZ0 = eVarB1.z0(j2, nestedScrollNode$onPreFling$1);
        } else {
            jI = 0;
            a aVar = this.o;
            long jE = q.e(j2, jI);
            nestedScrollNode$onPreFling$1.f7486a = jI;
            nestedScrollNode$onPreFling$1.f7488d = 2;
            objZ0 = aVar.z0(jE, nestedScrollNode$onPreFling$1);
            if (objZ0 != coroutineSingletons) {
                j3 = jI;
                return q.a(q.f(j3, ((q) objZ0).i()));
            }
        }
        return coroutineSingletons;
        jI = ((q) objZ0).i();
        a aVar2 = this.o;
        long jE2 = q.e(j2, jI);
        nestedScrollNode$onPreFling$1.f7486a = jI;
        nestedScrollNode$onPreFling$1.f7488d = 2;
        objZ0 = aVar2.z0(jE2, nestedScrollNode$onPreFling$1);
        if (objZ0 != coroutineSingletons) {
            j3 = jI;
            return q.a(q.f(j3, ((q) objZ0).i()));
        }
        return coroutineSingletons;
    }
}
