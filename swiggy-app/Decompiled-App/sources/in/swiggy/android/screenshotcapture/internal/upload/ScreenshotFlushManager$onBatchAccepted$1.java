package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.FlushReason;
import in.swiggy.android.screenshotcapture.kit.e0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager", f = "ScreenshotFlushManager.kt", l = {215, 219, 227}, m = "onBatchAccepted", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotFlushManager$onBatchAccepted$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlushReason f63243a;
    public in.swiggy.android.screenshotcapture.kit.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f63244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0 f63245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f63246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f63247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f63248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f63249h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$onBatchAccepted$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63248g = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63247f = obj;
        this.f63249h |= Integer.MIN_VALUE;
        return this.f63248g.e(null, null, null, null, 0L, this);
    }
}
