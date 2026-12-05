package in.swiggy.android.ondevicellm.core;

import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.core.OnDeviceLlmClient", f = "OnDeviceLlmClient.kt", l = {31, 92, InputImage.IMAGE_FORMAT_YUV_420_888, 38, 43}, m = "ensureReady", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OnDeviceLlmClient$ensureReady$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f61078a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f61079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f61083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f61084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61085i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDeviceLlmClient$ensureReady$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61084h = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61083g = obj;
        this.f61085i |= Integer.MIN_VALUE;
        return this.f61084h.a(0L, this);
    }
}
