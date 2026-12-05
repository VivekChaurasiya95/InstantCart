package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartCartCroutonV2$handleStackedItemData$3 extends FunctionReferenceImpl implements Function1<Integer, Float> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        InstamartCartCroutonV2 instamartCartCroutonV2 = (InstamartCartCroutonV2) this.receiver;
        int i2 = InstamartCartCroutonV2.M;
        return Float.valueOf(instamartCartCroutonV2.z(iIntValue));
    }
}
