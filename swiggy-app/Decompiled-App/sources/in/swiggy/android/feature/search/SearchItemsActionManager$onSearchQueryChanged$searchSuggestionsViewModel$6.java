package in.swiggy.android.feature.search;

import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$6 extends FunctionReferenceImpl implements Function2<in.swiggy.android.mvvm.base.a, ListingCardEntity<?>, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
        ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
        aVar.getClass();
        listingCardEntity.getClass();
        v1 v1Var = (v1) ((e0) this.receiver).e2.getF87262a();
        if (v1Var != null) {
            v1Var.a(aVar, listingCardEntity);
        }
        return Unit.f87273a;
    }
}
