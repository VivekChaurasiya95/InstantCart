package in.swiggy.android.dls.compose.inputfield.core;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.text.input.y;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.facebook.appevents.j f44370a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f44371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f44372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f44373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f44374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f44375g;

    public k(com.facebook.appevents.j jVar, boolean z, Function1 function1, Function1 function2, androidx.compose.ui.focus.r rVar, y yVar, Function1 function3) {
        this.f44370a = jVar;
        this.b = z;
        this.f44371c = function1;
        this.f44372d = function2;
        this.f44373e = rVar;
        this.f44374f = yVar;
        this.f44375g = function3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX WARN: Code duplicated, block: B:13:0x004b  */
    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:20:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        com.facebook.appevents.j jVar;
        boolean z;
        Function1 function1;
        i0 i0Var;
        boolean zG;
        Object objU;
        i0 i0Var2;
        boolean zG2;
        Object objU2;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int i2 = 2;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var3 = (i0) mVar;
            if (i0Var3.I()) {
                i0Var3.c0();
            } else {
                jVar = this.f44370a;
                z = jVar instanceof in.swiggy.android.dls.compose.inputfield.model.o;
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                function1 = this.f44375g;
                if (z) {
                    i0Var2 = (i0) mVar;
                    i0Var2.j0(1527099469);
                    in.swiggy.android.dls.compose.inputfield.model.q qVar = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c;
                    i0Var2.j0(5004770);
                    zG2 = i0Var2.g(function1);
                    objU2 = i0Var2.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new androidx.compose.runtime.snapshots.l(1, function1);
                        i0Var2.t0(objU2);
                    }
                    i0Var2.s(false);
                    s.c(qVar, this.b, this.f44371c, this.f44372d, this.f44373e, this.f44374f, (Function1) objU2, i0Var2, 0);
                    i0Var2.s(false);
                } else {
                    if (jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n) {
                        throw w.y(1527098816, (i0) mVar, false);
                    }
                    i0Var = (i0) mVar;
                    i0Var.j0(1527114896);
                    in.swiggy.android.dls.compose.inputfield.model.a aVarB0 = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0();
                    i0Var.j0(5004770);
                    zG = i0Var.g(function1);
                    objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = new androidx.compose.runtime.snapshots.l(i2, function1);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    d.a(aVarB0, this.b, this.f44371c, this.f44372d, this.f44373e, this.f44374f, (Function1) objU, i0Var, 0);
                    i0Var.s(false);
                }
            }
        } else {
            jVar = this.f44370a;
            z = jVar instanceof in.swiggy.android.dls.compose.inputfield.model.o;
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            function1 = this.f44375g;
            if (z) {
                i0Var2 = (i0) mVar;
                i0Var2.j0(1527099469);
                in.swiggy.android.dls.compose.inputfield.model.q qVar2 = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c;
                i0Var2.j0(5004770);
                zG2 = i0Var2.g(function1);
                objU2 = i0Var2.U();
                if (zG2) {
                    objU2 = new androidx.compose.runtime.snapshots.l(1, function1);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.runtime.snapshots.l(1, function1);
                    i0Var2.t0(objU2);
                }
                i0Var2.s(false);
                s.c(qVar2, this.b, this.f44371c, this.f44372d, this.f44373e, this.f44374f, (Function1) objU2, i0Var2, 0);
                i0Var2.s(false);
            } else {
                if (jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n) {
                    throw w.y(1527098816, (i0) mVar, false);
                }
                i0Var = (i0) mVar;
                i0Var.j0(1527114896);
                in.swiggy.android.dls.compose.inputfield.model.a aVarB1 = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0();
                i0Var.j0(5004770);
                zG = i0Var.g(function1);
                objU = i0Var.U();
                if (zG) {
                    objU = new androidx.compose.runtime.snapshots.l(i2, function1);
                    i0Var.t0(objU);
                } else {
                    objU = new androidx.compose.runtime.snapshots.l(i2, function1);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                d.a(aVarB1, this.b, this.f44371c, this.f44372d, this.f44373e, this.f44374f, (Function1) objU, i0Var, 0);
                i0Var.s(false);
            }
        }
        return Unit.f87273a;
    }
}
