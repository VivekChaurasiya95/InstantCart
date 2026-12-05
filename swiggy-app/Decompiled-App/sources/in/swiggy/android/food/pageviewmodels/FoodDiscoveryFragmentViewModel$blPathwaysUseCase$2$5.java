package in.swiggy.android.food.pageviewmodels;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$5 extends FunctionReferenceImpl implements Function1<in.swiggy.android.blpathways.cache.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.blpathways.cache.f fVar = (in.swiggy.android.blpathways.cache.f) obj;
        y yVar = (y) this.receiver;
        yVar.k5().f62804e = false;
        in.swiggy.android.repositories.listing.d dVarK5 = yVar.k5();
        List list = fVar != null ? fVar.f30545a : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        dVarK5.e(list);
        in.swiggy.android.repositories.listing.d dVarK6 = yVar.k5();
        List list2 = fVar != null ? fVar.b : null;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        dVarK6.d(list2);
        in.swiggy.android.repositories.listing.d dVarK7 = yVar.k5();
        List list3 = fVar != null ? fVar.f30546c : null;
        if (list3 == null) {
            list3 = EmptyList.f87280a;
        }
        dVarK7.b(list3);
        yVar.k5().f62812m = fVar != null ? fVar.f30547d : null;
        return Unit.f87273a;
    }
}
