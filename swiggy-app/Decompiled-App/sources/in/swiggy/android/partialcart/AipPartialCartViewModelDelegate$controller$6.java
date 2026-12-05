package in.swiggy.android.partialcart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AipPartialCartViewModelDelegate$controller$6 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q qVar = (q) this.receiver;
        qVar.f61707j = false;
        qVar.f61708k = false;
        com.facebook.appevents.internal.e.P(qVar.f61699a, "aip_discount_lottie_shown_for_cart", Boolean.FALSE);
        qVar.c();
        return Unit.f87273a;
    }
}
