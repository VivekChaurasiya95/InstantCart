package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker", f = "ScreenshotUploadWorker.kt", l = {55}, m = "drainQueue", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotUploadWorker$drainQueue$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63282a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f63283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenshotUploadWorker f63284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadWorker$drainQueue$1(ScreenshotUploadWorker screenshotUploadWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63284d = screenshotUploadWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63283c = obj;
        this.f63285e |= Integer.MIN_VALUE;
        return this.f63284d.d(this);
    }
}
