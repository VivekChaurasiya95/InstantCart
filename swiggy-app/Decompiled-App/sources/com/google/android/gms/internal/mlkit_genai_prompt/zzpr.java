package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.DownloadCallback;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzpr extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzg = 0;
    int zza;
    final /* synthetic */ zzpx zzb;
    final /* synthetic */ zzamc zzc;
    final /* synthetic */ DownloadCallback zzd;
    final /* synthetic */ AtomicInteger zze;
    final /* synthetic */ int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpr(zzpx zzpxVar, zzamc zzamcVar, DownloadCallback downloadCallback, AtomicInteger atomicInteger, int i2, d dVar) {
        super(2, dVar);
        this.zzb = zzpxVar;
        this.zzc = zzamcVar;
        this.zzd = downloadCallback;
        this.zze = atomicInteger;
        this.zzf = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzpr(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzpr) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zza;
        l.b(obj);
        if (i2 == 0) {
            zzpx zzpxVar = this.zzb;
            zzamc zzamcVar = this.zzc;
            final DownloadCallback downloadCallback = this.zzd;
            final AtomicInteger atomicInteger = this.zze;
            final int i3 = this.zzf;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzpq
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    if (atomicInteger.incrementAndGet() == i3) {
                        downloadCallback.onDownloadCompleted();
                    }
                    return Unit.f87273a;
                }
            };
            this.zza = 1;
            if (zzpxVar.zzj(zzamcVar, downloadCallback, false, null, function0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
