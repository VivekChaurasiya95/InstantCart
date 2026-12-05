package in.swiggy.android.compose.search.result.filters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m275invoke() {
        io.ktor.client.plugins.api.c cVar;
        c cVar2 = (c) this.receiver;
        kotlinx.coroutines.flow.e0 e0Var = cVar2.r;
        if (cVar2.a() && ((d) e0Var.f87960a.getValue()).f36699f == null) {
            kotlinx.coroutines.flow.q0 q0Var = cVar2.q;
            d dVarA = d.a((d) e0Var.f87960a.getValue(), true, null, null, false, false, null, 62);
            q0Var.getClass();
            q0Var.l(null, dVarA);
            u1 u1Var = cVar2.o;
            if (u1Var != null) {
                u1Var.e(null);
            }
            Function2 function2 = cVar2.f36683d;
            cVar2.o = function2 != null ? kotlinx.coroutines.n.w(cVar2.f36681a, null, null, new SearchFilterSuggestions$onExpand$1$1(function2, cVar2, null), 3) : null;
            if (cVar2.a()) {
                cVar2.f36685f.invoke();
                if (!cVar2.a() || (cVar = cVar2.f36684e) == null) {
                    return;
                }
                ((in.swiggy.android.smart_filters.g) cVar.b).f((String) cVar.f85983c);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m275invoke();
        return Unit.f87273a;
    }
}
