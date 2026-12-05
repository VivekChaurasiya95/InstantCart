package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantExploreMoreCardData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutRestaurantSectionViewModel$init$1$3 extends FunctionReferenceImpl implements Function1<DineoutRestaurantExploreMoreCardData, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardData = (DineoutRestaurantExploreMoreCardData) obj;
        dineoutRestaurantExploreMoreCardData.getClass();
        q qVar = (q) this.receiver;
        qVar.getClass();
        CTA cta = dineoutRestaurantExploreMoreCardData.getCta();
        kotlin.jvm.functions.c cVar = qVar.f46982g;
        String type = cta.getType();
        if (StringsKt.T(type)) {
            type = "deeplink";
        }
        cVar.invoke(type, cta.getLink(), null);
        return Unit.f87273a;
    }
}
