package in.swiggy.android.screenshotcapture.internal.store;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.store.ScreenshotQueueRepository", f = "ScreenshotQueueRepository.kt", l = {134, 137, 144, 145}, m = "markBatchFailed", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotQueueRepository$markBatchFailed$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f63170a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f63171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f63173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f63174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f63175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f63176h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotQueueRepository$markBatchFailed$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63175g = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63174f = obj;
        this.f63176h |= Integer.MIN_VALUE;
        return this.f63175g.e(0, null, this, false);
    }
}
