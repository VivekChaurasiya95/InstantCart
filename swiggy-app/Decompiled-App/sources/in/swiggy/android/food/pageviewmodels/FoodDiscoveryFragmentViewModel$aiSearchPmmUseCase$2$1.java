package in.swiggy.android.food.pageviewmodels;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$aiSearchPmmUseCase$2$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        List list = (List) obj3;
        str.getClass();
        list.getClass();
        in.swiggy.android.food.pmm.b bVar = (in.swiggy.android.food.pmm.b) this.receiver;
        bVar.getClass();
        Map mapL = p0.l(in.swiggy.android.food.pmm.b.a(iIntValue), new Pair("fliptext_query", kotlin.jvm.internal.m.t().c(list)));
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f51016a;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s("food-page", "ai_search_pmm_card", str, 9999, "", mapL);
        cVarS.f30022h = str;
        aVar.a(cVarS);
        return Unit.f87273a;
    }
}
