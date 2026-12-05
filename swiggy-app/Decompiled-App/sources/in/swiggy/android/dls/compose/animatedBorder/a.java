package in.swiggy.android.dls.compose.animatedBorder;

import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.b;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.w;
import androidx.compose.foundation.gestures.q1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f44192a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f44193c;

    public a(List list, w wVar, z0 z0Var) {
        this.f44192a = list;
        this.b = wVar;
        this.f44193c = z0Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        e1 e1Var;
        q qVar = (q) obj;
        ((Number) obj3).intValue();
        qVar.getClass();
        i0 i0Var = (i0) ((m) obj2);
        i0Var.j0(-1129469617);
        List list = this.f44192a;
        if (list.isEmpty()) {
            e1Var = new e1(9205357640488583168L, z.c(new a0(a0.f7014j)), null);
        } else {
            List list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new a0(androidx.compose.ui.graphics.i0.b(((Number) it.next()).intValue())));
            }
            e1Var = new e1(9205357640488583168L, arrayList, null);
        }
        i0Var.j0(1849434622);
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = androidx.compose.animation.core.c.a(1.0f);
            i0Var.t0(objU);
        }
        b bVar = (b) objU;
        i0Var.s(false);
        Object[] objArr = new Object[0];
        i0Var.j0(1849434622);
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new in.swiggy.android.discovery.utils.cache.c(22);
            i0Var.t0(objU2);
        }
        i0Var.s(false);
        i0Var.j0(1849434622);
        Object objU3 = i0Var.U();
        if (objU3 == w0Var) {
            objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i0Var.t0(objU3);
        }
        i0Var.s(false);
        i0Var.j0(-1255132467);
        float fFloatValue = ((Number) ((w2) u1.b(u1.h("animatedBorder", i0Var, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1500, 0, this.b, 2), RepeatMode.Restart), "angleAnimation", i0Var, 29112, 0).f2554d).getValue()).floatValue();
        i0Var.s(false);
        q qVarA = n.a(qVar, this.f44193c);
        i0Var.j0(-1746271574);
        boolean zD = i0Var.d(fFloatValue) | i0Var.g(e1Var) | i0Var.i(bVar);
        Object objU4 = i0Var.U();
        if (zD || objU4 == w0Var) {
            objU4 = new q1(fFloatValue, e1Var, bVar, 5);
            i0Var.t0(objU4);
        }
        i0Var.s(false);
        q qVarC = h.c(qVarA, (Function1) objU4);
        i0Var.s(false);
        return qVarC;
    }
}
