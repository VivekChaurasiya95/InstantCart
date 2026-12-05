package in.swiggy.android.feature.collection;

import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragmentViewModel$onSortFilterClicked$1 extends FunctionReferenceImpl implements Function2<in.swiggy.android.tejas.feature.listing.facets.model.n, HashMap<String, List<Facet>>, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
        HashMap map = (HashMap) obj2;
        nVar.getClass();
        map.getClass();
        k0 k0Var = (k0) this.receiver;
        k0Var.getClass();
        in.swiggy.android.facets.a.Y(k0Var, map, nVar.e(), null, false, 24);
        return Unit.f87273a;
    }
}
