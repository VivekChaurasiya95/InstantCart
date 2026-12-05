package com.google.mlkit.genai.prompt.java;

import androidx.concurrent.futures.j;
import com.google.mlkit.genai.prompt.Caches;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzi extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ j zzc;
    final /* synthetic */ zzm zzd;
    final /* synthetic */ CreateCachedContextRequest zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(j jVar, zzm zzmVar, CreateCachedContextRequest createCachedContextRequest, d dVar) {
        super(2, dVar);
        this.zzc = jVar;
        this.zzd = zzmVar;
        this.zze = createCachedContextRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzi(this.zzc, this.zzd, this.zze, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzi) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j jVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (this.zzb != 0) {
                jVar = (j) this.zza;
                l.b(obj);
            } else {
                l.b(obj);
                j jVar2 = this.zzc;
                Caches caches = this.zzd.zzb;
                CreateCachedContextRequest createCachedContextRequest = this.zze;
                this.zza = jVar2;
                this.zzb = 1;
                Object objCreate = caches.create(createCachedContextRequest, this);
                if (objCreate == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar = jVar2;
                obj = objCreate;
            }
            jVar.b(obj);
        } catch (Exception e2) {
            this.zzc.d(e2);
        }
        return Unit.f87273a;
    }
}
