package in.swiggy.android.screenshotcapture.internal.store;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.store.ScreenshotQueueRepository", f = "ScreenshotQueueRepository.kt", l = {166, 171}, m = "purgeExpired", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotQueueRepository$purgeExpired$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f63179a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f63180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f63181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63182e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotQueueRepository$purgeExpired$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63181d = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63180c = obj;
        this.f63182e |= Integer.MIN_VALUE;
        return this.f63181d.h(0L, this);
    }
}
