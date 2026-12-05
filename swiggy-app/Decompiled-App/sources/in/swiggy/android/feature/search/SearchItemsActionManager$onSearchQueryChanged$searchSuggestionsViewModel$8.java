package in.swiggy.android.feature.search;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.juspay.hyper.constants.LogSubCategory;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$8 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        e0 e0Var = (e0) this.receiver;
        if (e0Var.j2) {
            dagger.a aVar = e0Var.J;
            if (aVar == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            Pair pair = new Pair("userid", ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.get())).t());
            dagger.a aVar2 = e0Var.J;
            if (aVar2 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            String strB = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).B();
            if (strB == null) {
                strB = "";
            }
            HashMap mapE = p0.e(pair, new Pair("user_name", strB), new Pair(FirebaseAnalytics.Param.SEARCH_TERM, str), new Pair("search_result", str2));
            dagger.a aVar3 = e0Var.I;
            if (aVar3 == null) {
                Intrinsics.l("swiggyEventLogger");
                throw null;
            }
            ((in.swiggy.android.analytics.impl.a) aVar3.get()).k("s_search", mapE);
        }
        return Unit.f87273a;
    }
}
