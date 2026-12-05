package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$1 extends FunctionReferenceImpl implements Function1<DineoutRestaurantSmallTileData, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = (DineoutRestaurantSmallTileData) obj;
        dineoutRestaurantSmallTileData.getClass();
        p pVar = (p) this.receiver;
        pVar.getClass();
        CTA cta = dineoutRestaurantSmallTileData.getCta();
        if (cta != null) {
            String type = cta.getType();
            if (StringsKt.T(type)) {
                type = "deeplink";
            }
            in.swiggy.android.listingkit.interfaces.k.v(pVar.b, type, cta.getLink(), null, 4);
        }
        return Unit.f87273a;
    }
}
