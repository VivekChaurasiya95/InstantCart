package in.swiggy.android.screenshotcapture.internal;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.ScreenshotCaptureManager", f = "ScreenshotCaptureManager.kt", l = {129, 137, 139, 147}, m = "captureInternal", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotCaptureManager$captureInternal$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.b f62979a;
    public in.swiggy.android.screenshotcapture.kit.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity f62980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f62981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f62982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCaptureManager$captureInternal$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62982e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62981d = obj;
        this.f62983f |= Integer.MIN_VALUE;
        return this.f62982e.c(null, this);
    }
}
