package in.swiggy.address.formV2.statemanagers;

import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.SaveAddressStateManager", f = "SaveAddressStateManager.kt", l = {351}, m = "handleVoiceRecording", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SaveAddressStateManager$handleVoiceRecording$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.address.model.d f27893a;
    public Address b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f27894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f27895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveAddressStateManager$handleVoiceRecording$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f27895d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27894c = obj;
        this.f27896e |= Integer.MIN_VALUE;
        return this.f27895d.T3(null, null, this);
    }
}
