package in.swiggy.android.feature.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragment$bindSavingsReinforcement$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public CollectionFragment$bindSavingsReinforcement$3(in.swiggy.android.mvvm.aarch.a aVar) {
        super(0, aVar, k0.class, "trackAipBestOfferFyiImpression", "trackAipBestOfferFyiImpression()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k0 k0Var = (k0) this.receiver;
        k0Var.b4().a(k0Var.b4().f(9999, k0Var.Y1, "impression-aip-best-offer-fyi", "-", "-"));
        return Unit.f87273a;
    }
}
