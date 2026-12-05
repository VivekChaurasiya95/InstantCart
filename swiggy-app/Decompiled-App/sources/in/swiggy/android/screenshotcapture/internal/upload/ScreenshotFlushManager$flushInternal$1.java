package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.FlushReason;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager", f = "ScreenshotFlushManager.kt", l = {179, 181, 193, 195, 196, 197}, m = "flushInternal", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotFlushManager$flushInternal$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlushReason f63234a;
    public in.swiggy.android.screenshotcapture.kit.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f63235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.l f63236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f63237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f63238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f63239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f63240h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$flushInternal$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63239g = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63238f = obj;
        this.f63240h |= Integer.MIN_VALUE;
        return this.f63239g.d(null, this);
    }
}
