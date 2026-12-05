package androidx.compose.ui.scrollcapture;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import com.facebook.internal.x;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final void a(t tVar, int i2, Function1 function1) {
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new t[16]);
        List listI = tVar.i(false, false);
        while (true) {
            cVar.d(cVar.f6311c, listI);
            while (true) {
                int i3 = cVar.f6311c;
                if (i3 == 0) {
                    return;
                }
                t tVar2 = (t) cVar.k(i3 - 1);
                boolean zF = o.f(tVar2);
                n nVar = tVar2.f8248d;
                if (!zF) {
                    if (nVar.f8241a.c(w.f8263j)) {
                        continue;
                    } else {
                        g1 g1VarD = tVar2.d();
                        if (g1VarD == null) {
                            throw l.A("Expected semantics node to have a coordinator.");
                        }
                        androidx.compose.ui.unit.l lVarY0 = x.y0(x.q(g1VarD, true));
                        if (lVarY0.f8734a < lVarY0.f8735c && lVarY0.b < lVarY0.f8736d) {
                            Function2 function2 = (Function2) o.e(nVar, m.f8232e);
                            androidx.compose.ui.semantics.l lVar = (androidx.compose.ui.semantics.l) o.e(nVar, w.w);
                            if (function2 == null || lVar == null || ((Number) lVar.b.invoke()).floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                listI = tVar2.i(false, false);
                            } else {
                                int i4 = 1 + i2;
                                ((ScrollCapture$onScrollCaptureSearch$1) function1).invoke(new e(tVar2, i4, lVarY0, g1VarD));
                                a(tVar2, i4, function1);
                            }
                        }
                    }
                }
            }
        }
    }
}
