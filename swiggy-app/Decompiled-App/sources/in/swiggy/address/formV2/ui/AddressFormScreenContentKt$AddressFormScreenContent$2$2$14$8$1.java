package in.swiggy.address.formV2.ui;

import in.swiggy.android.addresskit.models.AddressTag;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$8$1 extends FunctionReferenceImpl implements Function1<AddressTag, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AddressTag addressTag = (AddressTag) obj;
        addressTag.getClass();
        ((in.swiggy.address.formV2.actionHandler.b) this.receiver).d(addressTag);
        return Unit.f87273a;
    }
}
