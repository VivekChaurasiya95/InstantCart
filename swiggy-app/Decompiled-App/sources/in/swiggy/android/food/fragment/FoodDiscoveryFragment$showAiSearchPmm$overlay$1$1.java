package in.swiggy.android.food.fragment;

import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.food.pmm.AiSearchPmmAction;
import in.swiggy.android.food.pmm.i;
import in.swiggy.android.food.pmm.l;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragment$showAiSearchPmm$overlay$1$1 extends FunctionReferenceImpl implements Function1<AiSearchPmmAction, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AiSearchPmmAction aiSearchPmmAction = (AiSearchPmmAction) obj;
        aiSearchPmmAction.getClass();
        FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) this.receiver;
        i iVar = foodDiscoveryFragment.c2;
        if (iVar != null) {
            iVar.e();
            t tVar = foodDiscoveryFragment.U1;
            if (tVar != null) {
                ((o) tVar).r0(iVar);
            }
            foodDiscoveryFragment.c2 = null;
            l lVarL4 = ((y) foodDiscoveryFragment.u1()).l4();
            lVarL4.getClass();
            in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.AI_SEARCH);
            if (!lVarL4.f51064l) {
                lVarL4.f51064l = true;
                lVarL4.f51056d.invoke(aiSearchPmmAction, Integer.valueOf(lVarL4.f51065m));
            }
            if (aiSearchPmmAction == AiSearchPmmAction.CTA) {
                ((y) foodDiscoveryFragment.u1()).z4().S3();
            }
        }
        return Unit.f87273a;
    }
}
