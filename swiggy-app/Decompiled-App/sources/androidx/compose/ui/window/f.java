package androidx.compose.ui.window;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.g0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.x;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f8832a = new x(AndroidPopup_androidKt$LocalPopupTestTag$1.b);
    public static final x b = new x(AndroidPopup_androidKt$LocalIsInPopupLayout$1.b);

    /* JADX WARN: Code duplicated, block: B:101:0x0227  */
    /* JADX WARN: Code duplicated, block: B:102:0x022b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0252  */
    /* JADX WARN: Code duplicated, block: B:107:0x025c  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:58:0x011c  */
    /* JADX WARN: Code duplicated, block: B:59:0x011e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:73:0x0162  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x019e  */
    /* JADX WARN: Code duplicated, block: B:86:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0201  */
    public static final void a(u uVar, Function0 function0, final v vVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        Function0 function1;
        v vVar2;
        int i5;
        boolean z;
        final Function0 function2;
        y1 y1VarW;
        final Function0 function3;
        View view;
        androidx.compose.ui.unit.d dVar;
        String str;
        final LayoutDirection layoutDirection;
        g0 g0VarV;
        final h1 h1VarW;
        Object objU;
        w0 w0Var;
        UUID uuid;
        boolean zBooleanValue;
        Object objU2;
        String str2;
        kotlin.coroutines.d dVar2;
        boolean z2;
        final q qVar;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        boolean zG;
        Object objU3;
        boolean z5;
        boolean z6;
        boolean zG2;
        Object objU4;
        boolean z7;
        Object objU5;
        boolean zI;
        Object objU6;
        boolean zI2;
        Object objU7;
        boolean zI3;
        Object objU8;
        Function0 function4;
        int i8;
        int i9;
        final u uVar2 = uVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1772091631);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(uVar2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                function1 = function0;
                i4 |= i0Var.i(function1) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                vVar2 = vVar;
                if (i0Var.g(vVar2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i4 |= i9;
            } else {
                vVar2 = vVar;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.i(fVar)) {
                    i8 = Barcode.FORMAT_PDF417;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i5 = i4;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                if (i10 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                str = (String) i0Var.k(f8832a);
                layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                g0VarV = androidx.compose.runtime.t.v(i0Var);
                h1VarW = androidx.compose.runtime.t.w(fVar, i0Var);
                Object[] objArr = new Object[0];
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = AndroidPopup_androidKt$Popup$popupId$1$1.b;
                    i0Var.t0(objU);
                }
                uuid = (UUID) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU, i0Var, 48);
                zBooleanValue = ((Boolean) i0Var.k(b)).booleanValue();
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    str2 = str;
                    dVar2 = null;
                    z2 = false;
                    final q qVar2 = new q(function3, vVar2, str2, view, dVar, uVar2, uuid, zBooleanValue);
                    uVar2 = uVar2;
                    qVar2.n(g0VarV, new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Number) obj2).intValue();
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                w1 w1VarA = f.b.a(Boolean.TRUE);
                                final q qVar3 = qVar2;
                                final h1 h1Var = h1VarW;
                                androidx.compose.runtime.j.a(w1VarA, androidx.compose.runtime.internal.g.d(1022273628, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                        int iIntValue2 = ((Number) obj4).intValue();
                                        i0 i0Var3 = (i0) mVar3;
                                        if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            Object objU9 = i0Var3.U();
                                            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                            if (objU9 == w0Var2) {
                                                objU9 = AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1$1$1.b;
                                                i0Var3.t0(objU9);
                                            }
                                            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU9);
                                            final q qVar4 = qVar3;
                                            boolean zI4 = i0Var3.i(qVar4);
                                            Object objU10 = i0Var3.U();
                                            if (zI4 || objU10 == w0Var2) {
                                                objU10 = new Function1<androidx.compose.ui.unit.m, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1$2$1
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj5) {
                                                        androidx.compose.ui.unit.m mVar4 = new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj5).f8737a);
                                                        q qVar5 = qVar4;
                                                        qVar5.m15setPopupContentSizefhxjrPA(mVar4);
                                                        qVar5.r();
                                                        return Unit.f87273a;
                                                    }
                                                };
                                                i0Var3.t0(objU10);
                                            }
                                            androidx.compose.ui.q qVarJ = y.j(f0.h(qVarB, (Function1) objU10), qVar4.getCanCalculatePosition() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                            x xVar = f.f8832a;
                                            Function2 function5 = (Function2) h1Var.getValue();
                                            Object objU11 = i0Var3.U();
                                            if (objU11 == w0Var2) {
                                                objU11 = b.f8829c;
                                                i0Var3.t0(objU11);
                                            }
                                            z0 z0Var = (z0) objU11;
                                            int iHashCode = Long.hashCode(i0Var3.T);
                                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarJ);
                                            androidx.compose.ui.node.g.N0.getClass();
                                            Function0 function6 = androidx.compose.ui.node.f.b;
                                            i0Var3.n0();
                                            if (i0Var3.S) {
                                                i0Var3.l(function6);
                                            } else {
                                                i0Var3.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var3, z0Var, androidx.compose.ui.node.f.f7797g);
                                            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                                            function5.invoke(i0Var3, 0);
                                            i0Var3.s(true);
                                        } else {
                                            i0Var3.c0();
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var2), i0Var2, 56);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, true, -297523940));
                    i0Var.t0(qVar2);
                    objU2 = qVar2;
                } else {
                    str2 = str;
                    dVar2 = null;
                    z2 = false;
                }
                qVar = (q) objU2;
                boolean zI4 = i0Var.i(qVar);
                i6 = i5 & 112;
                if (i6 == 32) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                boolean z8 = zI4 | z3;
                i7 = i5 & 896;
                if (i7 == 256) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                zG = z8 | z4 | i0Var.g(str2) | i0Var.e(layoutDirection.ordinal());
                objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    final String str3 = str2;
                    Function1<d0, c0> function5 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            q qVar3 = qVar;
                            qVar3.p.addView(qVar3, qVar3.q);
                            qVar3.o(function3, vVar, str3, layoutDirection);
                            return new androidx.activity.compose.e(qVar3, 7);
                        }
                    };
                    i0Var.t0(function5);
                    objU3 = function5;
                }
                androidx.compose.runtime.j.e(qVar, (Function1) objU3, i0Var);
                boolean zI5 = i0Var.i(qVar);
                if (i6 == 32) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                boolean z9 = z5 | zI5;
                if (i7 == 256) {
                    z6 = true;
                } else {
                    z6 = z2;
                }
                zG2 = z9 | z6 | i0Var.g(str2) | i0Var.e(layoutDirection.ordinal());
                objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    final String str4 = str2;
                    Function0<Unit> function6 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            qVar.o(function3, vVar, str4, layoutDirection);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function6);
                    objU4 = function6;
                }
                androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                boolean zI6 = i0Var.i(qVar);
                if ((i5 & 14) == 4) {
                    z2 = true;
                }
                z7 = zI6 | z2;
                objU5 = i0Var.U();
                if (z7 || objU5 == w0Var) {
                    objU5 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            u uVar3 = uVar2;
                            q qVar3 = qVar;
                            qVar3.setPositionProvider(uVar3);
                            qVar3.r();
                            return new d();
                        }
                    };
                    i0Var.t0(objU5);
                }
                androidx.compose.runtime.j.e(uVar2, (Function1) objU5, i0Var);
                zI = i0Var.i(qVar);
                objU6 = i0Var.U();
                if (zI || objU6 == w0Var) {
                    objU6 = new AndroidPopup_androidKt$Popup$5$1(qVar, dVar2);
                    i0Var.t0(objU6);
                }
                androidx.compose.runtime.j.g(i0Var, qVar, (Function2) objU6);
                zI2 = i0Var.i(qVar);
                objU7 = i0Var.U();
                if (zI2 || objU7 == w0Var) {
                    objU7 = new Function1<androidx.compose.ui.layout.c0, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.layout.c0 c0VarY = ((androidx.compose.ui.layout.c0) obj).Y();
                            c0VarY.getClass();
                            qVar.q(c0VarY);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU7);
                }
                androidx.compose.ui.q qVarB = j1.b(androidx.compose.ui.n.b, (Function1) objU7);
                zI3 = i0Var.i(qVar) | i0Var.e(layoutDirection.ordinal());
                objU8 = i0Var.U();
                if (zI3 || objU8 == w0Var) {
                    objU8 = new e(qVar, layoutDirection);
                    i0Var.t0(objU8);
                }
                z0 z0Var = (z0) objU8;
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                function4 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.s(true);
                function2 = function3;
            } else {
                i0Var.c0();
                function2 = function1;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        f.a(uVar2, function2, vVar, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        function1 = function0;
        if ((i2 & 384) == 0) {
            vVar2 = vVar;
            if (i0Var.g(vVar2)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i4 |= i9;
        } else {
            vVar2 = vVar;
        }
        if ((i2 & 3072) == 0) {
            if (i0Var.i(fVar)) {
                i8 = Barcode.FORMAT_PDF417;
            } else {
                i8 = 1024;
            }
            i4 |= i8;
        }
        i5 = i4;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            if (i10 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            str = (String) i0Var.k(f8832a);
            layoutDirection = (LayoutDirection) i0Var.k(i1.n);
            g0VarV = androidx.compose.runtime.t.v(i0Var);
            h1VarW = androidx.compose.runtime.t.w(fVar, i0Var);
            Object[] objArr2 = new Object[0];
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = AndroidPopup_androidKt$Popup$popupId$1$1.b;
                i0Var.t0(objU);
            }
            uuid = (UUID) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU, i0Var, 48);
            zBooleanValue = ((Boolean) i0Var.k(b)).booleanValue();
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                str2 = str;
                dVar2 = null;
                z2 = false;
                final q qVar3 = new q(function3, vVar2, str2, view, dVar, uVar2, uuid, zBooleanValue);
                uVar2 = uVar2;
                qVar3.n(g0VarV, new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Number) obj2).intValue();
                        i0 i0Var2 = (i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            w1 w1VarA = f.b.a(Boolean.TRUE);
                            final q qVar4 = qVar3;
                            final h1 h1Var = h1VarW;
                            androidx.compose.runtime.j.a(w1VarA, androidx.compose.runtime.internal.g.d(1022273628, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                    int iIntValue2 = ((Number) obj4).intValue();
                                    i0 i0Var3 = (i0) mVar3;
                                    if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        Object objU9 = i0Var3.U();
                                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                        if (objU9 == w0Var2) {
                                            objU9 = AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1$1$1.b;
                                            i0Var3.t0(objU9);
                                        }
                                        androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU9);
                                        final q qVar5 = qVar4;
                                        boolean zI7 = i0Var3.i(qVar5);
                                        Object objU10 = i0Var3.U();
                                        if (zI7 || objU10 == w0Var2) {
                                            objU10 = new Function1<androidx.compose.ui.unit.m, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1$2$1
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj5) {
                                                    androidx.compose.ui.unit.m mVar4 = new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj5).f8737a);
                                                    q qVar6 = qVar5;
                                                    qVar6.m15setPopupContentSizefhxjrPA(mVar4);
                                                    qVar6.r();
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var3.t0(objU10);
                                        }
                                        androidx.compose.ui.q qVarJ = y.j(f0.h(qVarB2, (Function1) objU10), qVar5.getCanCalculatePosition() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        x xVar = f.f8832a;
                                        Function2 function7 = (Function2) h1Var.getValue();
                                        Object objU11 = i0Var3.U();
                                        if (objU11 == w0Var2) {
                                            objU11 = b.f8829c;
                                            i0Var3.t0(objU11);
                                        }
                                        z0 z0Var2 = (z0) objU11;
                                        int iHashCode2 = Long.hashCode(i0Var3.T);
                                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarJ);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function8 = androidx.compose.ui.node.f.b;
                                        i0Var3.n0();
                                        if (i0Var3.S) {
                                            i0Var3.l(function8);
                                        } else {
                                            i0Var3.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var3, z0Var2, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                        androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                                        function7.invoke(i0Var3, 0);
                                        i0Var3.s(true);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var2), i0Var2, 56);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -297523940));
                i0Var.t0(qVar3);
                objU2 = qVar3;
            } else {
                str2 = str;
                dVar2 = null;
                z2 = false;
            }
            qVar = (q) objU2;
            boolean zI7 = i0Var.i(qVar);
            i6 = i5 & 112;
            if (i6 == 32) {
                z3 = true;
            } else {
                z3 = z2;
            }
            boolean z10 = zI7 | z3;
            i7 = i5 & 896;
            if (i7 == 256) {
                z4 = true;
            } else {
                z4 = z2;
            }
            zG = z10 | z4 | i0Var.g(str2) | i0Var.e(layoutDirection.ordinal());
            objU3 = i0Var.U();
            if (zG) {
                final String str5 = str2;
                Function1<d0, c0> function7 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        q qVar4 = qVar;
                        qVar4.p.addView(qVar4, qVar4.q);
                        qVar4.o(function3, vVar, str5, layoutDirection);
                        return new androidx.activity.compose.e(qVar4, 7);
                    }
                };
                i0Var.t0(function7);
                objU3 = function7;
            } else {
                final String str6 = str2;
                Function1<d0, c0> function8 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        q qVar4 = qVar;
                        qVar4.p.addView(qVar4, qVar4.q);
                        qVar4.o(function3, vVar, str6, layoutDirection);
                        return new androidx.activity.compose.e(qVar4, 7);
                    }
                };
                i0Var.t0(function8);
                objU3 = function8;
            }
            androidx.compose.runtime.j.e(qVar, (Function1) objU3, i0Var);
            boolean zI8 = i0Var.i(qVar);
            if (i6 == 32) {
                z5 = true;
            } else {
                z5 = z2;
            }
            boolean z11 = z5 | zI8;
            if (i7 == 256) {
                z6 = true;
            } else {
                z6 = z2;
            }
            zG2 = z11 | z6 | i0Var.g(str2) | i0Var.e(layoutDirection.ordinal());
            objU4 = i0Var.U();
            if (zG2) {
                final String str7 = str2;
                Function0<Unit> function9 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        qVar.o(function3, vVar, str7, layoutDirection);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function9);
                objU4 = function9;
            } else {
                final String str8 = str2;
                Function0<Unit> function10 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        qVar.o(function3, vVar, str8, layoutDirection);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function10);
                objU4 = function10;
            }
            androidx.compose.runtime.j.k((Function0) objU4, i0Var);
            boolean zI9 = i0Var.i(qVar);
            if ((i5 & 14) == 4) {
                z2 = true;
            }
            z7 = zI9 | z2;
            objU5 = i0Var.U();
            if (z7) {
                objU5 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        u uVar3 = uVar2;
                        q qVar4 = qVar;
                        qVar4.setPositionProvider(uVar3);
                        qVar4.r();
                        return new d();
                    }
                };
                i0Var.t0(objU5);
            } else {
                objU5 = new Function1<d0, c0>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        u uVar3 = uVar2;
                        q qVar4 = qVar;
                        qVar4.setPositionProvider(uVar3);
                        qVar4.r();
                        return new d();
                    }
                };
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.e(uVar2, (Function1) objU5, i0Var);
            zI = i0Var.i(qVar);
            objU6 = i0Var.U();
            if (zI) {
                objU6 = new AndroidPopup_androidKt$Popup$5$1(qVar, dVar2);
                i0Var.t0(objU6);
            } else {
                objU6 = new AndroidPopup_androidKt$Popup$5$1(qVar, dVar2);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var, qVar, (Function2) objU6);
            zI2 = i0Var.i(qVar);
            objU7 = i0Var.U();
            if (zI2) {
                objU7 = new Function1<androidx.compose.ui.layout.c0, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.layout.c0 c0VarY = ((androidx.compose.ui.layout.c0) obj).Y();
                        c0VarY.getClass();
                        qVar.q(c0VarY);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU7);
            } else {
                objU7 = new Function1<androidx.compose.ui.layout.c0, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.layout.c0 c0VarY = ((androidx.compose.ui.layout.c0) obj).Y();
                        c0VarY.getClass();
                        qVar.q(c0VarY);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU7);
            }
            androidx.compose.ui.q qVarB2 = j1.b(androidx.compose.ui.n.b, (Function1) objU7);
            zI3 = i0Var.i(qVar) | i0Var.e(layoutDirection.ordinal());
            objU8 = i0Var.U();
            if (zI3) {
                objU8 = new e(qVar, layoutDirection);
                i0Var.t0(objU8);
            } else {
                objU8 = new e(qVar, layoutDirection);
                i0Var.t0(objU8);
            }
            z0 z0Var2 = (z0) objU8;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB2);
            androidx.compose.ui.node.g.N0.getClass();
            function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.s(true);
            function2 = function3;
        } else {
            i0Var.c0();
            function2 = function1;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    f.a(uVar2, function2, vVar, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void b(final androidx.compose.ui.c cVar, final long j2, Function0 function0, final v vVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        Function0 function1;
        androidx.compose.runtime.internal.f fVar2;
        boolean z;
        final Function0 function2;
        y1 y1VarW;
        boolean z2;
        boolean zE;
        Object objU;
        int i5;
        int i6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(71005054);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.f(j2) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                function1 = function0;
                i4 |= i0Var.i(function1) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.g(vVar)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                fVar2 = fVar;
                if (i0Var.i(fVar2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            } else {
                fVar2 = fVar;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i7 != 0) {
                    function1 = null;
                }
                int i8 = vVar.f8864g;
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zE = z2 | ((i4 & 112) == 32) | i0Var.e(i8) | i0Var.g(null);
                objU = i0Var.U();
                if (zE || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new a(cVar, j2);
                    i0Var.t0(objU);
                }
                Function0 function3 = function1;
                a((a) objU, function3, vVar, fVar2, i0Var, (i4 >> 3) & 8176, 0);
                function2 = function3;
            } else {
                i0Var.c0();
                function2 = function1;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        f.b(cVar, j2, function2, vVar, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        function1 = function0;
        if ((i2 & 3072) == 0) {
            if (i0Var.g(vVar)) {
                i6 = Barcode.FORMAT_PDF417;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        if ((i2 & 24576) == 0) {
            fVar2 = fVar;
            if (i0Var.i(fVar2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i4 |= i5;
        } else {
            fVar2 = fVar;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i7 != 0) {
                function1 = null;
            }
            int i9 = vVar.f8864g;
            if ((i4 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zE = z2 | ((i4 & 112) == 32) | i0Var.e(i9) | i0Var.g(null);
            objU = i0Var.U();
            if (zE) {
                objU = new a(cVar, j2);
                i0Var.t0(objU);
            } else {
                objU = new a(cVar, j2);
                i0Var.t0(objU);
            }
            Function0 function4 = function1;
            a((a) objU, function4, vVar, fVar2, i0Var, (i4 >> 3) & 8176, 0);
            function2 = function4;
        } else {
            i0Var.c0();
            function2 = function1;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    f.b(cVar, j2, function2, vVar, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final boolean c(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
