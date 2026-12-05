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
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes4.dex */
final class zzpt extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzh = 0;
    int zza;
    final /* synthetic */ zzpx zzb;
    final /* synthetic */ zzamc zzc;
    final /* synthetic */ DownloadCallback zzd;
    final /* synthetic */ s zze;
    final /* synthetic */ AtomicInteger zzf;
    final /* synthetic */ int zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpt(zzpx zzpxVar, zzamc zzamcVar, DownloadCallback downloadCallback, s sVar, AtomicInteger atomicInteger, int i2, d dVar) {
        super(2, dVar);
        this.zzb = zzpxVar;
        this.zzc = zzamcVar;
        this.zzd = downloadCallback;
        this.zze = sVar;
        this.zzf = atomicInteger;
        this.zzg = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzpt(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzpt) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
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
            s sVar = this.zze;
            final AtomicInteger atomicInteger = this.zzf;
            final int i3 = this.zzg;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzps
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    if (atomicInteger.incrementAndGet() == i3) {
                        downloadCallback.onDownloadCompleted();
                    }
                    return Unit.f87273a;
                }
            };
            this.zza = 1;
            if (zzpxVar.zzj(zzamcVar, downloadCallback, true, sVar, function0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
