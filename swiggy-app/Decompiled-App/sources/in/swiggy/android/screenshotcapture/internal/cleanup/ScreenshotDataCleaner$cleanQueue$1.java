package in.swiggy.android.screenshotcapture.internal.cleanup;

import com.appsflyer.attribution.RequestError;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.screenshotcapture.internal.cleanup.ScreenshotDataCleaner", f = "ScreenshotDataCleaner.kt", l = {RequestError.NO_DEV_KEY, 46, 47, 49, 51}, m = "cleanQueue", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotDataCleaner$cleanQueue$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.a f63055a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f63056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63057d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotDataCleaner$cleanQueue$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63056c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f63057d |= Integer.MIN_VALUE;
        return a.a(this.f63056c, this);
    }
}
