package in.swiggy.android.food.fragment;

import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragment$initComposeHeaderView$2 extends FunctionReferenceImpl implements Function1<CollapseReason, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CollapseReason collapseReason = (CollapseReason) obj;
        collapseReason.getClass();
        in.swiggy.android.feature.header.e eVar = (in.swiggy.android.feature.header.e) this.receiver;
        eVar.getClass();
        if (!eVar.b()) {
            eVar.f48918a.f(collapseReason);
        }
        return Unit.f87273a;
    }
}
