package in.swiggy.android.screenshotcapture.internal.capture;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.capture.WindowFrameGrabber$copyViaPixelCopy$2", f = "WindowFrameGrabber.kt", l = {357}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class WindowFrameGrabber$copyViaPixelCopy$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63013a;
    public final /* synthetic */ Window b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f63014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f63015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowFrameGrabber$copyViaPixelCopy$2(Window window, Bitmap bitmap, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = window;
        this.f63014c = bitmap;
        this.f63015d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WindowFrameGrabber$copyViaPixelCopy$2(this.b, this.f63014c, this.f63015d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowFrameGrabber$copyViaPixelCopy$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63013a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        Window window = this.b;
        Bitmap bitmap = this.f63014c;
        l lVar = this.f63015d;
        this.f63013a = 1;
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
        mVar.t();
        try {
            PixelCopy.request(window, (Rect) null, bitmap, new k(mVar), (Handler) lVar.f63053d.getF87262a());
        } catch (Exception unused) {
            if (mVar.x()) {
                kotlin.k kVar = Result.b;
                mVar.resumeWith(Boolean.FALSE);
            }
        }
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS == coroutineSingletons ? coroutineSingletons : objS;
    }
}
