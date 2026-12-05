package in.swiggy.android.compose.search.result.filters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$9$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m276invoke() {
        b bVar;
        c cVar = (c) this.receiver;
        if (cVar.a() && cVar.p == null && (bVar = ((d) cVar.r.f87960a.getValue()).f36699f) != null) {
            cVar.f36688i.invoke(bVar);
            cVar.p = kotlinx.coroutines.n.w(cVar.f36681a, null, null, new SearchFilterSuggestions$onConvertedToInline$1(cVar, bVar, null), 3);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m276invoke();
        return Unit.f87273a;
    }
}
