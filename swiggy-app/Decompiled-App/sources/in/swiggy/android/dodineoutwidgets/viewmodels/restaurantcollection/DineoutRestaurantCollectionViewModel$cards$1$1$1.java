package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallFlatTileData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutRestaurantCollectionViewModel$cards$1$1$1 extends FunctionReferenceImpl implements Function1<DineoutRestaurantSmallFlatTileData, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData = (DineoutRestaurantSmallFlatTileData) obj;
        dineoutRestaurantSmallFlatTileData.getClass();
        i iVar = (i) this.receiver;
        iVar.getClass();
        CTA cta = dineoutRestaurantSmallFlatTileData.getCta();
        if (cta != null) {
            String type = cta.getType();
            if (StringsKt.T(type)) {
                type = "deeplink";
            }
            in.swiggy.android.listingkit.interfaces.k.v(iVar.f46925e, type, cta.getLink(), null, 4);
        }
        return Unit.f87273a;
    }
}
