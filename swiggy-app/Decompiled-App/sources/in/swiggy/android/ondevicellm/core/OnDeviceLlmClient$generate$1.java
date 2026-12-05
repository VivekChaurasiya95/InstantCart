package in.swiggy.android.ondevicellm.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.core.OnDeviceLlmClient", f = "OnDeviceLlmClient.kt", l = {92, 56}, m = "generate", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OnDeviceLlmClient$generate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f61087a;
    public kotlinx.coroutines.sync.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f61089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f61090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61091f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDeviceLlmClient$generate$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61090e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61089d = obj;
        this.f61091f |= Integer.MIN_VALUE;
        return this.f61090e.b(null, this);
    }
}
