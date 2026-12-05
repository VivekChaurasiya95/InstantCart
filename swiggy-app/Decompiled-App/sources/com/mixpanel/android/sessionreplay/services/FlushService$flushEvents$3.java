package com.mixpanel.android.sessionreplay.services;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "com.mixpanel.android.sessionreplay.services.FlushService$flushEvents$3", f = "FlushService.kt", l = {175, 100, 101}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class FlushService$flushEvents$3 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f23745a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f23746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f23749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f23750g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlushService$flushEvents$3(a aVar, Function0 function0, d dVar) {
        super(2, dVar);
        this.f23749f = aVar;
        this.f23750g = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FlushService$flushEvents$3(this.f23749f, this.f23750g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlushService$flushEvents$3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Function0 function0;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        kotlinx.coroutines.android.d dVar;
        FlushService$flushEvents$3$1$1 flushService$flushEvents$3$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f23748e;
        boolean z = true;
        try {
            if (i2 == 0) {
                l.b(obj);
                aVar = this.f23749f;
                aVar2 = aVar.f23774l;
                this.f23745a = aVar2;
                this.b = aVar;
                function0 = this.f23750g;
                this.f23746c = function0;
                this.f23747d = true;
                this.f23748e = 1;
                if (aVar2.a(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    function0 = (Function0) this.b;
                    kotlinx.coroutines.sync.a aVar4 = this.f23745a;
                    try {
                        l.b(obj);
                        aVar2 = aVar4;
                        e eVar = o0.f88175a;
                        dVar = m.f88127a;
                        flushService$flushEvents$3$1$1 = new FlushService$flushEvents$3$1$1(function0, null);
                        this.f23745a = aVar2;
                        this.b = null;
                        this.f23748e = 3;
                        if (n.D(dVar, flushService$flushEvents$3$1$1, this) != coroutineSingletons) {
                            aVar3 = aVar2;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar3 = aVar4;
                    }
                } else {
                    if (i2 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aVar3 = this.f23745a;
                    try {
                        l.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                aVar3.e(null);
                throw th;
            }
            z = this.f23747d;
            function0 = this.f23746c;
            aVar = (a) this.b;
            kotlinx.coroutines.sync.a aVar5 = this.f23745a;
            l.b(obj);
            aVar2 = aVar5;
            aVar3.e(null);
            return Unit.f87273a;
            this.f23745a = aVar2;
            this.b = function0;
            this.f23746c = null;
            this.f23748e = 2;
            if (a.a(aVar, z, this) != coroutineSingletons) {
                e eVar2 = o0.f88175a;
                dVar = m.f88127a;
                flushService$flushEvents$3$1$1 = new FlushService$flushEvents$3$1$1(function0, null);
                this.f23745a = aVar2;
                this.b = null;
                this.f23748e = 3;
                if (n.D(dVar, flushService$flushEvents$3$1$1, this) != coroutineSingletons) {
                    aVar3 = aVar2;
                    aVar3.e(null);
                    return Unit.f87273a;
                }
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            kotlinx.coroutines.sync.a aVar6 = aVar2;
            th = th4;
            aVar3 = aVar6;
        }
    }
}
