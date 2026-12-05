package com.bureau.devicefingerprint.datacollectors;

import android.location.LocationManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.datacollectors.LocationInfoProvider$checkAndStopAllLocationUpdates$1", f = "LocationInfoProvider.kt", l = {360}, m = "invokeSuspend")
public final class LocationInfoProvider$key extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f15710a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f15712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationInfoProvider$key(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f15712d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LocationInfoProvider$key(this.f15712d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationInfoProvider$key) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar;
        kotlinx.coroutines.sync.c cVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f15711c;
        if (i2 == 0) {
            l.b(obj);
            f fVar2 = this.f15712d;
            kotlinx.coroutines.sync.c cVar2 = fVar2.f15731e;
            this.f15710a = cVar2;
            this.b = fVar2;
            this.f15711c = 1;
            if (cVar2.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVar2;
            cVar = cVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f(Deobfuscator$devicefingerprint$Release.getString(-14239667180931L));
                return null;
            }
            fVar = this.b;
            cVar = this.f15710a;
            l.b(obj);
        }
        try {
            if (fVar.f15730d.get() <= 0) {
                try {
                    d dVar = fVar.f15732f;
                    if (dVar != null) {
                        try {
                            LocationManager locationManager = (LocationManager) fVar.f15729c.getF87262a();
                            if (locationManager != null) {
                                locationManager.removeUpdates(dVar);
                            }
                        } catch (Throwable th) {
                            ExceptionSafeExecutorKt.logError(th);
                        }
                    }
                    fVar.f15732f = null;
                } catch (Throwable th2) {
                    ExceptionSafeExecutorKt.logError(th2);
                }
            }
            cVar.e(null);
            return Unit.f87273a;
        } catch (Throwable th3) {
            cVar.e(null);
            throw th3;
        }
    }
}
