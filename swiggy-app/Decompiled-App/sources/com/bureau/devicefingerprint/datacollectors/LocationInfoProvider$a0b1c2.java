package com.bureau.devicefingerprint.datacollectors;

import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.datacollectors.LocationInfoProvider$checkAndStartLocationManagerUpdates$1", f = "LocationInfoProvider.kt", l = {360}, m = "invokeSuspend")
public final class LocationInfoProvider$a0b1c2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f15706a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f15709e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationInfoProvider$a0b1c2(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f15709e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LocationInfoProvider$a0b1c2(this.f15709e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationInfoProvider$a0b1c2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar;
        kotlinx.coroutines.sync.c cVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f15708d;
        boolean z = true;
        if (i2 == 0) {
            l.b(obj);
            f fVar2 = this.f15709e;
            kotlinx.coroutines.sync.c cVar2 = fVar2.f15731e;
            this.f15706a = cVar2;
            this.b = fVar2;
            this.f15707c = true;
            this.f15708d = 1;
            if (cVar2.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVar2;
            cVar = cVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f(Deobfuscator$devicefingerprint$Release.getString(-35070258566531L));
                return null;
            }
            z = this.f15707c;
            fVar = this.b;
            cVar = this.f15706a;
            l.b(obj);
        }
        try {
            if (fVar.f15730d.get() > 0) {
                try {
                    f.a(fVar, z);
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                }
            }
            cVar.e(null);
            return Unit.f87273a;
        } catch (Throwable th2) {
            cVar.e(null);
            throw th2;
        }
    }
}
