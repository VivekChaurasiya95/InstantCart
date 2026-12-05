package com.mixpanel.android.sessionreplay;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.ForegroundAwaiter$waitForForeground$2", f = "ForegroundAwaiter.kt", l = {58}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class ForegroundAwaiter$waitForForeground$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23595a;
    public /* synthetic */ Object b;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ForegroundAwaiter$waitForForeground$2 foregroundAwaiter$waitForForeground$2 = new ForegroundAwaiter$waitForForeground$2(2, dVar);
        foregroundAwaiter$waitForForeground$2.b = obj;
        return foregroundAwaiter$waitForForeground$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForegroundAwaiter$waitForForeground$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f23595a;
        if (i2 == 0) {
            l.b(obj);
            d0 d0Var = (d0) this.b;
            ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.INSTANCE;
            if (companion.get().getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "App already in foreground, continuing initialization immediately");
                return Unit.f87273a;
            }
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Waiting for app to enter foreground before continuing initialization");
            this.b = d0Var;
            this.f23595a = 1;
            m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
            mVar.t();
            b bVar = new b(mVar);
            companion.get().getLifecycle().addObserver(bVar);
            mVar.v(new a(d0Var, bVar));
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
