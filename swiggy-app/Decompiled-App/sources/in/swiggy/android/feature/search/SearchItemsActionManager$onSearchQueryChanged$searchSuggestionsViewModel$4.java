package in.swiggy.android.feature.search;

import android.view.View;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        int iIntValue = ((Number) obj).intValue();
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) ((e0) this.receiver).f50234a;
        if (lVar.K() == SearchEntryPoint.INSTAMART && lVar.v && (view = lVar.w) != null) {
            view.setVisibility(iIntValue);
        }
        return Unit.f87273a;
    }
}
