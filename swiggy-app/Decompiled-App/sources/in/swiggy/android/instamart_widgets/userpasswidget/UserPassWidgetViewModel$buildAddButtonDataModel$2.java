package in.swiggy.android.instamart_widgets.userpasswidget;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class UserPassWidgetViewModel$buildAddButtonDataModel$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InstamartProduct instamartProduct;
        f fVar = (f) this.receiver;
        Variation variation = fVar.u;
        if (variation != null && (instamartProduct = fVar.t) != null) {
            fVar.V3(EventType.CLICK_DEC, variation.getStoreId());
            fVar.o(new in.swiggy.android.imCart.operations.e(instamartProduct.getProductId(), variation.getItemId(), 0, 24, variation.getSpinId(), null));
        }
        return Unit.f87273a;
    }
}
