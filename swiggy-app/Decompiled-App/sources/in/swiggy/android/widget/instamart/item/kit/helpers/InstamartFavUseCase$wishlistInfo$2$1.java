package in.swiggy.android.widget.instamart.item.kit.helpers;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartFavUseCase$wishlistInfo$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i iVarA = ((d) this.receiver).a();
        Object objE = iVarA.b.e();
        InstamartProduct instamartProduct = iVarA.f74411k;
        String productId = instamartProduct != null ? instamartProduct.getProductId() : null;
        g gVar = new g(iVarA);
        if (objE != null && productId != null) {
            gVar.invoke(objE, productId);
        }
        return Unit.f87273a;
    }
}
