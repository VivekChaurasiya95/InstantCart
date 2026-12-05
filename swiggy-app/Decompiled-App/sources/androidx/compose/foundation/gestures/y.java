package androidx.compose.foundation.gestures;

import androidx.compose.foundation.f2;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.t1;
import androidx.compose.ui.platform.r2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends androidx.compose.ui.node.j implements t1, androidx.compose.ui.input.indirect.c, androidx.compose.ui.node.h, androidx.compose.foundation.u0 {
    public p A;
    public o B;
    public n C;
    public d0 D;
    public in.swiggy.android.mvvm.home.e1 E;
    public n1 G;
    public j0 H;
    public Orientation q;
    public Function1 r;
    public boolean s;
    public androidx.compose.foundation.interaction.l t;
    public androidx.compose.foundation.w0 u;
    public kotlinx.coroutines.channels.b v;
    public androidx.compose.foundation.interaction.b w;
    public boolean x;
    public boolean y;
    public m z;
    public long F = 9205357640488583168L;
    public long I = 0;

    public y(Function1 function1, boolean z, androidx.compose.foundation.interaction.l lVar, Orientation orientation) {
        this.q = orientation;
        this.r = function1;
        this.s = z;
        this.t = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d1(y yVar, ContinuationImpl continuationImpl) {
        DragGestureNode$processDragCancel$1 dragGestureNode$processDragCancel$1;
        if (continuationImpl instanceof DragGestureNode$processDragCancel$1) {
            dragGestureNode$processDragCancel$1 = (DragGestureNode$processDragCancel$1) continuationImpl;
            int i2 = dragGestureNode$processDragCancel$1.f3128c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragCancel$1.f3128c = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureNode$processDragCancel$1 = new DragGestureNode$processDragCancel$1(yVar, continuationImpl);
            }
        } else {
            dragGestureNode$processDragCancel$1 = new DragGestureNode$processDragCancel$1(yVar, continuationImpl);
        }
        Object obj = dragGestureNode$processDragCancel$1.f3127a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dragGestureNode$processDragCancel$1.f3128c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            androidx.compose.foundation.interaction.b bVar = yVar.w;
            if (bVar != null) {
                androidx.compose.foundation.interaction.l lVar = yVar.t;
                if (lVar != null) {
                    androidx.compose.foundation.interaction.a aVar = new androidx.compose.foundation.interaction.a(bVar);
                    dragGestureNode$processDragCancel$1.f3128c = 1;
                    if (lVar.a(aVar, dragGestureNode$processDragCancel$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            yVar.n1(new t(0L, false));
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        yVar.w = null;
        yVar.n1(new t(0L, false));
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e1(y yVar, s sVar, ContinuationImpl continuationImpl) {
        DragGestureNode$processDragStart$1 dragGestureNode$processDragStart$1;
        androidx.compose.foundation.interaction.l lVar;
        androidx.compose.foundation.interaction.b bVar;
        s sVar2;
        androidx.compose.foundation.interaction.b bVar2;
        if (continuationImpl instanceof DragGestureNode$processDragStart$1) {
            dragGestureNode$processDragStart$1 = (DragGestureNode$processDragStart$1) continuationImpl;
            int i2 = dragGestureNode$processDragStart$1.f3132e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragStart$1.f3132e = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureNode$processDragStart$1 = new DragGestureNode$processDragStart$1(yVar, continuationImpl);
            }
        } else {
            dragGestureNode$processDragStart$1 = new DragGestureNode$processDragStart$1(yVar, continuationImpl);
        }
        Object obj = dragGestureNode$processDragStart$1.f3130c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dragGestureNode$processDragStart$1.f3132e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            androidx.compose.foundation.interaction.b bVar3 = yVar.w;
            if (bVar3 != null && (lVar = yVar.t) != null) {
                androidx.compose.foundation.interaction.a aVar = new androidx.compose.foundation.interaction.a(bVar3);
                dragGestureNode$processDragStart$1.f3129a = sVar;
                dragGestureNode$processDragStart$1.f3132e = 1;
                if (lVar.a(aVar, dragGestureNode$processDragStart$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            yVar.w = bVar;
            yVar.m1(sVar.a());
            return Unit.f87273a;
        }
        if (i3 == 1) {
            sVar = dragGestureNode$processDragStart$1.f3129a;
            kotlin.l.b(obj);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar2 = dragGestureNode$processDragStart$1.b;
            sVar2 = dragGestureNode$processDragStart$1.f3129a;
            kotlin.l.b(obj);
        }
        bVar = bVar2;
        sVar = sVar2;
        yVar.w = bVar;
        yVar.m1(sVar.a());
        return Unit.f87273a;
        bVar = new androidx.compose.foundation.interaction.b();
        androidx.compose.foundation.interaction.l lVar2 = yVar.t;
        if (lVar2 != null) {
            dragGestureNode$processDragStart$1.f3129a = sVar;
            dragGestureNode$processDragStart$1.b = bVar;
            dragGestureNode$processDragStart$1.f3132e = 2;
            if (lVar2.a(bVar, dragGestureNode$processDragStart$1) != coroutineSingletons) {
                sVar2 = sVar;
                bVar2 = bVar;
                bVar = bVar2;
                sVar = sVar2;
            }
            return coroutineSingletons;
        }
        yVar.w = bVar;
        yVar.m1(sVar.a());
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f1(y yVar, t tVar, ContinuationImpl continuationImpl) {
        DragGestureNode$processDragStop$1 dragGestureNode$processDragStop$1;
        if (continuationImpl instanceof DragGestureNode$processDragStop$1) {
            dragGestureNode$processDragStop$1 = (DragGestureNode$processDragStop$1) continuationImpl;
            int i2 = dragGestureNode$processDragStop$1.f3135d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragStop$1.f3135d = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureNode$processDragStop$1 = new DragGestureNode$processDragStop$1(yVar, continuationImpl);
            }
        } else {
            dragGestureNode$processDragStop$1 = new DragGestureNode$processDragStop$1(yVar, continuationImpl);
        }
        Object obj = dragGestureNode$processDragStop$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dragGestureNode$processDragStop$1.f3135d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            androidx.compose.foundation.interaction.b bVar = yVar.w;
            if (bVar != null) {
                androidx.compose.foundation.interaction.l lVar = yVar.t;
                if (lVar != null) {
                    androidx.compose.foundation.interaction.c cVar = new androidx.compose.foundation.interaction.c(bVar);
                    dragGestureNode$processDragStop$1.f3133a = tVar;
                    dragGestureNode$processDragStop$1.f3135d = 1;
                    if (lVar.a(cVar, dragGestureNode$processDragStop$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            yVar.n1(tVar);
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tVar = dragGestureNode$processDragStop$1.f3133a;
        kotlin.l.b(obj);
        yVar.w = null;
        yVar.n1(tVar);
        return Unit.f87273a;
    }

    public static void k1(y yVar, androidx.compose.ui.input.pointer.q qVar, long j2, long j3, int i2) {
        if ((i2 & 4) != 0) {
            j3 = 0;
        }
        o oVar = yVar.B;
        if (oVar == null) {
            oVar = new o();
            yVar.B = oVar;
        }
        oVar.o(qVar);
        oVar.p(j2);
        n1 n1Var = yVar.G;
        Orientation orientation = yVar.q;
        if (n1Var == null) {
            yVar.G = new n1(orientation);
        } else {
            n1Var.K(orientation);
            n1 n1Var2 = yVar.G;
            if (n1Var2 != null) {
                n1Var2.I(j3);
            }
        }
        oVar.q(false);
        yVar.D = oVar;
    }

    @Override // androidx.compose.foundation.u0
    public final boolean F(androidx.compose.ui.input.pointer.q qVar) {
        if (androidx.compose.ui.input.pointer.y.b(qVar)) {
            return this.s;
        }
        if (!androidx.compose.ui.input.pointer.y.d(qVar)) {
            if (this.G == null) {
                this.G = new n1(this.q);
            }
            float f2 = ((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).f();
            long j2 = androidx.compose.ui.input.pointer.y.j(qVar);
            n1 n1Var = this.G;
            if (n1Var == null) {
                com.google.gson.internal.c.t("Touch slop detector not initialized.");
                return false;
            }
            if (!androidx.compose.ui.geometry.b.b(n1Var.E(f2, j2, false), 9205357640488583168L) && n1Var.G(j2)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.input.indirect.c
    public final void F0(androidx.compose.foundation.lazy.staggeredgrid.j jVar, PointerEventPass pointerEventPass) {
        if (this.u == null) {
            androidx.compose.foundation.w0 w0VarD = f2.d(this);
            a1(w0VarD);
            this.u = w0VarD;
        }
        if (this.s) {
            if (this.H == null) {
                this.H = new j0(this);
            }
            j0 j0Var = this.H;
            if (j0Var != null) {
                j0Var.d(jVar, pointerEventPass);
            }
        }
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.x = false;
        g1();
        this.I = 0L;
        androidx.compose.foundation.w0 w0Var = this.u;
        if (w0Var != null) {
            b1(w0Var);
        }
        this.u = null;
    }

    @Override // androidx.compose.foundation.u0
    public final boolean f0(androidx.compose.ui.input.indirect.b bVar) {
        return d0.g(bVar) && this.s;
    }

    public final void g1() {
        androidx.compose.foundation.interaction.b bVar = this.w;
        if (bVar != null) {
            androidx.compose.foundation.interaction.l lVar = this.t;
            if (lVar != null) {
                lVar.b(new androidx.compose.foundation.interaction.a(bVar));
            }
            this.w = null;
        }
    }

    public abstract Object h1(Function2 function2, kotlin.coroutines.d dVar);

    public final void i1() {
        m mVar = this.z;
        if (mVar == null) {
            mVar = new m();
            this.z = mVar;
        }
        mVar.n(DragDetectionState$AwaitDown$AwaitTouchSlop.NotInitialized);
        mVar.o(false);
        this.D = mVar;
    }

    public final void j1(androidx.compose.ui.input.pointer.q qVar, long j2, n1 n1Var) {
        n nVar = this.C;
        if (nVar == null) {
            nVar = new n();
            this.C = nVar;
        }
        nVar.n(qVar);
        nVar.o(j2);
        n1.J(n1Var);
        this.D = nVar;
    }

    @Override // androidx.compose.ui.node.t1
    public final void k0() {
        if (this.y) {
            i1();
            if (this.x) {
                o1().g(q.f3411a);
            }
            this.E = null;
        }
        this.y = false;
    }

    public final void l1(u uVar) {
        if ((uVar instanceof s) && !this.x) {
            this.x = true;
            t1();
        }
        o1().g(uVar);
    }

    public abstract void m1(long j2);

    public abstract void n1(t tVar);

    public final kotlinx.coroutines.channels.e o1() {
        kotlinx.coroutines.channels.b bVar = this.v;
        if (bVar != null) {
            return bVar;
        }
        com.google.gson.internal.c.t("Events channel not initialized.");
        return null;
    }

    public final in.swiggy.android.mvvm.home.e1 p1() {
        in.swiggy.android.mvvm.home.e1 e1Var = this.E;
        if (e1Var != null) {
            return e1Var;
        }
        com.google.gson.internal.c.t("Velocity Tracker not initialized.");
        return null;
    }

    public final void q1(long j2, androidx.compose.ui.input.pointer.q qVar) {
        long jQ = androidx.compose.ui.node.k.i(this.f7911a).Q(0L);
        if (!androidx.compose.ui.geometry.b.b(this.F, 9205357640488583168L) && !androidx.compose.ui.geometry.b.b(jQ, this.F)) {
            this.I = androidx.compose.ui.geometry.b.g(this.I, androidx.compose.ui.geometry.b.f(jQ, this.F));
        }
        this.F = jQ;
        in.swiggy.android.restaurantlistingpage.repeatitems.e.e(p1(), qVar, this.I);
        o1().g(new r(j2, false));
    }

    public final void r1(androidx.compose.ui.input.pointer.q qVar, androidx.compose.ui.input.pointer.q qVar2, long j2) {
        if (this.E == null) {
            this.E = new in.swiggy.android.mvvm.home.e1(11);
        }
        in.swiggy.android.restaurantlistingpage.repeatitems.e.d(p1(), qVar);
        long jF = androidx.compose.ui.geometry.b.f(qVar2.e(), j2);
        this.I = 0L;
        if (((Boolean) this.r.invoke(androidx.compose.ui.input.pointer.a0.a(qVar.j()))).booleanValue()) {
            if (!this.x) {
                if (this.v == null) {
                    this.v = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
                }
                t1();
            }
            this.F = androidx.compose.ui.node.k.i(this).Q(0L);
            o1().g(new s(jF));
        }
    }

    public abstract boolean s1();

    public final void t1() {
        this.x = true;
        if (this.v == null) {
            this.v = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
        }
        kotlinx.coroutines.n.w(O0(), null, null, new DragGestureNode$startListeningForEvents$1(this, null), 3);
    }

    public final void u1(Function1 function1, boolean z, androidx.compose.foundation.interaction.l lVar, Orientation orientation, boolean z2) {
        this.r = function1;
        boolean z3 = true;
        if (this.s != z) {
            this.s = z;
            if (!z) {
                g1();
                this.H = null;
            }
            z2 = true;
        }
        if (!Intrinsics.e(this.t, lVar)) {
            g1();
            this.t = lVar;
        }
        if (this.q != orientation) {
            this.q = orientation;
        } else {
            z3 = z2;
        }
        if (z3) {
            if (this.y) {
                i1();
                if (this.x) {
                    o1().g(q.f3411a);
                }
                this.E = null;
            }
            j0 j0Var = this.H;
            if (j0Var != null) {
                j0Var.f();
            }
        }
    }

    @Override // androidx.compose.ui.input.indirect.c
    public final void w0() {
        j0 j0Var = this.H;
        if (j0Var != null) {
            j0Var.f();
        }
    }

    public void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z = true;
        this.y = true;
        if (this.u == null) {
            androidx.compose.foundation.w0 w0VarD = f2.d(this);
            a1(w0VarD);
            this.u = w0VarD;
        }
        if (this.s) {
            if (this.D == null) {
                m mVar = this.z;
                if (mVar == null) {
                    mVar = new m();
                    this.z = mVar;
                }
                this.D = mVar;
            }
            d0 d0Var = this.D;
            if (d0Var == null) {
                com.google.gson.internal.c.t("currentDragState should not be null");
                return;
            }
            if (d0Var instanceof m) {
                m mVar2 = (m) d0Var;
                if (!jVar.f7545a.isEmpty() && k1.f(jVar, false)) {
                    androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) CollectionsKt.U(jVar.f7545a);
                    DragDetectionState$AwaitDown$AwaitTouchSlop dragDetectionState$AwaitDown$AwaitTouchSlopL = x.f3478a[mVar2.l().ordinal()] == 1 ? !s1() ? DragDetectionState$AwaitDown$AwaitTouchSlop.Yes : DragDetectionState$AwaitDown$AwaitTouchSlop.No : mVar2.l();
                    mVar2.n(dragDetectionState$AwaitDown$AwaitTouchSlopL);
                    if (pointerEventPass == PointerEventPass.Initial && dragDetectionState$AwaitDown$AwaitTouchSlopL == DragDetectionState$AwaitDown$AwaitTouchSlop.No) {
                        qVar.a();
                        mVar2.o(true);
                    }
                    if (pointerEventPass == PointerEventPass.Main) {
                        if (dragDetectionState$AwaitDown$AwaitTouchSlopL == DragDetectionState$AwaitDown$AwaitTouchSlop.Yes) {
                            k1(this, qVar, qVar.d(), 0L, 12);
                            return;
                        }
                        if (mVar2.m()) {
                            r1(qVar, qVar, 0L);
                            q1(0L, qVar);
                            long jD = qVar.d();
                            p pVar = this.A;
                            if (pVar == null) {
                                pVar = new p();
                                this.A = pVar;
                            }
                            pVar.m(jD);
                            this.D = pVar;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            Object obj4 = null;
            if (!(d0Var instanceof o)) {
                if (d0Var instanceof n) {
                    n nVar = (n) d0Var;
                    if (pointerEventPass != PointerEventPass.Final) {
                        return;
                    }
                    List list = jVar.f7545a;
                    List list2 = list;
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (((androidx.compose.ui.input.pointer.q) list.get(i2)).l()) {
                            z = false;
                            break;
                        }
                    }
                    int size2 = list2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (((androidx.compose.ui.input.pointer.q) list.get(i3)).f()) {
                            if (list.isEmpty()) {
                                break;
                            }
                            if (z) {
                                long jE = ((androidx.compose.ui.input.pointer.q) CollectionsKt.U(list)).e();
                                androidx.compose.ui.input.pointer.q qVarL = nVar.l();
                                qVarL.getClass();
                                long jF = androidx.compose.ui.geometry.b.f(jE, qVarL.e());
                                androidx.compose.ui.input.pointer.q qVarL2 = nVar.l();
                                if (qVarL2 != null) {
                                    k1(this, qVarL2, nVar.m(), jF, 8);
                                    return;
                                } else {
                                    com.google.gson.internal.c.t("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    i1();
                    return;
                }
                if (!(d0Var instanceof p)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                p pVar2 = (p) d0Var;
                if (pointerEventPass != PointerEventPass.Main) {
                    return;
                }
                long jL = pVar2.l();
                List list3 = jVar.f7545a;
                int size3 = list3.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj = null;
                        break;
                    }
                    obj = list3.get(i4);
                    if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.pointer.q) obj).d(), jL)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) obj;
                if (qVar2 == null) {
                    return;
                }
                boolean zD = androidx.compose.ui.input.pointer.y.d(qVar2);
                Object obj5 = q.f3411a;
                if (!zD) {
                    if (qVar2.l()) {
                        o1().g(obj5);
                        return;
                    } else {
                        if (androidx.compose.ui.geometry.b.c(androidx.compose.ui.input.pointer.y.k(qVar2)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            return;
                        }
                        q1(androidx.compose.ui.input.pointer.y.j(qVar2), qVar2);
                        qVar2.a();
                        return;
                    }
                }
                List list4 = jVar.f7545a;
                int size4 = list4.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    Object obj6 = list4.get(i5);
                    if (((androidx.compose.ui.input.pointer.q) obj6).f()) {
                        obj4 = obj6;
                        break;
                    }
                }
                androidx.compose.ui.input.pointer.q qVar3 = (androidx.compose.ui.input.pointer.q) obj4;
                if (qVar3 != null) {
                    pVar2.m(qVar3.d());
                    return;
                }
                if (qVar2.l() || !androidx.compose.ui.input.pointer.y.d(qVar2)) {
                    o1().g(obj5);
                } else {
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.d(p1(), qVar2);
                    float fE = ((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).e();
                    long jQ = p1().q(com.facebook.appevents.codeless.i.k(fE, fE));
                    p1().D();
                    o1().g(new t(a0.a(jQ), false));
                    this.y = false;
                }
                i1();
                return;
            }
            o oVar = (o) d0Var;
            if (pointerEventPass == PointerEventPass.Initial) {
                return;
            }
            List list5 = jVar.f7545a;
            List list6 = list5;
            int size5 = list6.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size5) {
                    obj2 = null;
                    break;
                }
                obj2 = list5.get(i6);
                if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.pointer.q) obj2).d(), oVar.m())) {
                    break;
                } else {
                    i6++;
                }
            }
            androidx.compose.ui.input.pointer.q qVar4 = (androidx.compose.ui.input.pointer.q) obj2;
            if (qVar4 == null) {
                int size6 = list6.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list5.get(i7);
                    if (((androidx.compose.ui.input.pointer.q) obj3).f()) {
                        break;
                    } else {
                        i7++;
                    }
                }
                qVar4 = (androidx.compose.ui.input.pointer.q) obj3;
                if (qVar4 == null) {
                    i1();
                    return;
                }
                oVar.p(qVar4.d());
            }
            if (pointerEventPass == PointerEventPass.Main) {
                if (qVar4.l()) {
                    androidx.compose.ui.input.pointer.q qVarL3 = oVar.l();
                    if (qVarL3 == null) {
                        com.google.gson.internal.c.t("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long jM = oVar.m();
                    n1 n1Var = this.G;
                    if (n1Var == null) {
                        com.google.gson.internal.c.t("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    j1(qVarL3, jM, n1Var);
                } else if (androidx.compose.ui.input.pointer.y.d(qVar4)) {
                    int size7 = list6.size();
                    for (int i8 = 0; i8 < size7; i8++) {
                        Object obj7 = list5.get(i8);
                        if (((androidx.compose.ui.input.pointer.q) obj7).f()) {
                            obj4 = obj7;
                            break;
                        }
                    }
                    androidx.compose.ui.input.pointer.q qVar5 = (androidx.compose.ui.input.pointer.q) obj4;
                    if (qVar5 == null) {
                        i1();
                    } else {
                        oVar.p(qVar5.d());
                    }
                } else {
                    float fJ = w.j((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t), qVar4.j());
                    n1 n1Var2 = this.G;
                    if (n1Var2 == null) {
                        com.google.gson.internal.c.t("Touch slop detector not initialized.");
                        return;
                    }
                    long jE2 = n1Var2.E(fJ, androidx.compose.ui.input.pointer.y.k(qVar4), true);
                    if ((9223372034707292159L & jE2) != 9205357640488583168L) {
                        boolean zF = F(qVar4);
                        androidx.compose.foundation.u0 u0VarE = f2.e(this);
                        boolean z2 = u0VarE != null && u0VarE.F(qVar4);
                        if (zF || !z2) {
                            qVar4.a();
                            androidx.compose.ui.input.pointer.q qVarL4 = oVar.l();
                            qVarL4.getClass();
                            r1(qVarL4, qVar4, jE2);
                            q1(jE2, qVar4);
                            long jD2 = qVar4.d();
                            p pVar3 = this.A;
                            if (pVar3 == null) {
                                pVar3 = new p();
                                this.A = pVar3;
                            }
                            pVar3.m(jD2);
                            this.D = pVar3;
                        } else {
                            oVar.q(true);
                        }
                    } else {
                        oVar.q(true);
                    }
                }
            }
            if (pointerEventPass == PointerEventPass.Final && oVar.n()) {
                if (!qVar4.l()) {
                    oVar.q(false);
                    return;
                }
                androidx.compose.ui.input.pointer.q qVarL5 = oVar.l();
                if (qVarL5 == null) {
                    com.google.gson.internal.c.t("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long jM2 = oVar.m();
                n1 n1Var3 = this.G;
                if (n1Var3 != null) {
                    j1(qVarL5, jM2, n1Var3);
                } else {
                    com.google.gson.internal.c.t("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }
}
