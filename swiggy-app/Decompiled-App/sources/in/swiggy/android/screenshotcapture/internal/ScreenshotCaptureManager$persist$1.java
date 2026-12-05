package in.swiggy.android.screenshotcapture.internal;

import android.graphics.Bitmap;
import in.swiggy.android.screenshotcapture.kit.q;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.ScreenshotCaptureManager", f = "ScreenshotCaptureManager.kt", l = {244, 264}, m = "persist", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotCaptureManager$persist$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.screenshotcapture.kit.b f62988a;
    public in.swiggy.android.screenshotcapture.kit.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f62989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f62990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f62991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f62992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f62993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62994h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCaptureManager$persist$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62993g = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62992f = obj;
        this.f62994h |= Integer.MIN_VALUE;
        return this.f62993g.e(null, null, 0L, null, this);
    }
}
