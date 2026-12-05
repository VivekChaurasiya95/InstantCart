package in.swiggy.android.screenshotcapture.internal.store;

import in.swiggy.android.screenshotcapture.kit.ImageFormat;
import in.swiggy.android.screenshotcapture.kit.q;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.store.ScreenshotQueueRepository", f = "ScreenshotQueueRepository.kt", l = {36, 39, 66, 67, 75}, m = "enqueue", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotQueueRepository$enqueue$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f63155a;
    public byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageFormat f63156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f63157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.internal.store.db.d f63158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f63159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f63160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f63161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f63162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f63163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f63164k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotQueueRepository$enqueue$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63163j = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63162i = obj;
        this.f63164k |= Integer.MIN_VALUE;
        return this.f63163j.d(null, null, null, 0L, this);
    }
}
