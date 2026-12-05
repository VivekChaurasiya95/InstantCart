package com.mixpanel.android.sessionreplay.tracking;

import android.graphics.Bitmap;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.tracking.ScreenRecorder$captureScreenshot$2$1", f = "ScreenRecorder.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)[B"}, k = 3, mv = {2, 0, 0})
final class ScreenRecorder$captureScreenshot$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super byte[]>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f23781a;
    public final /* synthetic */ Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f23782c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecorder$captureScreenshot$2$1(g gVar, Bitmap bitmap, a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f23781a = gVar;
        this.b = bitmap;
        this.f23782c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenRecorder$captureScreenshot$2$1(this.f23781a, this.b, this.f23782c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecorder$captureScreenshot$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap = this.b;
        a aVar = this.f23782c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            return g.d(this.f23781a, bitmap);
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Failed to compress screenshot: " + e2.getMessage());
            return null;
        } finally {
            aVar.c(bitmap);
        }
    }
}
