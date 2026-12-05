package in.swiggy.android.dodineoutwidgets.viewmodels.bigtile;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutRestaurantBigTileViewModel$bookingSlotsUI$2 extends FunctionReferenceImpl implements Function1<CTA, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CTA cta = (CTA) obj;
        cta.getClass();
        b bVar = (b) this.receiver;
        in.swiggy.android.web.intentChooser.a aVar = bVar.f46698l;
        String str = bVar.f46699m;
        int i2 = bVar.n;
        aVar.getClass();
        str.getClass();
        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) aVar.f68555c).g(cta.getAnalytics(), str, i2, true);
        return Unit.f87273a;
    }
}
