package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutButton;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutRestaurantSectionViewModel$init$1$viewModel$1 extends FunctionReferenceImpl implements Function1<DineoutRestaurantSmallTileData, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String link;
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = (DineoutRestaurantSmallTileData) obj;
        dineoutRestaurantSmallTileData.getClass();
        q qVar = (q) this.receiver;
        qVar.getClass();
        DineoutButton primaryButton = dineoutRestaurantSmallTileData.getPrimaryButton();
        if (primaryButton != null && (link = primaryButton.getLink()) != null) {
            if (StringsKt.T(link)) {
                link = null;
            }
            if (link != null) {
                qVar.f46982g.invoke("deeplink", link, null);
            }
        }
        return Unit.f87273a;
    }
}
