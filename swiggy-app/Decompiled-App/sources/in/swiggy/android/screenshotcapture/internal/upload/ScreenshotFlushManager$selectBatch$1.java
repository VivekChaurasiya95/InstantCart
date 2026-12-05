package in.swiggy.android.screenshotcapture.internal.upload;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager", f = "ScreenshotFlushManager.kt", l = {285, 288, 292}, m = "selectBatch", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotFlushManager$selectBatch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.a f63256a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f63257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f63258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f63259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$selectBatch$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63259e = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63258d = obj;
        this.f63260f |= Integer.MIN_VALUE;
        return this.f63259e.g(null, this);
    }
}
