package in.swiggy.android.accounts.components.ui.pastOrdersServiceLines;

import android.view.View;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import in.swiggy.android.accounts.components.data.pastOrdersServiceLines.b;
import in.swiggy.android.composer.common.a0;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(b bVar, Haptic haptic, boolean z, m mVar, int i2) {
        Haptic haptic2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-247820680);
        int i3 = i2 | (i0Var.i(bVar) ? 4 : 2) | 48 | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zG = i0Var.g(bVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            Object obj = objU;
            if (zG || objU == w0Var) {
                ArrayList arrayList = bVar.f29425a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof in.swiggy.android.accounts.components.data.pastOrdersServiceLines.a) {
                        arrayList2.add(obj2);
                    }
                }
                i0Var.t0(arrayList2);
                obj = arrayList2;
            }
            List list = (List) obj;
            Object[] objArr = {list};
            boolean zI = i0Var.i(list);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.pager.b(list, 2);
                i0Var.t0(objU2);
            }
            g1 g1Var = (g1) k.d(objArr, (Function0) objU2, i0Var, 0);
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (((in.swiggy.android.accounts.components.data.pastOrdersServiceLines.a) it.next()).b) {
                    break;
                } else {
                    i4++;
                }
            }
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 == -1) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            boolean zG2 = i0Var.g(g1Var) | i0Var.e(iIntValue);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new PastOrdersServiceLinesSectionKt$PastOrdersServiceLinesSection$1$1(iIntValue, g1Var, null);
                i0Var.t0(objU3);
            }
            j.g(i0Var, numValueOf2, (Function2) objU3);
            q qVarO = androidx.compose.foundation.layout.k.o(n.b, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 14.0f, 2);
            List list2 = list;
            ArrayList arrayList3 = new ArrayList(b0.q(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new a0(((in.swiggy.android.accounts.components.data.pastOrdersServiceLines.a) it2.next()).f29423a, null, null));
            }
            int i5 = ((s2) g1Var).i();
            boolean zI2 = i0Var.i(view) | i0Var.i(list) | i0Var.g(g1Var);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new androidx.compose.animation.core.a(view, haptic3, list, g1Var, 5);
                i0Var.t0(objU4);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.v(arrayList3, i5, (Function1) objU4, qVarO, z, false, i0Var, ((i3 << 6) & 57344) | 3072, 32);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(bVar, haptic2, z, i2, 3);
        }
    }
}
