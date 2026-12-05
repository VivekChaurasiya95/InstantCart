package in.swiggy.android.screenshotcapture.internal.upload;

import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker", f = "ScreenshotUploadWorker.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotUploadWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63280a;
    public final /* synthetic */ ScreenshotUploadWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadWorker$doWork$1(ScreenshotUploadWorker screenshotUploadWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = screenshotUploadWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63280a = obj;
        this.f63281c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
