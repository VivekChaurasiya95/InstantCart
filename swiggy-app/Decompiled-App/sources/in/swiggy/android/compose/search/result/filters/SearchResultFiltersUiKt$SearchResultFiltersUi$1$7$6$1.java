package in.swiggy.android.compose.search.result.filters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c cVar = (c) this.receiver;
        boolean zA = cVar.a();
        in.swiggy.android.commonapp.search.compose.result.filters.h hVar = cVar.b;
        if (zA) {
            if (cVar.a() && hVar != null) {
                cVar.f36691l = true;
            }
            if (!cVar.f36690k.isEmpty() && hVar != null) {
                hVar.d(cVar.f36690k);
            }
        }
        return Unit.f87273a;
    }
}
