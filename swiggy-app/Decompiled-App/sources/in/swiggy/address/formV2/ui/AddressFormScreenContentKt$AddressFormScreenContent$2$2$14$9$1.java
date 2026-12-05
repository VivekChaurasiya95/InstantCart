package in.swiggy.address.formV2.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$9$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.address.formV2.m mVar = ((in.swiggy.address.formV2.actionHandler.b) this.receiver).f27832a;
        in.swiggy.address.formV2.analytics.b bVar = mVar.f27862c.f28021d;
        bVar.getClass();
        in.swiggy.address.formV2.analytics.b.i(bVar, "click-area-change", null, null, 12);
        mVar.K3(in.swiggy.address.formV2.data.f.f27845a);
        return Unit.f87273a;
    }
}
