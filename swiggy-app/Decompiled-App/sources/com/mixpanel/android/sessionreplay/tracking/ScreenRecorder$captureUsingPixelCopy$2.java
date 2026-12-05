package com.mixpanel.android.sessionreplay.tracking;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.tracking.ScreenRecorder$captureUsingPixelCopy$2", f = "ScreenRecorder.kt", l = {358}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcom/mixpanel/android/sessionreplay/tracking/e;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcom/mixpanel/android/sessionreplay/tracking/e;"}, k = 3, mv = {2, 0, 0})
final class ScreenRecorder$captureUsingPixelCopy$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23787a;
    public final /* synthetic */ Window b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f23788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f23789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecorder$captureUsingPixelCopy$2(Window window, Bitmap bitmap, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = window;
        this.f23788c = bitmap;
        this.f23789d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenRecorder$captureUsingPixelCopy$2(this.b, this.f23788c, this.f23789d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecorder$captureUsingPixelCopy$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f23787a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        Window window = this.b;
        Bitmap bitmap = this.f23788c;
        d dVar = this.f23789d;
        this.f23787a = 1;
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
        mVar.t();
        try {
            PixelCopy.request(window, bitmap, new f(mVar, bitmap, dVar), (Handler) g.f23810e.getF87262a());
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.n("PixelCopy.request threw exception: [", e2.getClass().getSimpleName(), "] ", e2.getMessage()));
            k kVar = Result.b;
            mVar.resumeWith(null);
        }
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS == coroutineSingletons ? coroutineSingletons : objS;
    }
}
