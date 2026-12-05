package in.swiggy.android.widget.primary.filters.compose.factory;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.primary.filters.compose.kit.j;
import in.swiggy.android.widget.primary.filters.compose.kit.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PrimaryFiltersComposeWidgetFactory$toSearchResultItemSlot$4 extends FunctionReferenceImpl implements Function1<c2, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j jVar;
        c2 c2Var = (c2) obj;
        c2Var.getClass();
        b bVar = (b) this.receiver;
        bVar.getClass();
        String strK = c2Var.k();
        q0 q0Var = bVar.f76314g;
        if (Intrinsics.e(strK, ((c2) q0Var.getValue()).k())) {
            l lVar = c2Var instanceof l ? (l) c2Var : null;
            if (lVar != null) {
                p0 p0Var = lVar.f76397k;
                if (p0Var != null && (jVar = (j) p0Var.getValue()) != null) {
                    q0 q0Var2 = bVar.f76312e;
                    q0Var2.getClass();
                    q0Var2.l(null, jVar);
                }
                q0Var.l(null, l.n(lVar, null, bVar.f76313f, null, 0, 65279));
            }
        }
        return Unit.f87273a;
    }
}
