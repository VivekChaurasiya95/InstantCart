package in.swiggy.android.dls.compose.superbutton;

import android.view.MotionEvent;
import android.view.View;
import androidx.compose.foundation.layout.n1;
import androidx.compose.material.i1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f44482a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f44483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Haptic f44484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Haptic f44485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Haptic f44486f;

    public c0(y yVar, androidx.compose.ui.q qVar, Haptic haptic, Haptic haptic2, Haptic haptic3, Haptic haptic4) {
        this.f44482a = yVar;
        this.b = qVar;
        this.f44483c = haptic;
        this.f44484d = haptic2;
        this.f44485e = haptic3;
        this.f44486f = haptic4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0313  */
    /* JADX WARN: Code duplicated, block: B:108:0x0331  */
    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    /* JADX WARN: Code duplicated, block: B:112:0x0349  */
    /* JADX WARN: Code duplicated, block: B:116:0x036e  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:124:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:126:0x0418  */
    /* JADX WARN: Code duplicated, block: B:127:0x042d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0460  */
    /* JADX WARN: Code duplicated, block: B:141:0x0484  */
    /* JADX WARN: Code duplicated, block: B:145:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:57:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:61:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x017b  */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0214  */
    /* JADX WARN: Code duplicated, block: B:85:0x022f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0253  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Code duplicated, block: B:93:0x0299  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fe  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.i0 i0Var;
        Object objU;
        w0 w0Var;
        Object obj3;
        final h1 h1Var;
        boolean z;
        boolean zBooleanValue;
        final y yVar;
        float f2;
        y2 y2VarB;
        float f3;
        y2 y2VarA;
        float f4;
        y2 y2VarA2;
        final View view;
        _COROUTINE.a aVar;
        f fVar;
        x xVar;
        String str;
        String strN;
        String str2;
        String str3;
        StringBuilder sb;
        boolean z2;
        androidx.compose.ui.n nVar;
        Haptic haptic;
        Haptic haptic2;
        Haptic haptic3;
        androidx.compose.ui.q qVar;
        boolean z3;
        boolean zBooleanValue2;
        androidx.compose.ui.q qVarI;
        final int i2;
        boolean zG;
        Object obj4;
        boolean zG2;
        Object obj5;
        Haptic haptic4;
        boolean zE;
        Object objU2;
        boolean zBooleanValue3;
        androidx.compose.ui.q qVarI2;
        boolean z4;
        boolean zG3;
        Object obj6;
        boolean zG4;
        Object obj7;
        boolean zG5;
        Object objU3;
        boolean zBooleanValue4;
        androidx.compose.ui.q qVarI3;
        boolean z5;
        boolean zG6;
        boolean z6;
        Object obj8;
        boolean zG7;
        Object obj9;
        boolean zG8;
        Object objU4;
        StringBuilder sb2;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
            if (i0Var2.I()) {
                i0Var2.c0();
            } else {
                i0Var = (androidx.compose.runtime.i0) mVar;
                i0Var.j0(1849434622);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                obj3 = objU;
                if (objU == w0Var) {
                    h1 h1VarP = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(h1VarP);
                    obj3 = h1VarP;
                }
                h1Var = (h1) obj3;
                z = false;
                i0Var.s(false);
                zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                yVar = this.f44482a;
                if (zBooleanValue || !(yVar.f44522d instanceof e)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.95f;
                }
                y2VarB = androidx.compose.animation.core.e.b(f2, null, null, null, i0Var, 0, 30);
                if (((Boolean) h1Var.getValue()).booleanValue() || !(yVar.f44522d instanceof e)) {
                    f3 = -3.0f;
                } else {
                    f3 = 0.0f;
                }
                y2VarA = androidx.compose.animation.core.e.a(f3, null, "translationX", i0Var, 384, 10);
                if (((Boolean) h1Var.getValue()).booleanValue() || !(yVar.f44522d instanceof e)) {
                    f4 = -3.0f;
                } else {
                    f4 = 0.0f;
                }
                y2VarA2 = androidx.compose.animation.core.e.a(f4, null, "translationY", i0Var, 384, 10);
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                yVar.getClass();
                aVar = yVar.f44520a;
                fVar = yVar.f44522d;
                xVar = yVar.f44523e;
                i0Var.j0(565364098);
                str = yVar.f44527i;
                if (xVar instanceof v) {
                    i0Var.j0(-2099731370);
                    i0Var.j0(583201962);
                    sb2 = new StringBuilder(",");
                    sb2.append(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.super_button_accessibility_indefinite_loader_text));
                    if (str != null) {
                        sb2.append(",");
                        sb2.append(str);
                    }
                    strN = sb2.toString();
                    i0Var.s(false);
                    i0Var.s(false);
                } else if (xVar instanceof u) {
                    i0Var.j0(-2099606440);
                    i0Var.j0(-844493947);
                    str2 = "";
                    if ((aVar instanceof o) ? !(!(aVar instanceof p) || (str3 = ((p) aVar).f44514f) == null) : (str3 = ((o) aVar).f44512e) != null) {
                        str2 = str3;
                    }
                    sb = new StringBuilder(yVar.f44526h);
                    if (!(yVar.f44521c instanceof c) && !StringsKt.T(str2)) {
                        sb.append(",");
                        sb.append(str2);
                    }
                    sb.append(",");
                    sb.append(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.super_button_accessibility_indefinite_loader_text));
                    if (str != null) {
                        sb.append(",");
                        sb.append(str);
                    }
                    strN = sb.toString();
                    z = false;
                    i0Var.s(false);
                    i0Var.s(false);
                } else if (aVar instanceof p) {
                    i0Var.j0(-2099480022);
                    strN = androidx.camera.core.c.n(yVar, ((p) aVar).f44514f, i0Var);
                    i0Var.s(false);
                } else if (aVar instanceof o) {
                    i0Var.j0(-2099341421);
                    strN = androidx.camera.core.c.n(yVar, ((o) aVar).f44512e, i0Var);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-2099221079);
                    strN = androidx.camera.core.c.n(yVar, null, i0Var);
                    i0Var.s(false);
                }
                i0Var.s(z);
                z2 = aVar instanceof p;
                nVar = androidx.compose.ui.n.b;
                haptic = this.f44485e;
                haptic2 = this.f44484d;
                haptic3 = this.f44483c;
                qVar = this.b;
                if (z2) {
                    i0Var.j0(481339711);
                    boolean zBooleanValue5 = ((Boolean) h1Var.getValue()).booleanValue();
                    i0Var.j0(1465583781);
                    zBooleanValue4 = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.f44894a)).booleanValue();
                    i0Var.s(false);
                    if (zBooleanValue4) {
                        qVarI3 = n1.g(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a);
                    } else {
                        qVarI3 = androidx.transition.o.I(nVar, ((Number) y2VarB.getValue()).floatValue());
                    }
                    androidx.compose.ui.q qVarThen = qVar.then(qVarI3);
                    if ((fVar instanceof d) || !(xVar instanceof w)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    androidx.compose.ui.q qVarN = androidx.compose.foundation.p.n(qVarThen, z5, 2);
                    i0Var.j0(5004770);
                    zG6 = i0Var.g(yVar);
                    Object objU5 = i0Var.U();
                    if (!zG6 || objU5 == w0Var) {
                        z6 = false;
                        final boolean z7 = false ? 1 : 0;
                        Function1 function1 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                int i3 = z7;
                                y yVar2 = yVar;
                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                                switch (i3) {
                                    case 0:
                                        b0Var.getClass();
                                        if ((yVar2.f44522d instanceof d) && (yVar2.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                    case 1:
                                        b0Var.getClass();
                                        if ((yVar2.f44522d instanceof d) && (yVar2.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                    default:
                                        b0Var.getClass();
                                        if ((yVar2.f44522d instanceof d) && (yVar2.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(function1);
                        obj8 = function1;
                    } else {
                        z6 = false;
                        obj8 = objU5;
                    }
                    i0Var.s(z6);
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarN, z6, (Function1) obj8);
                    i0Var.j0(5004770);
                    zG7 = i0Var.g(strN);
                    Object objU6 = i0Var.U();
                    obj9 = objU6;
                    if (zG7 || objU6 == w0Var) {
                        i1 i1Var = new i1(strN, 26);
                        i0Var.t0(i1Var);
                        obj9 = i1Var;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) obj9);
                    i0Var.j0(-1224400529);
                    zG8 = i0Var.g(yVar) | i0Var.i(view) | i0Var.e(haptic3.ordinal()) | i0Var.e(haptic2.ordinal()) | i0Var.e(haptic.ordinal());
                    objU4 = i0Var.U();
                    if (zG8 || objU4 == w0Var) {
                        final int i3 = 0;
                        final y yVar2 = this.f44482a;
                        final Haptic haptic5 = this.f44483c;
                        final Haptic haptic6 = this.f44484d;
                        final Haptic haptic7 = this.f44485e;
                        Function1 function2 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.a0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                Function0 function0;
                                Function0 function3;
                                int i4 = i3;
                                c cVar = c.f44481c;
                                b bVar = b.f44479c;
                                a aVar2 = a.f44472c;
                                boolean z8 = false;
                                h1 h1Var2 = h1Var;
                                Haptic haptic8 = haptic7;
                                Haptic haptic9 = haptic6;
                                Haptic haptic10 = haptic5;
                                View view2 = view;
                                y yVar3 = yVar2;
                                MotionEvent motionEvent = (MotionEvent) obj10;
                                switch (i4) {
                                    case 0:
                                        motionEvent.getClass();
                                        int action = motionEvent.getAction();
                                        if (action == 0) {
                                            if (yVar3.f44522d instanceof e) {
                                                in.swiggy.android.dish.dishviewmodels.s sVar = yVar3.f44521c;
                                                if (Intrinsics.e(sVar, aVar2)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic10);
                                                } else if (Intrinsics.e(sVar, bVar)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic9);
                                                } else {
                                                    if (!Intrinsics.e(sVar, cVar)) {
                                                        androidx.work.impl.model.p.j();
                                                        return null;
                                                    }
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic8);
                                                }
                                            }
                                            h1Var2.setValue(Boolean.TRUE);
                                        } else {
                                            if (action != 1) {
                                                if (action == 3) {
                                                    h1Var2.setValue(Boolean.FALSE);
                                                }
                                                return Boolean.valueOf(z8);
                                            }
                                            h1Var2.setValue(Boolean.FALSE);
                                            if ((yVar3.f44522d instanceof e) && (function0 = yVar3.f44530l) != null) {
                                                function0.invoke();
                                            }
                                        }
                                        z8 = true;
                                        return Boolean.valueOf(z8);
                                    default:
                                        motionEvent.getClass();
                                        int action2 = motionEvent.getAction();
                                        if (action2 == 0) {
                                            if (yVar3.f44522d instanceof e) {
                                                in.swiggy.android.dish.dishviewmodels.s sVar2 = yVar3.f44521c;
                                                if (Intrinsics.e(sVar2, aVar2)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic10);
                                                } else if (Intrinsics.e(sVar2, bVar)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic9);
                                                } else {
                                                    if (!Intrinsics.e(sVar2, cVar)) {
                                                        androidx.work.impl.model.p.j();
                                                        return null;
                                                    }
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic8);
                                                }
                                            }
                                            h1Var2.setValue(Boolean.TRUE);
                                        } else {
                                            if (action2 != 1) {
                                                if (action2 == 3) {
                                                    h1Var2.setValue(Boolean.FALSE);
                                                }
                                                return Boolean.valueOf(z8);
                                            }
                                            h1Var2.setValue(Boolean.FALSE);
                                            if ((yVar3.f44522d instanceof e) && (function3 = yVar3.f44530l) != null) {
                                                function3.invoke();
                                            }
                                        }
                                        z8 = true;
                                        return Boolean.valueOf(z8);
                                }
                            }
                        };
                        i0Var.t0(function2);
                        objU4 = function2;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarI4 = androidx.compose.ui.input.pointer.y.i(qVarA, (Function1) objU4);
                    y yVar3 = this.f44482a;
                    coil3.network.g.h(yVar3, qVarI4, zBooleanValue5, androidx.compose.runtime.internal.g.d(-2051665885, new b0(yVar3, 1), i0Var), i0Var, 3072);
                    i0Var.s(false);
                } else if (aVar instanceof n) {
                    i0Var.j0(483475766);
                    boolean zBooleanValue6 = ((Boolean) h1Var.getValue()).booleanValue();
                    i0Var.j0(1465583781);
                    zBooleanValue3 = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.f44894a)).booleanValue();
                    i0Var.s(false);
                    if (zBooleanValue3) {
                        qVarI2 = n1.g(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a);
                    } else {
                        qVarI2 = androidx.transition.o.I(nVar, ((Number) y2VarB.getValue()).floatValue());
                    }
                    androidx.compose.ui.q qVarThen2 = qVar.then(qVarI2);
                    if ((fVar instanceof d) || !(xVar instanceof w)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    androidx.compose.ui.q qVarN2 = androidx.compose.foundation.p.n(qVarThen2, z4, 2);
                    i0Var.j0(5004770);
                    zG3 = i0Var.g(yVar);
                    Object objU7 = i0Var.U();
                    obj6 = objU7;
                    if (zG3 || objU7 == w0Var) {
                        final int i4 = 1;
                        Function1 function3 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                int i5 = i4;
                                y yVar4 = yVar;
                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                                switch (i5) {
                                    case 0:
                                        b0Var.getClass();
                                        if ((yVar4.f44522d instanceof d) && (yVar4.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                    case 1:
                                        b0Var.getClass();
                                        if ((yVar4.f44522d instanceof d) && (yVar4.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                    default:
                                        b0Var.getClass();
                                        if ((yVar4.f44522d instanceof d) && (yVar4.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(function3);
                        obj6 = function3;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarN2, false, (Function1) obj6);
                    i0Var.j0(5004770);
                    zG4 = i0Var.g(strN);
                    Object objU8 = i0Var.U();
                    obj7 = objU8;
                    if (zG4 || objU8 == w0Var) {
                        i1 i1Var2 = new i1(strN, 27);
                        i0Var.t0(i1Var2);
                        obj7 = i1Var2;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarB2, (Function1) obj7);
                    i0Var.j0(-1224400529);
                    zG5 = i0Var.g(yVar) | i0Var.i(view) | i0Var.e(haptic3.ordinal()) | i0Var.e(haptic2.ordinal()) | i0Var.e(haptic.ordinal());
                    objU3 = i0Var.U();
                    if (zG5 || objU3 == w0Var) {
                        final int i5 = 1;
                        final y yVar4 = this.f44482a;
                        final Haptic haptic8 = this.f44483c;
                        final Haptic haptic9 = this.f44484d;
                        final Haptic haptic10 = this.f44485e;
                        Function1 function4 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.a0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                Function0 function0;
                                Function0 function5;
                                int i6 = i5;
                                c cVar = c.f44481c;
                                b bVar = b.f44479c;
                                a aVar2 = a.f44472c;
                                boolean z8 = false;
                                h1 h1Var2 = h1Var;
                                Haptic haptic11 = haptic10;
                                Haptic haptic12 = haptic9;
                                Haptic haptic13 = haptic8;
                                View view2 = view;
                                y yVar5 = yVar4;
                                MotionEvent motionEvent = (MotionEvent) obj10;
                                switch (i6) {
                                    case 0:
                                        motionEvent.getClass();
                                        int action = motionEvent.getAction();
                                        if (action == 0) {
                                            if (yVar5.f44522d instanceof e) {
                                                in.swiggy.android.dish.dishviewmodels.s sVar = yVar5.f44521c;
                                                if (Intrinsics.e(sVar, aVar2)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic13);
                                                } else if (Intrinsics.e(sVar, bVar)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic12);
                                                } else {
                                                    if (!Intrinsics.e(sVar, cVar)) {
                                                        androidx.work.impl.model.p.j();
                                                        return null;
                                                    }
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic11);
                                                }
                                            }
                                            h1Var2.setValue(Boolean.TRUE);
                                        } else {
                                            if (action != 1) {
                                                if (action == 3) {
                                                    h1Var2.setValue(Boolean.FALSE);
                                                }
                                                return Boolean.valueOf(z8);
                                            }
                                            h1Var2.setValue(Boolean.FALSE);
                                            if ((yVar5.f44522d instanceof e) && (function0 = yVar5.f44530l) != null) {
                                                function0.invoke();
                                            }
                                        }
                                        z8 = true;
                                        return Boolean.valueOf(z8);
                                    default:
                                        motionEvent.getClass();
                                        int action2 = motionEvent.getAction();
                                        if (action2 == 0) {
                                            if (yVar5.f44522d instanceof e) {
                                                in.swiggy.android.dish.dishviewmodels.s sVar2 = yVar5.f44521c;
                                                if (Intrinsics.e(sVar2, aVar2)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic13);
                                                } else if (Intrinsics.e(sVar2, bVar)) {
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic12);
                                                } else {
                                                    if (!Intrinsics.e(sVar2, cVar)) {
                                                        androidx.work.impl.model.p.j();
                                                        return null;
                                                    }
                                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic11);
                                                }
                                            }
                                            h1Var2.setValue(Boolean.TRUE);
                                        } else {
                                            if (action2 != 1) {
                                                if (action2 == 3) {
                                                    h1Var2.setValue(Boolean.FALSE);
                                                }
                                                return Boolean.valueOf(z8);
                                            }
                                            h1Var2.setValue(Boolean.FALSE);
                                            if ((yVar5.f44522d instanceof e) && (function5 = yVar5.f44530l) != null) {
                                                function5.invoke();
                                            }
                                        }
                                        z8 = true;
                                        return Boolean.valueOf(z8);
                                }
                            }
                        };
                        i0Var.t0(function4);
                        objU3 = function4;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarI5 = androidx.compose.ui.input.pointer.y.i(qVarA2, (Function1) objU3);
                    y yVar5 = this.f44482a;
                    coil3.network.g.a(yVar5, qVarI5, zBooleanValue6, androidx.compose.runtime.internal.g.d(-458398973, new b0(yVar5, 2), i0Var), i0Var, 3072);
                    i0Var.s(false);
                } else {
                    z3 = true;
                    if (aVar instanceof o) {
                        throw defpackage.w.y(-400112869, i0Var, false);
                    }
                    i0Var.j0(485589842);
                    boolean zBooleanValue7 = ((Boolean) h1Var.getValue()).booleanValue();
                    i0Var.j0(1465583781);
                    zBooleanValue2 = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.f44894a)).booleanValue();
                    i0Var.s(false);
                    if (zBooleanValue2) {
                        qVarI = n1.g(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a);
                    } else {
                        qVarI = androidx.transition.o.I(nVar, ((Number) y2VarB.getValue()).floatValue());
                    }
                    androidx.compose.ui.q qVarThen3 = qVar.then(qVarI);
                    if ((fVar instanceof d) && (xVar instanceof w)) {
                        z3 = false;
                    }
                    i2 = 2;
                    androidx.compose.ui.q qVarN3 = androidx.compose.foundation.p.n(qVarThen3, z3, 2);
                    i0Var.j0(5004770);
                    zG = i0Var.g(yVar);
                    Object objU9 = i0Var.U();
                    obj4 = objU9;
                    if (zG || objU9 == w0Var) {
                        Function1 function5 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                int i6 = i2;
                                y yVar6 = yVar;
                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                                switch (i6) {
                                    case 0:
                                        b0Var.getClass();
                                        if ((yVar6.f44522d instanceof d) && (yVar6.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                    case 1:
                                        b0Var.getClass();
                                        if ((yVar6.f44522d instanceof d) && (yVar6.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                    default:
                                        b0Var.getClass();
                                        if ((yVar6.f44522d instanceof d) && (yVar6.f44523e instanceof w)) {
                                            androidx.compose.ui.semantics.y.d(b0Var);
                                        } else {
                                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(function5);
                        obj4 = function5;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarN3, false, (Function1) obj4);
                    i0Var.j0(5004770);
                    zG2 = i0Var.g(strN);
                    Object objU10 = i0Var.U();
                    obj5 = objU10;
                    if (zG2 || objU10 == w0Var) {
                        i1 i1Var3 = new i1(strN, 28);
                        i0Var.t0(i1Var3);
                        obj5 = i1Var3;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarA3 = androidx.compose.ui.semantics.r.a(qVarB3, (Function1) obj5);
                    i0Var.j0(-1224400529);
                    boolean zG9 = i0Var.g(yVar) | i0Var.i(view);
                    haptic4 = this.f44486f;
                    zE = zG9 | i0Var.e(haptic4.ordinal());
                    objU2 = i0Var.U();
                    if (zE || objU2 == w0Var) {
                        androidx.compose.animation.core.a aVar2 = new androidx.compose.animation.core.a(yVar, view, haptic4, h1Var, 22);
                        i0Var.t0(aVar2);
                        objU2 = aVar2;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarI6 = androidx.compose.ui.input.pointer.y.i(qVarA3, (Function1) objU2);
                    y yVar6 = this.f44482a;
                    coil3.network.g.e(yVar6, qVarI6, zBooleanValue7, androidx.compose.runtime.internal.g.d(-1941307932, new b0(yVar6, 0), i0Var), i0Var, 3072);
                    i0Var.s(false);
                }
            }
        } else {
            i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(1849434622);
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            obj3 = objU;
            if (objU == w0Var) {
                h1 h1VarP2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(h1VarP2);
                obj3 = h1VarP2;
            }
            h1Var = (h1) obj3;
            z = false;
            i0Var.s(false);
            zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            yVar = this.f44482a;
            if (zBooleanValue) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
            }
            y2VarB = androidx.compose.animation.core.e.b(f2, null, null, null, i0Var, 0, 30);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                f3 = -3.0f;
            } else {
                f3 = -3.0f;
            }
            y2VarA = androidx.compose.animation.core.e.a(f3, null, "translationX", i0Var, 384, 10);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                f4 = -3.0f;
            } else {
                f4 = -3.0f;
            }
            y2VarA2 = androidx.compose.animation.core.e.a(f4, null, "translationY", i0Var, 384, 10);
            view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            yVar.getClass();
            aVar = yVar.f44520a;
            fVar = yVar.f44522d;
            xVar = yVar.f44523e;
            i0Var.j0(565364098);
            str = yVar.f44527i;
            if (xVar instanceof v) {
                i0Var.j0(-2099731370);
                i0Var.j0(583201962);
                sb2 = new StringBuilder(",");
                sb2.append(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.super_button_accessibility_indefinite_loader_text));
                if (str != null) {
                    sb2.append(",");
                    sb2.append(str);
                }
                strN = sb2.toString();
                i0Var.s(false);
                i0Var.s(false);
            } else if (xVar instanceof u) {
                i0Var.j0(-2099606440);
                i0Var.j0(-844493947);
                str2 = "";
                if (aVar instanceof o) {
                    str2 = str3;
                }
                sb = new StringBuilder(yVar.f44526h);
                if (!(yVar.f44521c instanceof c)) {
                    sb.append(",");
                    sb.append(str2);
                }
                sb.append(",");
                sb.append(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.super_button_accessibility_indefinite_loader_text));
                if (str != null) {
                    sb.append(",");
                    sb.append(str);
                }
                strN = sb.toString();
                z = false;
                i0Var.s(false);
                i0Var.s(false);
            } else if (aVar instanceof p) {
                i0Var.j0(-2099480022);
                strN = androidx.camera.core.c.n(yVar, ((p) aVar).f44514f, i0Var);
                i0Var.s(false);
            } else if (aVar instanceof o) {
                i0Var.j0(-2099341421);
                strN = androidx.camera.core.c.n(yVar, ((o) aVar).f44512e, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-2099221079);
                strN = androidx.camera.core.c.n(yVar, null, i0Var);
                i0Var.s(false);
            }
            i0Var.s(z);
            z2 = aVar instanceof p;
            nVar = androidx.compose.ui.n.b;
            haptic = this.f44485e;
            haptic2 = this.f44484d;
            haptic3 = this.f44483c;
            qVar = this.b;
            if (z2) {
                i0Var.j0(481339711);
                boolean zBooleanValue8 = ((Boolean) h1Var.getValue()).booleanValue();
                i0Var.j0(1465583781);
                zBooleanValue4 = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.f44894a)).booleanValue();
                i0Var.s(false);
                if (zBooleanValue4) {
                    qVarI3 = n1.g(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a);
                } else {
                    qVarI3 = androidx.transition.o.I(nVar, ((Number) y2VarB.getValue()).floatValue());
                }
                androidx.compose.ui.q qVarThen4 = qVar.then(qVarI3);
                if (fVar instanceof d) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                androidx.compose.ui.q qVarN4 = androidx.compose.foundation.p.n(qVarThen4, z5, 2);
                i0Var.j0(5004770);
                zG6 = i0Var.g(yVar);
                Object objU11 = i0Var.U();
                if (zG6) {
                    z6 = false;
                    final int z8 = false ? 1 : 0;
                    Function1 function6 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            int i6 = z8;
                            y yVar7 = yVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                            switch (i6) {
                                case 0:
                                    b0Var.getClass();
                                    if ((yVar7.f44522d instanceof d) && (yVar7.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                case 1:
                                    b0Var.getClass();
                                    if ((yVar7.f44522d instanceof d) && (yVar7.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                default:
                                    b0Var.getClass();
                                    if ((yVar7.f44522d instanceof d) && (yVar7.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function6);
                    obj8 = function6;
                } else {
                    z6 = false;
                    final int z9 = false ? 1 : 0;
                    Function1 function7 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            int i6 = z9;
                            y yVar7 = yVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                            switch (i6) {
                                case 0:
                                    b0Var.getClass();
                                    if ((yVar7.f44522d instanceof d) && (yVar7.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                case 1:
                                    b0Var.getClass();
                                    if ((yVar7.f44522d instanceof d) && (yVar7.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                default:
                                    b0Var.getClass();
                                    if ((yVar7.f44522d instanceof d) && (yVar7.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function7);
                    obj8 = function7;
                }
                i0Var.s(z6);
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarN4, z6, (Function1) obj8);
                i0Var.j0(5004770);
                zG7 = i0Var.g(strN);
                Object objU12 = i0Var.U();
                obj9 = objU12;
                if (zG7) {
                    i1 i1Var4 = new i1(strN, 26);
                    i0Var.t0(i1Var4);
                    obj9 = i1Var4;
                } else {
                    i1 i1Var5 = new i1(strN, 26);
                    i0Var.t0(i1Var5);
                    obj9 = i1Var5;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarA4 = androidx.compose.ui.semantics.r.a(qVarB4, (Function1) obj9);
                i0Var.j0(-1224400529);
                zG8 = i0Var.g(yVar) | i0Var.i(view) | i0Var.e(haptic3.ordinal()) | i0Var.e(haptic2.ordinal()) | i0Var.e(haptic.ordinal());
                objU4 = i0Var.U();
                if (zG8) {
                    final int i6 = 0;
                    final y yVar7 = this.f44482a;
                    final Haptic haptic11 = this.f44483c;
                    final Haptic haptic12 = this.f44484d;
                    final Haptic haptic13 = this.f44485e;
                    Function1 function8 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            Function0 function0;
                            Function0 function9;
                            int i7 = i6;
                            c cVar = c.f44481c;
                            b bVar = b.f44479c;
                            a aVar3 = a.f44472c;
                            boolean z10 = false;
                            h1 h1Var2 = h1Var;
                            Haptic haptic14 = haptic13;
                            Haptic haptic15 = haptic12;
                            Haptic haptic16 = haptic11;
                            View view2 = view;
                            y yVar8 = yVar7;
                            MotionEvent motionEvent = (MotionEvent) obj10;
                            switch (i7) {
                                case 0:
                                    motionEvent.getClass();
                                    int action = motionEvent.getAction();
                                    if (action == 0) {
                                        if (yVar8.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar = yVar8.f44521c;
                                            if (Intrinsics.e(sVar, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic16);
                                            } else if (Intrinsics.e(sVar, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic15);
                                            } else {
                                                if (!Intrinsics.e(sVar, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic14);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action != 1) {
                                            if (action == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar8.f44522d instanceof e) && (function0 = yVar8.f44530l) != null) {
                                            function0.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                                default:
                                    motionEvent.getClass();
                                    int action2 = motionEvent.getAction();
                                    if (action2 == 0) {
                                        if (yVar8.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar2 = yVar8.f44521c;
                                            if (Intrinsics.e(sVar2, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic16);
                                            } else if (Intrinsics.e(sVar2, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic15);
                                            } else {
                                                if (!Intrinsics.e(sVar2, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic14);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action2 != 1) {
                                            if (action2 == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar8.f44522d instanceof e) && (function9 = yVar8.f44530l) != null) {
                                            function9.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                            }
                        }
                    };
                    i0Var.t0(function8);
                    objU4 = function8;
                } else {
                    final int i7 = 0;
                    final y yVar8 = this.f44482a;
                    final Haptic haptic14 = this.f44483c;
                    final Haptic haptic15 = this.f44484d;
                    final Haptic haptic16 = this.f44485e;
                    Function1 function9 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            Function0 function0;
                            Function0 function10;
                            int i8 = i7;
                            c cVar = c.f44481c;
                            b bVar = b.f44479c;
                            a aVar3 = a.f44472c;
                            boolean z10 = false;
                            h1 h1Var2 = h1Var;
                            Haptic haptic17 = haptic16;
                            Haptic haptic18 = haptic15;
                            Haptic haptic19 = haptic14;
                            View view2 = view;
                            y yVar9 = yVar8;
                            MotionEvent motionEvent = (MotionEvent) obj10;
                            switch (i8) {
                                case 0:
                                    motionEvent.getClass();
                                    int action = motionEvent.getAction();
                                    if (action == 0) {
                                        if (yVar9.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar = yVar9.f44521c;
                                            if (Intrinsics.e(sVar, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic19);
                                            } else if (Intrinsics.e(sVar, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic18);
                                            } else {
                                                if (!Intrinsics.e(sVar, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic17);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action != 1) {
                                            if (action == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar9.f44522d instanceof e) && (function0 = yVar9.f44530l) != null) {
                                            function0.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                                default:
                                    motionEvent.getClass();
                                    int action2 = motionEvent.getAction();
                                    if (action2 == 0) {
                                        if (yVar9.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar2 = yVar9.f44521c;
                                            if (Intrinsics.e(sVar2, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic19);
                                            } else if (Intrinsics.e(sVar2, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic18);
                                            } else {
                                                if (!Intrinsics.e(sVar2, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic17);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action2 != 1) {
                                            if (action2 == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar9.f44522d instanceof e) && (function10 = yVar9.f44530l) != null) {
                                            function10.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                            }
                        }
                    };
                    i0Var.t0(function9);
                    objU4 = function9;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarI7 = androidx.compose.ui.input.pointer.y.i(qVarA4, (Function1) objU4);
                y yVar9 = this.f44482a;
                coil3.network.g.h(yVar9, qVarI7, zBooleanValue8, androidx.compose.runtime.internal.g.d(-2051665885, new b0(yVar9, 1), i0Var), i0Var, 3072);
                i0Var.s(false);
            } else if (aVar instanceof n) {
                i0Var.j0(483475766);
                boolean zBooleanValue9 = ((Boolean) h1Var.getValue()).booleanValue();
                i0Var.j0(1465583781);
                zBooleanValue3 = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.f44894a)).booleanValue();
                i0Var.s(false);
                if (zBooleanValue3) {
                    qVarI2 = n1.g(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a);
                } else {
                    qVarI2 = androidx.transition.o.I(nVar, ((Number) y2VarB.getValue()).floatValue());
                }
                androidx.compose.ui.q qVarThen5 = qVar.then(qVarI2);
                if (fVar instanceof d) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                androidx.compose.ui.q qVarN5 = androidx.compose.foundation.p.n(qVarThen5, z4, 2);
                i0Var.j0(5004770);
                zG3 = i0Var.g(yVar);
                Object objU13 = i0Var.U();
                obj6 = objU13;
                if (zG3) {
                    final int i8 = 1;
                    Function1 function10 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            int i9 = i8;
                            y yVar10 = yVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                            switch (i9) {
                                case 0:
                                    b0Var.getClass();
                                    if ((yVar10.f44522d instanceof d) && (yVar10.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                case 1:
                                    b0Var.getClass();
                                    if ((yVar10.f44522d instanceof d) && (yVar10.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                default:
                                    b0Var.getClass();
                                    if ((yVar10.f44522d instanceof d) && (yVar10.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function10);
                    obj6 = function10;
                } else {
                    final int i9 = 1;
                    Function1 function11 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            int i10 = i9;
                            y yVar10 = yVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                            switch (i10) {
                                case 0:
                                    b0Var.getClass();
                                    if ((yVar10.f44522d instanceof d) && (yVar10.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                case 1:
                                    b0Var.getClass();
                                    if ((yVar10.f44522d instanceof d) && (yVar10.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                default:
                                    b0Var.getClass();
                                    if ((yVar10.f44522d instanceof d) && (yVar10.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function11);
                    obj6 = function11;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(qVarN5, false, (Function1) obj6);
                i0Var.j0(5004770);
                zG4 = i0Var.g(strN);
                Object objU14 = i0Var.U();
                obj7 = objU14;
                if (zG4) {
                    i1 i1Var6 = new i1(strN, 27);
                    i0Var.t0(i1Var6);
                    obj7 = i1Var6;
                } else {
                    i1 i1Var7 = new i1(strN, 27);
                    i0Var.t0(i1Var7);
                    obj7 = i1Var7;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarA5 = androidx.compose.ui.semantics.r.a(qVarB5, (Function1) obj7);
                i0Var.j0(-1224400529);
                zG5 = i0Var.g(yVar) | i0Var.i(view) | i0Var.e(haptic3.ordinal()) | i0Var.e(haptic2.ordinal()) | i0Var.e(haptic.ordinal());
                objU3 = i0Var.U();
                if (zG5) {
                    final int i10 = 1;
                    final y yVar10 = this.f44482a;
                    final Haptic haptic17 = this.f44483c;
                    final Haptic haptic18 = this.f44484d;
                    final Haptic haptic19 = this.f44485e;
                    Function1 function12 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            Function0 function0;
                            Function0 function13;
                            int i11 = i10;
                            c cVar = c.f44481c;
                            b bVar = b.f44479c;
                            a aVar3 = a.f44472c;
                            boolean z10 = false;
                            h1 h1Var2 = h1Var;
                            Haptic haptic110 = haptic19;
                            Haptic haptic111 = haptic18;
                            Haptic haptic112 = haptic17;
                            View view2 = view;
                            y yVar11 = yVar10;
                            MotionEvent motionEvent = (MotionEvent) obj10;
                            switch (i11) {
                                case 0:
                                    motionEvent.getClass();
                                    int action = motionEvent.getAction();
                                    if (action == 0) {
                                        if (yVar11.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar = yVar11.f44521c;
                                            if (Intrinsics.e(sVar, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic112);
                                            } else if (Intrinsics.e(sVar, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic111);
                                            } else {
                                                if (!Intrinsics.e(sVar, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic110);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action != 1) {
                                            if (action == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar11.f44522d instanceof e) && (function0 = yVar11.f44530l) != null) {
                                            function0.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                                default:
                                    motionEvent.getClass();
                                    int action2 = motionEvent.getAction();
                                    if (action2 == 0) {
                                        if (yVar11.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar2 = yVar11.f44521c;
                                            if (Intrinsics.e(sVar2, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic112);
                                            } else if (Intrinsics.e(sVar2, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic111);
                                            } else {
                                                if (!Intrinsics.e(sVar2, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic110);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action2 != 1) {
                                            if (action2 == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar11.f44522d instanceof e) && (function13 = yVar11.f44530l) != null) {
                                            function13.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                            }
                        }
                    };
                    i0Var.t0(function12);
                    objU3 = function12;
                } else {
                    final int i11 = 1;
                    final y yVar11 = this.f44482a;
                    final Haptic haptic110 = this.f44483c;
                    final Haptic haptic111 = this.f44484d;
                    final Haptic haptic112 = this.f44485e;
                    Function1 function13 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            Function0 function0;
                            Function0 function14;
                            int i12 = i11;
                            c cVar = c.f44481c;
                            b bVar = b.f44479c;
                            a aVar3 = a.f44472c;
                            boolean z10 = false;
                            h1 h1Var2 = h1Var;
                            Haptic haptic113 = haptic112;
                            Haptic haptic114 = haptic111;
                            Haptic haptic115 = haptic110;
                            View view2 = view;
                            y yVar12 = yVar11;
                            MotionEvent motionEvent = (MotionEvent) obj10;
                            switch (i12) {
                                case 0:
                                    motionEvent.getClass();
                                    int action = motionEvent.getAction();
                                    if (action == 0) {
                                        if (yVar12.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar = yVar12.f44521c;
                                            if (Intrinsics.e(sVar, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic115);
                                            } else if (Intrinsics.e(sVar, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic114);
                                            } else {
                                                if (!Intrinsics.e(sVar, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic113);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action != 1) {
                                            if (action == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar12.f44522d instanceof e) && (function0 = yVar12.f44530l) != null) {
                                            function0.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                                default:
                                    motionEvent.getClass();
                                    int action2 = motionEvent.getAction();
                                    if (action2 == 0) {
                                        if (yVar12.f44522d instanceof e) {
                                            in.swiggy.android.dish.dishviewmodels.s sVar2 = yVar12.f44521c;
                                            if (Intrinsics.e(sVar2, aVar3)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic115);
                                            } else if (Intrinsics.e(sVar2, bVar)) {
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic114);
                                            } else {
                                                if (!Intrinsics.e(sVar2, cVar)) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic113);
                                            }
                                        }
                                        h1Var2.setValue(Boolean.TRUE);
                                    } else {
                                        if (action2 != 1) {
                                            if (action2 == 3) {
                                                h1Var2.setValue(Boolean.FALSE);
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                        h1Var2.setValue(Boolean.FALSE);
                                        if ((yVar12.f44522d instanceof e) && (function14 = yVar12.f44530l) != null) {
                                            function14.invoke();
                                        }
                                    }
                                    z10 = true;
                                    return Boolean.valueOf(z10);
                            }
                        }
                    };
                    i0Var.t0(function13);
                    objU3 = function13;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarI8 = androidx.compose.ui.input.pointer.y.i(qVarA5, (Function1) objU3);
                y yVar12 = this.f44482a;
                coil3.network.g.a(yVar12, qVarI8, zBooleanValue9, androidx.compose.runtime.internal.g.d(-458398973, new b0(yVar12, 2), i0Var), i0Var, 3072);
                i0Var.s(false);
            } else {
                z3 = true;
                if (aVar instanceof o) {
                    throw defpackage.w.y(-400112869, i0Var, false);
                }
                i0Var.j0(485589842);
                boolean zBooleanValue10 = ((Boolean) h1Var.getValue()).booleanValue();
                i0Var.j0(1465583781);
                zBooleanValue2 = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.f44894a)).booleanValue();
                i0Var.s(false);
                if (zBooleanValue2) {
                    qVarI = n1.g(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a);
                } else {
                    qVarI = androidx.transition.o.I(nVar, ((Number) y2VarB.getValue()).floatValue());
                }
                androidx.compose.ui.q qVarThen6 = qVar.then(qVarI);
                if (fVar instanceof d) {
                    z3 = false;
                }
                i2 = 2;
                androidx.compose.ui.q qVarN6 = androidx.compose.foundation.p.n(qVarThen6, z3, 2);
                i0Var.j0(5004770);
                zG = i0Var.g(yVar);
                Object objU15 = i0Var.U();
                obj4 = objU15;
                if (zG) {
                    Function1 function14 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            int i12 = i2;
                            y yVar13 = yVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                            switch (i12) {
                                case 0:
                                    b0Var.getClass();
                                    if ((yVar13.f44522d instanceof d) && (yVar13.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                case 1:
                                    b0Var.getClass();
                                    if ((yVar13.f44522d instanceof d) && (yVar13.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                default:
                                    b0Var.getClass();
                                    if ((yVar13.f44522d instanceof d) && (yVar13.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function14);
                    obj4 = function14;
                } else {
                    Function1 function15 = new Function1() { // from class: in.swiggy.android.dls.compose.superbutton.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            int i12 = i2;
                            y yVar13 = yVar;
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj10;
                            switch (i12) {
                                case 0:
                                    b0Var.getClass();
                                    if ((yVar13.f44522d instanceof d) && (yVar13.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                case 1:
                                    b0Var.getClass();
                                    if ((yVar13.f44522d instanceof d) && (yVar13.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                                default:
                                    b0Var.getClass();
                                    if ((yVar13.f44522d instanceof d) && (yVar13.f44523e instanceof w)) {
                                        androidx.compose.ui.semantics.y.d(b0Var);
                                    } else {
                                        androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f("", new defpackage.h(23))));
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function15);
                    obj4 = function15;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarB6 = androidx.compose.ui.semantics.r.b(qVarN6, false, (Function1) obj4);
                i0Var.j0(5004770);
                zG2 = i0Var.g(strN);
                Object objU16 = i0Var.U();
                obj5 = objU16;
                if (zG2) {
                    i1 i1Var8 = new i1(strN, 28);
                    i0Var.t0(i1Var8);
                    obj5 = i1Var8;
                } else {
                    i1 i1Var9 = new i1(strN, 28);
                    i0Var.t0(i1Var9);
                    obj5 = i1Var9;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarA6 = androidx.compose.ui.semantics.r.a(qVarB6, (Function1) obj5);
                i0Var.j0(-1224400529);
                boolean zG10 = i0Var.g(yVar) | i0Var.i(view);
                haptic4 = this.f44486f;
                zE = zG10 | i0Var.e(haptic4.ordinal());
                objU2 = i0Var.U();
                if (zE) {
                    androidx.compose.animation.core.a aVar3 = new androidx.compose.animation.core.a(yVar, view, haptic4, h1Var, 22);
                    i0Var.t0(aVar3);
                    objU2 = aVar3;
                } else {
                    androidx.compose.animation.core.a aVar4 = new androidx.compose.animation.core.a(yVar, view, haptic4, h1Var, 22);
                    i0Var.t0(aVar4);
                    objU2 = aVar4;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarI9 = androidx.compose.ui.input.pointer.y.i(qVarA6, (Function1) objU2);
                y yVar13 = this.f44482a;
                coil3.network.g.e(yVar13, qVarI9, zBooleanValue10, androidx.compose.runtime.internal.g.d(-1941307932, new b0(yVar13, 0), i0Var), i0Var, 3072);
                i0Var.s(false);
            }
        }
        return Unit.f87273a;
    }
}
