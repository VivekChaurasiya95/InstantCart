package in.swiggy.android.widget.menu.reorder.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f75831a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f75832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f75833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f75834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f75835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f75836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f75837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f75838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function2 f75839j;

    public w(List list, Function1 function1, a0 a0Var, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function2 function8) {
        this.f75831a = list;
        this.b = function1;
        this.f75832c = a0Var;
        this.f75833d = function2;
        this.f75834e = function3;
        this.f75835f = function4;
        this.f75836g = function5;
        this.f75837h = function6;
        this.f75838i = function7;
        this.f75839j = function8;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            j jVar = (j) this.f75831a.get(iIntValue);
            i0Var.j0(470562337);
            String str = jVar.f75775a;
            Function1 function1 = this.b;
            boolean zG = i0Var.g(function1) | i0Var.g(jVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new MenuReorderRendererKt$MenuReorder$10$5$1$2$1$1(function1, jVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU);
            boolean z = this.f75832c.f75717g;
            Function1 function2 = this.f75833d;
            boolean zG2 = i0Var.g(function2) | i0Var.g(jVar);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new t(function2, jVar, 0);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            Function1 function3 = this.f75834e;
            boolean zG3 = i0Var.g(function3) | i0Var.g(jVar);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new t(function3, jVar, 1);
                i0Var.t0(objU3);
            }
            Function0 function4 = (Function0) objU3;
            Function1 function5 = this.f75835f;
            boolean zG4 = i0Var.g(function5) | i0Var.g(jVar);
            Object objU4 = i0Var.U();
            if (zG4 || objU4 == w0Var) {
                objU4 = new t(function5, jVar, 2);
                i0Var.t0(objU4);
            }
            Function0 function6 = (Function0) objU4;
            Function1 function7 = this.f75836g;
            boolean zG5 = i0Var.g(function7) | i0Var.g(jVar);
            Object objU5 = i0Var.U();
            if (zG5 || objU5 == w0Var) {
                objU5 = new t(function7, jVar, 3);
                i0Var.t0(objU5);
            }
            Function0 function8 = (Function0) objU5;
            Function1 function9 = this.f75837h;
            boolean zG6 = i0Var.g(function9) | i0Var.g(jVar);
            Object objU6 = i0Var.U();
            if (zG6 || objU6 == w0Var) {
                objU6 = new t(function9, jVar, 4);
                i0Var.t0(objU6);
            }
            Function0 function10 = (Function0) objU6;
            Function1 function11 = this.f75838i;
            boolean zG7 = i0Var.g(function11) | i0Var.g(jVar);
            Object objU7 = i0Var.U();
            if (zG7 || objU7 == w0Var) {
                objU7 = new t(function11, jVar, 5);
                i0Var.t0(objU7);
            }
            Function0 function12 = (Function0) objU7;
            Function2 function13 = this.f75839j;
            boolean zG8 = i0Var.g(function13) | i0Var.g(jVar);
            Object objU8 = i0Var.U();
            if (zG8 || objU8 == w0Var) {
                objU8 = new v(function13, jVar);
                i0Var.t0(objU8);
            }
            y.c(jVar, z, function0, function4, function6, function8, function10, function12, (Function1) objU8, i0Var, 0);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
