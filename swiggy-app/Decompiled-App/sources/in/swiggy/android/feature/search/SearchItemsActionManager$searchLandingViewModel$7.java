package in.swiggy.android.feature.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchLandingViewModel$7 extends FunctionReferenceImpl implements Function2<in.swiggy.android.mvvm.base.a, List<? extends in.swiggy.android.searchlandingkit.model.a>, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
        List list = (List) obj2;
        aVar.getClass();
        list.getClass();
        e0 e0Var = (e0) this.receiver;
        boolean z = e0Var.f50242j;
        if (aVar instanceof in.swiggy.android.feature.search.presearchquery.d) {
            ((in.swiggy.android.feature.search.presearchquery.d) aVar).a4(list, e0Var.y1, !z, z ? e0Var.L().L : null, e0Var.f50235c);
        }
        return Unit.f87273a;
    }
}
