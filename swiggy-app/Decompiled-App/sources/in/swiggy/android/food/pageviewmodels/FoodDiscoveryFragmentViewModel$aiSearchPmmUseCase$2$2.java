package in.swiggy.android.food.pageviewmodels;

import in.swiggy.android.food.pmm.AiSearchPmmAction;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$aiSearchPmmUseCase$2$2 extends FunctionReferenceImpl implements Function2<AiSearchPmmAction, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AiSearchPmmAction aiSearchPmmAction = (AiSearchPmmAction) obj;
        int iIntValue = ((Number) obj2).intValue();
        aiSearchPmmAction.getClass();
        in.swiggy.android.food.pmm.b bVar = (in.swiggy.android.food.pmm.b) this.receiver;
        bVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f51016a;
        int i2 = in.swiggy.android.food.pmm.a.f51015a[aiSearchPmmAction.ordinal()];
        if (i2 == 1) {
            aVar.d(aVar.s("food-page", "ai_search_pmm_cta", "Search with AI", 9999, "", p0.l(in.swiggy.android.food.pmm.b.a(iIntValue), new Pair("entry_source", "pmm_cta"))));
        } else if (i2 == 2 || i2 == 3) {
            aVar.d(aVar.s("food-page", "ai_search_pmm_close", "-", 9999, "", p0.l(in.swiggy.android.food.pmm.b.a(iIntValue), new Pair("dismiss_reason", "manual"))));
        } else {
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            aVar.a(aVar.s("food-page", "ai_search_pmm_autodismiss", "-", 9999, "", p0.l(in.swiggy.android.food.pmm.b.a(iIntValue), new Pair("dismiss_reason", "timeout"))));
        }
        return Unit.f87273a;
    }
}
