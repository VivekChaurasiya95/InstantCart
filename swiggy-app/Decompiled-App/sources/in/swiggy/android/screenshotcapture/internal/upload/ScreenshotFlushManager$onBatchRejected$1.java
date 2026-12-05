package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.FlushReason;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager", f = "ScreenshotFlushManager.kt", l = {260}, m = "onBatchRejected", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotFlushManager$onBatchRejected$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlushReason f63250a;
    public in.swiggy.android.screenshotcapture.kit.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f63251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f63252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f63253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f63254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f63255g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$onBatchRejected$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63254f = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63253e = obj;
        this.f63255g |= Integer.MIN_VALUE;
        return this.f63254f.f(null, null, null, null, null, 0L, this);
    }
}
