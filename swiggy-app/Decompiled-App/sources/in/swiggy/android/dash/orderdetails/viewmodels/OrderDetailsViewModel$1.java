package in.swiggy.android.dash.orderdetails.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OrderDetailsViewModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        t tVar = (t) this.receiver;
        tVar.r.b.f(true);
        tVar.d();
        in.swiggy.android.analytics.interfaces.a aVar = tVar.t;
        aVar.d(aVar.t("order-details", "click-open-refund-box", tVar.f40924l, 9999));
        return Unit.f87273a;
    }
}
