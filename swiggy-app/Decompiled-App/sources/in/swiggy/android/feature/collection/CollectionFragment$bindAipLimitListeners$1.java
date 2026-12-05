package in.swiggy.android.feature.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragment$bindAipLimitListeners$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public CollectionFragment$bindAipLimitListeners$1(in.swiggy.android.mvvm.aarch.a aVar) {
        super(1, aVar, k0.class, "onAipRestaurantLimitExceeded", "onAipRestaurantLimitExceeded(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        k0 k0Var = (k0) this.receiver;
        in.swiggy.android.mvvm.services.k kVar = k0Var.r5;
        if (kVar != null) {
            k0Var.U7(kVar.d(in.swiggy.android.commonapp.m.aip_max_restaurant_limit_message, Integer.valueOf(iIntValue)));
            return Unit.f87273a;
        }
        Intrinsics.l("resourcesServices");
        throw null;
    }
}
