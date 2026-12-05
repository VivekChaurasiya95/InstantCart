package in.swiggy.android.screenshotcapture.internal.capture;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.capture.WindowFrameGrabber$grab$2", f = "WindowFrameGrabber.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class WindowFrameGrabber$grab$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f63026a;
    public final /* synthetic */ Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f63027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f63028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowFrameGrabber$grab$2(l lVar, Bitmap bitmap, j jVar, i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63026a = lVar;
        this.b = bitmap;
        this.f63027c = jVar;
        this.f63028d = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WindowFrameGrabber$grab$2(this.f63026a, this.b, this.f63027c, this.f63028d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowFrameGrabber$grab$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.mxn_common.helpers.b bVar = this.f63026a.f63051a;
        ArrayList<Rect> arrayList = this.f63027c.f63048g;
        float f2 = this.f63028d.f63038a;
        Bitmap bitmap = this.b;
        bitmap.getClass();
        if (!arrayList.isEmpty() && bitmap.isMutable()) {
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint();
            paint.setColor(-14606047);
            paint.setStyle(Paint.Style.FILL);
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            Rect rect2 = new Rect();
            for (Rect rect3 : arrayList) {
                rect2.set((int) (rect3.left * f2), (int) (rect3.top * f2), (int) (rect3.right * f2), (int) (rect3.bottom * f2));
                if (rect2.intersect(rect)) {
                    canvas.drawRect(rect2, paint);
                }
            }
        }
        return Unit.f87273a;
    }
}
