package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.SRPSourceScreen;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$3 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = (in.swiggy.android.tejas.feature.search.suggestions.model.b) obj;
        String str = (String) obj2;
        SRPSourceScreen sRPSourceScreen = (SRPSourceScreen) obj4;
        bVar.getClass();
        str.getClass();
        sRPSourceScreen.getClass();
        ((e0) this.receiver).B0(bVar, str, (HashMap) obj3, sRPSourceScreen);
        return Unit.f87273a;
    }
}
