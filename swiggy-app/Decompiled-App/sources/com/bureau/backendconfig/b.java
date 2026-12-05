package com.bureau.backendconfig;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.internal.time.zzan;
import com.google.android.gms.internal.time.zzhl;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import j$.time.Clock;
import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.k;
import kotlin.l;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15633a;

    @c(c = "com.bureau.backendconfig.CurrentTimeProvider", f = "CurrentTimeProvider.kt", l = {32}, m = "getAccurateTimeInSeconds")
    public final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f15634a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15636d;

        public a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.f15636d |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    public b(Context context) {
        context.getClass();
        this.f15633a = context;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(ContinuationImpl continuationImpl) {
        a aVar;
        Serializable failure;
        Object failure2;
        Object failure3;
        long jLongValue;
        if (continuationImpl instanceof a) {
            aVar = (a) continuationImpl;
            int i2 = aVar.f15636d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f15636d = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuationImpl);
            }
        } else {
            aVar = new a(continuationImpl);
        }
        Object objB = aVar.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aVar.f15636d;
        try {
            if (i3 == 0) {
                l.b(objB);
                k kVar = Result.b;
                Context context = this.f15633a;
                Task taskL = new zzan(context).zzc().l(zzhl.zza(), new androidx.emoji2.text.l(context.getApplicationContext(), false));
                taskL.getClass();
                aVar.f15634a = this;
                aVar.f15636d = 1;
                objB = s.b(taskL, aVar);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = aVar.f15634a;
                l.b(objB);
            }
            Long lComputeCurrentUnixEpochMillis = ((com.google.android.gms.time.b) objB).computeCurrentUnixEpochMillis();
            if (lComputeCurrentUnixEpochMillis == null) {
                throw new IllegalStateException("No TrustedTime signal yet");
            }
            failure = new Long(lComputeCurrentUnixEpochMillis.longValue() / 1000);
            k kVar2 = Result.b;
            if (Result.a(failure) != null) {
                this.getClass();
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        failure2 = Long.valueOf(Clock.VivifiedWrapper.convert(SystemClock.currentNetworkTimeClock()).millis() / 1000);
                    } catch (Throwable th) {
                        k kVar3 = Result.b;
                        failure2 = new Result.Failure(th);
                    }
                    Throwable thA = Result.a(failure2);
                    if (thA != null) {
                        LogInstrumentation.e("AccurateTime", "Network time unavailable", thA);
                    }
                    if (failure2 instanceof Result.Failure) {
                        failure2 = null;
                    }
                    Long l2 = (Long) failure2;
                    if (l2 == null) {
                        try {
                            failure3 = Long.valueOf(Clock.VivifiedWrapper.convert(SystemClock.currentGnssTimeClock()).millis() / 1000);
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure3 = new Result.Failure(th2);
                        }
                        Throwable thA2 = Result.a(failure3);
                        if (thA2 != null) {
                            LogInstrumentation.e("AccurateTime", "GNSS time unavailable", thA2);
                        }
                        l2 = (Long) (failure3 instanceof Result.Failure ? null : failure3);
                        if (l2 == null) {
                            jLongValue = System.currentTimeMillis() / 1000;
                        }
                    }
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = System.currentTimeMillis() / 1000;
                }
                failure = new Long(jLongValue);
            }
            return failure;
        } catch (Throwable th3) {
            k kVar5 = Result.b;
            failure = new Result.Failure(th3);
        }
    }
}
