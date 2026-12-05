package androidx.compose.ui.scrollcapture;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.runtime.j;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.unit.l;
import androidx.concurrent.futures.q;
import defpackage.w;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;
import kotlinx.coroutines.n;
import kotlinx.coroutines.q1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f8202a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f8203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f8204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f8205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f8206f;

    public a(t tVar, l lVar, q qVar, d dVar, u uVar) {
        this.f8202a = tVar;
        this.b = lVar;
        this.f8203c = dVar;
        this.f8204d = uVar;
        this.f8205e = new q(qVar.b.plus(b.f8207a));
        this.f8206f = new c(lVar.a(), new ComposeScrollCaptureCallback$scrollTracker$1(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(a aVar, ScrollCaptureSession scrollCaptureSession, l lVar, ContinuationImpl continuationImpl) {
        ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2 composeScrollCaptureCallback$onScrollCaptureImageRequest$2;
        int i2;
        int i3;
        Object objA;
        ScrollCaptureSession scrollCaptureSession2;
        l lVar2;
        int i4;
        int i5;
        int iD;
        int iD2;
        int i6;
        int i7;
        Canvas canvasLockHardwareCanvas;
        if (continuationImpl instanceof ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2) {
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2 = (ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2) continuationImpl;
            int i8 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8197g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8197g = i8 - Integer.MIN_VALUE;
            } else {
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2 = new ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2(aVar, continuationImpl);
            }
        } else {
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2 = new ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2(aVar, continuationImpl);
        }
        Object obj = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8195e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8197g;
        if (i9 == 0) {
            kotlin.l.b(obj);
            i2 = lVar.b;
            i3 = lVar.f8736d;
            c cVar = aVar.f8206f;
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8192a = scrollCaptureSession;
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2.b = lVar;
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8193c = i2;
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8194d = i3;
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8197g = 1;
            int i10 = cVar.f8208a;
            if (i2 > i3) {
                kotlinx.io.a.q(w.g(i2, i3, "Expected min=", " ≤ max="));
                return null;
            }
            int i11 = i3 - i2;
            if (i11 > i10) {
                kotlinx.io.a.q(w.g(i11, i10, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            float f2 = i2;
            float f3 = cVar.f8209c;
            if (f2 < f3 || i3 > i10 + f3) {
                objA = cVar.a((((i11 / 2) + i2) - (i10 / 2)) - f3, composeScrollCaptureCallback$onScrollCaptureImageRequest$2);
                if (objA != coroutineSingletons) {
                    objA = Unit.f87273a;
                }
                if (objA != coroutineSingletons) {
                    objA = Unit.f87273a;
                }
            } else {
                objA = Unit.f87273a;
            }
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i9 == 1) {
            int i12 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8194d;
            int i13 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8193c;
            l lVar3 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.b;
            ScrollCaptureSession scrollCaptureSession3 = (ScrollCaptureSession) composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8192a;
            kotlin.l.b(obj);
            i2 = i13;
            lVar = lVar3;
            i3 = i12;
            scrollCaptureSession = scrollCaptureSession3;
        } else {
            if (i9 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i5 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8194d;
            i4 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8193c;
            lVar2 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.b;
            scrollCaptureSession2 = (ScrollCaptureSession) composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8192a;
            kotlin.l.b(obj);
        }
        c cVar2 = aVar.f8206f;
        iD = r.d(i4 - kotlin.math.c.b(cVar2.f8209c), 0, cVar2.f8208a);
        c cVar3 = aVar.f8206f;
        iD2 = r.d(i5 - kotlin.math.c.b(cVar3.f8209c), 0, cVar3.f8208a);
        i6 = lVar2.f8734a;
        i7 = lVar2.f8735c;
        if (iD == iD2) {
            return l.f8733e;
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i6, -iD);
            l lVar4 = aVar.b;
            canvasLockHardwareCanvas.translate(-lVar4.f8734a, -lVar4.b);
            aVar.f8204d.getRootView().draw(canvasLockHardwareCanvas);
            int iB = kotlin.math.c.b(aVar.f8206f.f8209c);
            return new l(i6, iD + iB, i7, iD2 + iB);
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8192a = scrollCaptureSession;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.b = lVar;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8193c = i2;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8194d = i3;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.f8197g = 2;
        if (j.m(composeScrollCaptureCallback$onScrollCaptureImageRequest$2.getContext()).v(ComposeScrollCaptureCallback$onScrollCaptureImageRequest$3.b, composeScrollCaptureCallback$onScrollCaptureImageRequest$2) != coroutineSingletons) {
            scrollCaptureSession2 = scrollCaptureSession;
            lVar2 = lVar;
            i4 = i2;
            i5 = i3;
            c cVar4 = aVar.f8206f;
            iD = r.d(i4 - kotlin.math.c.b(cVar4.f8209c), 0, cVar4.f8208a);
            c cVar5 = aVar.f8206f;
            iD2 = r.d(i5 - kotlin.math.c.b(cVar5.f8209c), 0, cVar5.f8208a);
            i6 = lVar2.f8734a;
            i7 = lVar2.f8735c;
            if (iD == iD2) {
                return l.f8733e;
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i6, -iD);
            l lVar5 = aVar.b;
            canvasLockHardwareCanvas.translate(-lVar5.f8734a, -lVar5.b);
            aVar.f8204d.getRootView().draw(canvasLockHardwareCanvas);
            int iB2 = kotlin.math.c.b(aVar.f8206f.f8209c);
            return new l(i6, iD + iB2, i7, iD2 + iB2);
        }
        return coroutineSingletons;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        n.w(this.f8205e, q1.f88180a, null, new ComposeScrollCaptureCallback$onScrollCaptureEnd$1(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, final CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        u1 u1VarW = n.w(this.f8205e, null, null, new ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1(this, scrollCaptureSession, rect, consumer, null), 3);
        u1VarW.E(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback_androidKt$launchWithCancellationSignal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                return Unit.f87273a;
            }
        });
        cancellationSignal.setOnCancelListener(new androidx.compose.foundation.text.input.internal.l(u1VarW, 1));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(com.facebook.appevents.c.B0(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f8206f.f8209c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ((w2) this.f8203c.f8210a).setValue(Boolean.TRUE);
        runnable.run();
    }
}
