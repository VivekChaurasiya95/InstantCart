package in.swiggy.android.screenshotcapture.internal.store;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.store.ScreenshotQueueRepository", f = "ScreenshotQueueRepository.kt", l = {184, 190, 199}, m = "enforceDiskBudget", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotQueueRepository$enforceDiskBudget$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f63147a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f63148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f63150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.internal.store.db.d f63151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f63152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f63153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f63154i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotQueueRepository$enforceDiskBudget$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63153h = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63152g = obj;
        this.f63154i |= Integer.MIN_VALUE;
        return this.f63153h.c(0L, this);
    }
}
