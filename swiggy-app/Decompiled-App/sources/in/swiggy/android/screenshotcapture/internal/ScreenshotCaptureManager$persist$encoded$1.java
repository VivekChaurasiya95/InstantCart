package in.swiggy.android.screenshotcapture.internal;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.ScreenshotCaptureManager$persist$encoded$1", f = "ScreenshotCaptureManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/screenshotcapture/internal/image/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/screenshotcapture/internal/image/a;"}, k = 3, mv = {2, 2, 0})
final class ScreenshotCaptureManager$persist$encoded$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.screenshotcapture.internal.image.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f62995a;
    public final /* synthetic */ Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.screenshotcapture.kit.a f62996c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCaptureManager$persist$encoded$1(b bVar, Bitmap bitmap, in.swiggy.android.screenshotcapture.kit.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62995a = bVar;
        this.b = bitmap;
        this.f62996c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotCaptureManager$persist$encoded$1(this.f62995a, this.b, this.f62996c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotCaptureManager$persist$encoded$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return in.swiggy.android.screenshotcapture.internal.image.c.a(this.b, this.f62996c);
    }
}
