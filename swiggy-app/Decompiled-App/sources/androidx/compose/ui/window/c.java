package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.g0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x011c  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void a(final Function0 function0, m mVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar2, final int i2, final int i3) {
        int i4;
        m mVar3;
        int i5;
        boolean z;
        final m mVar4;
        y1 y1VarW;
        View view;
        androidx.compose.ui.unit.d dVar;
        final LayoutDirection layoutDirection;
        g0 g0VarV;
        final h1 h1VarW;
        Object objU;
        w0 w0Var;
        UUID uuid;
        boolean zE;
        Object objU2;
        final o oVar;
        boolean zI;
        Object objU3;
        boolean z2;
        boolean zE2;
        Object objU4;
        int i6;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(826668973);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                mVar3 = mVar;
                i4 |= i0Var.g(mVar3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (i0Var.i(fVar)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i5 = i4;
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                if (i7 != 0) {
                    mVar4 = new m(7, false, false);
                } else {
                    mVar4 = mVar3;
                }
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                g0VarV = androidx.compose.runtime.t.v(i0Var);
                h1VarW = androidx.compose.runtime.t.w(fVar, i0Var);
                Object[] objArr = new Object[0];
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = AndroidDialog_androidKt$Dialog$dialogId$1$1.b;
                    i0Var.t0(objU);
                }
                uuid = (UUID) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU, i0Var, 48);
                zE = i0Var.e(mVar4.f8847g) | i0Var.g(view) | i0Var.g(dVar) | i0Var.g(null);
                objU2 = i0Var.U();
                if (zE || objU2 == w0Var) {
                    o oVar2 = new o(function0, mVar4, view, layoutDirection, dVar, uuid);
                    androidx.compose.runtime.internal.f fVar2 = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Number) obj2).intValue();
                            i0 i0Var2 = (i0) mVar5;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Object objU5 = i0Var2.U();
                                if (objU5 == androidx.compose.runtime.l.f6605a) {
                                    objU5 = AndroidDialog_androidKt$Dialog$dialog$1$1$1$1$1.b;
                                    i0Var2.t0(objU5);
                                }
                                c.b(androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU5), (Function2) h1VarW.getValue(), i0Var2, 0);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, true, -1338939603);
                    l lVar = oVar2.f8852h;
                    lVar.setParentCompositionContext(g0VarV);
                    ((w2) lVar.f8839k).setValue(fVar2);
                    lVar.o = true;
                    lVar.d();
                    i0Var.t0(oVar2);
                    objU2 = oVar2;
                }
                oVar = (o) objU2;
                zI = i0Var.i(oVar);
                objU3 = i0Var.U();
                if (zI || objU3 == w0Var) {
                    objU3 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            o oVar3 = oVar;
                            oVar3.show();
                            return new androidx.activity.compose.e(oVar3, 6);
                        }
                    };
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.e(oVar, (Function1) objU3, i0Var);
                boolean zI2 = i0Var.i(oVar);
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zE2 = zI2 | z2 | ((i5 & 112) == 32) | i0Var.e(layoutDirection.ordinal());
                objU4 = i0Var.U();
                if (zE2 || objU4 == w0Var) {
                    objU4 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            oVar.d(function0, mVar4, layoutDirection);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.j.k((Function0) objU4, i0Var);
            } else {
                i0Var.c0();
                mVar4 = mVar3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        c.a(function0, mVar4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        mVar3 = mVar;
        if ((i2 & 384) == 0) {
            if (i0Var.i(fVar)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i4 |= i6;
        }
        i5 = i4;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            if (i7 != 0) {
                mVar4 = new m(7, false, false);
            } else {
                mVar4 = mVar3;
            }
            view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            layoutDirection = (LayoutDirection) i0Var.k(i1.n);
            g0VarV = androidx.compose.runtime.t.v(i0Var);
            h1VarW = androidx.compose.runtime.t.w(fVar, i0Var);
            Object[] objArr2 = new Object[0];
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = AndroidDialog_androidKt$Dialog$dialogId$1$1.b;
                i0Var.t0(objU);
            }
            uuid = (UUID) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU, i0Var, 48);
            zE = i0Var.e(mVar4.f8847g) | i0Var.g(view) | i0Var.g(dVar) | i0Var.g(null);
            objU2 = i0Var.U();
            if (zE) {
                o oVar3 = new o(function0, mVar4, view, layoutDirection, dVar, uuid);
                androidx.compose.runtime.internal.f fVar3 = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Number) obj2).intValue();
                        i0 i0Var2 = (i0) mVar5;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            Object objU5 = i0Var2.U();
                            if (objU5 == androidx.compose.runtime.l.f6605a) {
                                objU5 = AndroidDialog_androidKt$Dialog$dialog$1$1$1$1$1.b;
                                i0Var2.t0(objU5);
                            }
                            c.b(androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU5), (Function2) h1VarW.getValue(), i0Var2, 0);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -1338939603);
                l lVar2 = oVar3.f8852h;
                lVar2.setParentCompositionContext(g0VarV);
                ((w2) lVar2.f8839k).setValue(fVar3);
                lVar2.o = true;
                lVar2.d();
                i0Var.t0(oVar3);
                objU2 = oVar3;
            } else {
                o oVar4 = new o(function0, mVar4, view, layoutDirection, dVar, uuid);
                androidx.compose.runtime.internal.f fVar4 = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Number) obj2).intValue();
                        i0 i0Var2 = (i0) mVar5;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            Object objU5 = i0Var2.U();
                            if (objU5 == androidx.compose.runtime.l.f6605a) {
                                objU5 = AndroidDialog_androidKt$Dialog$dialog$1$1$1$1$1.b;
                                i0Var2.t0(objU5);
                            }
                            c.b(androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU5), (Function2) h1VarW.getValue(), i0Var2, 0);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -1338939603);
                l lVar3 = oVar4.f8852h;
                lVar3.setParentCompositionContext(g0VarV);
                ((w2) lVar3.f8839k).setValue(fVar4);
                lVar3.o = true;
                lVar3.d();
                i0Var.t0(oVar4);
                objU2 = oVar4;
            }
            oVar = (o) objU2;
            zI = i0Var.i(oVar);
            objU3 = i0Var.U();
            if (zI) {
                objU3 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        o oVar5 = oVar;
                        oVar5.show();
                        return new androidx.activity.compose.e(oVar5, 6);
                    }
                };
                i0Var.t0(objU3);
            } else {
                objU3 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        o oVar5 = oVar;
                        oVar5.show();
                        return new androidx.activity.compose.e(oVar5, 6);
                    }
                };
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.e(oVar, (Function1) objU3, i0Var);
            boolean zI3 = i0Var.i(oVar);
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zE2 = zI3 | z2 | ((i5 & 112) == 32) | i0Var.e(layoutDirection.ordinal());
            objU4 = i0Var.U();
            if (zE2) {
                objU4 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        oVar.d(function0, mVar4, layoutDirection);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU4);
            } else {
                objU4 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        oVar.d(function0, mVar4, layoutDirection);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.k((Function0) objU4, i0Var);
        } else {
            i0Var.c0();
            mVar4 = mVar3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    c.a(function0, mVar4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final androidx.compose.ui.q qVar, final Function2 function2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1090521195);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = b.b;
                i0Var.t0(objU);
            }
            z0 z0Var = (z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            int i4 = (((((i3 << 3) & 112) | (((i3 >> 3) & 14) | 384)) << 6) & 896) | 6;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            function2.invoke(i0Var, Integer.valueOf((i4 >> 6) & 14));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    c.b(qVar, function2, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
