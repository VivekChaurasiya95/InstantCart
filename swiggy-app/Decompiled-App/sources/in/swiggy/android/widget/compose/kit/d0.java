package in.swiggy.android.widget.compose.kit;

import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f69864a = new z2(new in.swiggy.android.track.v4.service.a0(22));

    public static androidx.compose.ui.q a(h0 h0Var, v vVar, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            vVar = h0Var.b;
        }
        if ((i2 & 2) != 0) {
            obj = h0Var.f69900m;
        }
        in.swiggy.android.viewmodels.g gVar = new in.swiggy.android.viewmodels.g(21);
        h0Var.getClass();
        vVar.getClass();
        obj.getClass();
        return b(androidx.compose.ui.n.b, obj, vVar, gVar, h0Var.u);
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, Object obj, final v vVar, final Function1 function1, final Function0 function0) {
        qVar.getClass();
        obj.getClass();
        vVar.getClass();
        function0.getClass();
        return qVar.then(new androidx.compose.ui.m("in.swiggy.android.widget.compose.kit.trackItemImpression", obj, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.compose.kit.c0
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj2;
                ((Integer) obj4).getClass();
                qVar2.getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj3);
                i0Var.j0(1783389786);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU2;
                y2 y2Var = (y2) i0Var.k(d0.f69864a);
                androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var);
                androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w(function1, i0Var);
                androidx.compose.runtime.h1 h1VarW3 = androidx.compose.runtime.t.w(vVar, i0Var);
                Object value = y2Var.getValue();
                Boolean bool = (Boolean) h1Var2.getValue();
                bool.booleanValue();
                boolean zG = i0Var.g(y2Var) | i0Var.g(h1VarW);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    ItemImpressionModifierKt$trackItemImpression$2$1$1 itemImpressionModifierKt$trackItemImpression$2$1$1 = new ItemImpressionModifierKt$trackItemImpression$2$1$1(y2Var, h1Var2, h1Var, h1VarW, null);
                    h1Var2 = h1Var2;
                    i0Var.t0(itemImpressionModifierKt$trackItemImpression$2$1$1);
                    objU3 = itemImpressionModifierKt$trackItemImpression$2$1$1;
                }
                androidx.compose.runtime.j.h(y2Var, value, bool, (Function2) objU3, i0Var);
                long j2 = ((v) h1VarW3.getValue()).f69972a;
                float f2 = ((v) h1VarW3.getValue()).b;
                androidx.compose.ui.layout.a0 a0Var = ((v) h1VarW3.getValue()).f69973c;
                boolean zG2 = i0Var.g(h1VarW2) | i0Var.g(y2Var) | i0Var.g(h1VarW);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    androidx.activity.compose.c cVar = new androidx.activity.compose.c(h1Var2, (Object) h1VarW2, (Object) y2Var, (Object) h1Var, (Object) h1VarW, 17);
                    i0Var.t0(cVar);
                    objU4 = cVar;
                }
                androidx.compose.ui.q qVarG = androidx.compose.ui.layout.i0.g(qVar2, j2, f2, a0Var, (Function1) objU4);
                i0Var.s(false);
                return qVarG;
            }
        }));
    }

    public static /* synthetic */ androidx.compose.ui.q c(androidx.compose.ui.q qVar, Object obj, v vVar, Function0 function0, int i2) {
        if ((i2 & 2) != 0) {
            vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
        }
        return b(qVar, obj, vVar, new in.swiggy.android.viewmodels.g(22), function0);
    }

    public static final void d(y2 y2Var, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3) {
        if (((Boolean) h1Var.getValue()).booleanValue() && ((Boolean) y2Var.getValue()).booleanValue() && !((Boolean) h1Var2.getValue()).booleanValue()) {
            h1Var2.setValue(Boolean.TRUE);
            ((Function0) h1Var3.getValue()).invoke();
        }
    }
}
