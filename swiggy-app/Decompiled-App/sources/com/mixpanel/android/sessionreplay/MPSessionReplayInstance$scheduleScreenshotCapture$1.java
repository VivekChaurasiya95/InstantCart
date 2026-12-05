package com.mixpanel.android.sessionreplay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.MPSessionReplayInstance$scheduleScreenshotCapture$1", f = "MPSessionReplayInstance.kt", l = {388}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class MPSessionReplayInstance$scheduleScreenshotCapture$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f23606a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f23607c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPSessionReplayInstance$scheduleScreenshotCapture$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f23607c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MPSessionReplayInstance$scheduleScreenshotCapture$1(this.f23607c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MPSessionReplayInstance$scheduleScreenshotCapture$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        h hVar2 = this.f23607c;
        if (i2 == 0) {
            l.b(obj);
            this.f23606a = hVar2;
            this.b = 1;
            obj = h.a(hVar2, true, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            hVar = hVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hVar = this.f23606a;
            l.b(obj);
        }
        hVar.r = ((Boolean) obj).booleanValue();
        hVar2.f23639l = false;
        return Unit.f87273a;
    }
}
