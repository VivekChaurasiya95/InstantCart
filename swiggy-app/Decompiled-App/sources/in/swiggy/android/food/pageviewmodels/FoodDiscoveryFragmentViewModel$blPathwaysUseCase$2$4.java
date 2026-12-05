package in.swiggy.android.food.pageviewmodels;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$4 extends FunctionReferenceImpl implements Function0<in.swiggy.android.blpathways.cache.f> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar = (y) this.receiver;
        ArrayList arrayList = yVar.k5().f62807h;
        arrayList.getClass();
        List listE0 = CollectionsKt.E0(arrayList);
        ArrayList arrayList2 = yVar.k5().f62805f;
        arrayList2.getClass();
        List listE1 = CollectionsKt.E0(arrayList2);
        ArrayList arrayList3 = yVar.k5().f62806g;
        arrayList3.getClass();
        return new in.swiggy.android.blpathways.cache.f(listE0, listE1, CollectionsKt.E0(arrayList3), yVar.k5().f62812m);
    }
}
