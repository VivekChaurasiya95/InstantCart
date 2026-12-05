package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager", f = "ScreenshotFlushManager.kt", l = {146, 147}, m = "drainPending", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotFlushManager$drainPending$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63227a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63228c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$drainPending$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63227a = obj;
        this.f63228c |= Integer.MIN_VALUE;
        return n.a(this.b, this);
    }
}
