package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.FlushReason;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager", f = "ScreenshotFlushManager.kt", l = {117}, m = "flush", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotFlushManager$flush$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlushReason f63231a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f63232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$flush$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63232c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f63233d |= Integer.MIN_VALUE;
        return this.f63232c.c(null, this);
    }
}
