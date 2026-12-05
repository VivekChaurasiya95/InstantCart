package in.swiggy.address.formV2.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AddressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.address.formV2.analytics.b bVar = ((in.swiggy.address.formV2.actionHandler.b) this.receiver).f27832a.f27868i;
        bVar.getClass();
        in.swiggy.address.formV2.analytics.b.j(bVar, "impression-full-view-address-photo", null, null, 14);
        return Unit.f87273a;
    }
}
