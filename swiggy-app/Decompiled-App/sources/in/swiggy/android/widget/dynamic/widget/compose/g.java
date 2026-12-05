package in.swiggy.android.widget.dynamic.widget.compose;

import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.google.android.exoplayer2.text.cea.i;
import com.google.android.gms.ads.y;
import com.swiggy.android.dw.renderer.compose.h;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f71232a = a0.j(-793626, -1839407, -2102285, -398123);

    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0105  */
    /* JADX WARN: Code duplicated, block: B:58:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x0143  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:69:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x016e  */
    /* JADX WARN: Code duplicated, block: B:74:0x018d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202 A[ORIG_RETURN, RETURN] */
    public static final void a(final in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar, final q qVar, final Function0 function0, m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        int i4;
        w0 w0Var;
        q qVar2;
        q qVar3;
        boolean z;
        boolean zI;
        Object objU;
        w0 w0Var2;
        Function1 function1;
        Function0 function3;
        boolean zG;
        Object objU2;
        eVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-510943718);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            h1 h1VarN = coil3.network.g.N(eVar.f71245d, i0Var);
            Object value = h1VarN.getValue();
            int i5 = i3 & 14;
            boolean zG2 = i0Var.g(h1VarN) | (i5 == 4);
            Object objU3 = i0Var.U();
            w0 w0Var3 = l.f6605a;
            if (zG2 || objU3 == w0Var3) {
                objU3 = new DynamicWidgetContentKt$DynamicWidgetContent$1$1(h1VarN, eVar, null);
                i0Var.t0(objU3);
            }
            j.g(i0Var, value, (Function2) objU3);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var3) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
            n nVar = n.b;
            if (function0 != null) {
                qVar2 = nVar;
                w0Var = w0Var3;
                i4 = i5;
                q qVarI = p.i(qVar2, lVar, null, false, null, null, function0, 28);
                if (qVarI != null) {
                    qVar3 = qVarI;
                }
                if (h1VarN.getValue() == null) {
                    i0Var.j0(-159640813);
                    r.a(p.d(y.j(androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(16.0f)), 0.05f), androidx.compose.ui.graphics.i0.c(4278586381L), androidx.compose.ui.graphics.i0.b).then(qVar3), i0Var, 0);
                    i0Var.s(false);
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    }
                    final int i6 = 0;
                    function2 = new Function2() { // from class: in.swiggy.android.widget.dynamic.widget.compose.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i7) {
                                case 0:
                                    g.a(eVar, qVar, function0, mVar2, j.t(i2 | 1));
                                    break;
                                default:
                                    g.a(eVar, qVar, function0, mVar2, j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    i0Var.j0(-162113528);
                    i0Var.s(false);
                    Object value2 = h1VarN.getValue();
                    value2.getClass();
                    i iVar = new i((com.swiggy.android.dw.schema.model.v2.l) value2);
                    h hVar = (h) eVar.f71246e.invoke(new c(1));
                    com.swiggy.android.dw.schema.model.v2.l lVarZ = iVar.z(eVar.f71247f);
                    Function1 function4 = eVar.f71251j;
                    if (i4 == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zI = z | i0Var.i(hVar);
                    objU = i0Var.U();
                    if (zI) {
                        w0Var2 = w0Var;
                    } else {
                        w0Var2 = w0Var;
                        if (objU == w0Var2) {
                        }
                        j.i(hVar, function4, (Function2) objU, i0Var);
                        function1 = eVar.f71252k;
                        if (function1 != null) {
                            i0Var.j0(-156524848);
                            zG = i0Var.g(function1);
                            objU2 = i0Var.U();
                            if (zG || objU2 == w0Var2) {
                                objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                                i0Var.t0(objU2);
                            }
                            q qVarH = androidx.compose.ui.layout.i0.h(qVar2, 0L, 1.0f, (Function1) objU2, 4);
                            i0Var.s(false);
                            qVar2 = qVarH;
                        } else {
                            i0Var.j0(-156372080);
                            i0Var.s(false);
                        }
                        q qVarThen = qVar2.then(qVar).then(qVar3);
                        z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var.T);
                        k kVarM = i0Var.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
                        androidx.compose.ui.node.g.N0.getClass();
                        function3 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function3);
                        } else {
                            i0Var.w0();
                        }
                        j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                        j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        com.swiggy.android.dw.renderer.compose.c.a(hVar, lVarZ, i0Var, 8);
                        i0Var.s(true);
                    }
                    objU = new DynamicWidgetContentKt$DynamicWidgetContent$3$1(eVar, hVar, null);
                    i0Var.t0(objU);
                    j.i(hVar, function4, (Function2) objU, i0Var);
                    function1 = eVar.f71252k;
                    if (function1 != null) {
                        i0Var.j0(-156524848);
                        zG = i0Var.g(function1);
                        objU2 = i0Var.U();
                        if (zG) {
                            objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                            i0Var.t0(objU2);
                        }
                        q qVarH2 = androidx.compose.ui.layout.i0.h(qVar2, 0L, 1.0f, (Function1) objU2, 4);
                        i0Var.s(false);
                        qVar2 = qVarH2;
                    } else {
                        i0Var.j0(-156372080);
                        i0Var.s(false);
                    }
                    q qVarThen2 = qVar2.then(qVar).then(qVar3);
                    z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function3 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function3);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    com.swiggy.android.dw.renderer.compose.c.a(hVar, lVarZ, i0Var, 8);
                    i0Var.s(true);
                }
                y1VarW.f6839d = function2;
            }
            i4 = i5;
            w0Var = w0Var3;
            qVar2 = nVar;
            qVar3 = qVar2;
            if (h1VarN.getValue() == null) {
                i0Var.j0(-159640813);
                r.a(p.d(y.j(androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(16.0f)), 0.05f), androidx.compose.ui.graphics.i0.c(4278586381L), androidx.compose.ui.graphics.i0.b).then(qVar3), i0Var, 0);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    return;
                }
                final int i7 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.dynamic.widget.compose.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i8 = i7;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i8) {
                            case 0:
                                g.a(eVar, qVar, function0, mVar2, j.t(i2 | 1));
                                break;
                            default:
                                g.a(eVar, qVar, function0, mVar2, j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-162113528);
                i0Var.s(false);
                Object value3 = h1VarN.getValue();
                value3.getClass();
                i iVar2 = new i((com.swiggy.android.dw.schema.model.v2.l) value3);
                h hVar2 = (h) eVar.f71246e.invoke(new c(1));
                com.swiggy.android.dw.schema.model.v2.l lVarZ2 = iVar2.z(eVar.f71247f);
                Function1 function5 = eVar.f71251j;
                if (i4 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                zI = z | i0Var.i(hVar2);
                objU = i0Var.U();
                if (zI) {
                    w0Var2 = w0Var;
                    if (objU == w0Var2) {
                    }
                    j.i(hVar2, function5, (Function2) objU, i0Var);
                    function1 = eVar.f71252k;
                    if (function1 != null) {
                        i0Var.j0(-156524848);
                        zG = i0Var.g(function1);
                        objU2 = i0Var.U();
                        if (zG) {
                            objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                            i0Var.t0(objU2);
                        }
                        q qVarH3 = androidx.compose.ui.layout.i0.h(qVar2, 0L, 1.0f, (Function1) objU2, 4);
                        i0Var.s(false);
                        qVar2 = qVarH3;
                    } else {
                        i0Var.j0(-156372080);
                        i0Var.s(false);
                    }
                    q qVarThen3 = qVar2.then(qVar).then(qVar3);
                    z0 z0VarD3 = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    k kVarM3 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen3);
                    androidx.compose.ui.node.g.N0.getClass();
                    function3 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function3);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, z0VarD3, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                    com.swiggy.android.dw.renderer.compose.c.a(hVar2, lVarZ2, i0Var, 8);
                    i0Var.s(true);
                } else {
                    w0Var2 = w0Var;
                }
                objU = new DynamicWidgetContentKt$DynamicWidgetContent$3$1(eVar, hVar2, null);
                i0Var.t0(objU);
                j.i(hVar2, function5, (Function2) objU, i0Var);
                function1 = eVar.f71252k;
                if (function1 != null) {
                    i0Var.j0(-156524848);
                    zG = i0Var.g(function1);
                    objU2 = i0Var.U();
                    if (zG) {
                        objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new in.swiggy.android.mvvm.lifecycle.b(5, function1);
                        i0Var.t0(objU2);
                    }
                    q qVarH4 = androidx.compose.ui.layout.i0.h(qVar2, 0L, 1.0f, (Function1) objU2, 4);
                    i0Var.s(false);
                    qVar2 = qVarH4;
                } else {
                    i0Var.j0(-156372080);
                    i0Var.s(false);
                }
                q qVarThen4 = qVar2.then(qVar).then(qVar3);
                z0 z0VarD4 = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                k kVarM4 = i0Var.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarThen4);
                androidx.compose.ui.node.g.N0.getClass();
                function3 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD4, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                com.swiggy.android.dw.renderer.compose.c.a(hVar2, lVarZ2, i0Var, 8);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.dynamic.widget.compose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = i8;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            g.a(eVar, qVar, function0, mVar2, j.t(i2 | 1));
                            break;
                        default:
                            g.a(eVar, qVar, function0, mVar2, j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
