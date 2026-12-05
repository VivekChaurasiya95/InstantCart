package in.swiggy.address.formV2.statemanagers;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.SaveAddressStateManager", f = "SaveAddressStateManager.kt", l = {280, 281, 282, 288, 291}, m = "updateAddress", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SaveAddressStateManager$updateAddress$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.address.model.b f27904a;
    public in.swiggy.android.tejas.feature.address.model.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f27905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f27906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27907e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveAddressStateManager$updateAddress$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f27906d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27905c = obj;
        this.f27907e |= Integer.MIN_VALUE;
        return o.K3(this.f27906d, this);
    }
}
