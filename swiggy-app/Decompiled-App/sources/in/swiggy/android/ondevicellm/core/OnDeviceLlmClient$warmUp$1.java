package in.swiggy.android.ondevicellm.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.core.OnDeviceLlmClient", f = "OnDeviceLlmClient.kt", l = {92, 51}, m = "warmUp", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OnDeviceLlmClient$warmUp$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f61094a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f61096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDeviceLlmClient$warmUp$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61096d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61095c = obj;
        this.f61097e |= Integer.MIN_VALUE;
        return this.f61096d.e(this);
    }
}
