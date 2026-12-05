package in.swiggy.android.screenshotcapture.internal;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.ScreenshotCaptureManager", f = "ScreenshotCaptureManager.kt", l = {85}, m = "capture", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotCaptureManager$capture$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.b f62973a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f62974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCaptureManager$capture$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62974c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f62975d |= Integer.MIN_VALUE;
        return this.f62974c.a(null, this);
    }
}
