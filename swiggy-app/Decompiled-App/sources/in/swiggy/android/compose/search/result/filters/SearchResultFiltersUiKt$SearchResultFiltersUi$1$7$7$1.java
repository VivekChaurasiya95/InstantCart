package in.swiggy.android.compose.search.result.filters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$7$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c cVar = (c) this.receiver;
        if (cVar.a()) {
            cVar.d();
            io.ktor.client.plugins.api.c cVar2 = cVar.f36684e;
            if (cVar2 != null) {
                ((in.swiggy.android.smart_filters.g) cVar2.b).g();
            }
        }
        return Unit.f87273a;
    }
}
