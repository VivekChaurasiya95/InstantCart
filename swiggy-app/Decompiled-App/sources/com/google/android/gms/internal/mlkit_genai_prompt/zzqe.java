package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.DownloadStatus;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzqe extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Function2 zzb;
    final /* synthetic */ zzqd zzc;
    final /* synthetic */ n zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqe(Function2 function2, zzqd zzqdVar, n nVar, d dVar) {
        super(2, dVar);
        this.zzb = function2;
        this.zzc = zzqdVar;
        this.zzd = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzqe(this.zzb, this.zzc, this.zzd, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqe) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (this.zza != 0) {
                l.b(obj);
                this = this;
            } else {
                l.b(obj);
                Function2 function2 = this.zzb;
                zzqd zzqdVar = this.zzc;
                this.zza = 1;
                Object objInvoke = function2.invoke(zzqdVar, this);
                this = objInvoke;
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } catch (GenAiException e2) {
            m mVar = (m) this.zzd;
            mVar.g(new DownloadStatus.DownloadFailed(e2));
            mVar.k0(e2);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            GenAiException genAiException = new GenAiException(message, th, 0);
            m mVar2 = (m) this.zzd;
            mVar2.g(new DownloadStatus.DownloadFailed(genAiException));
            mVar2.k0(genAiException);
        }
        return Unit.f87273a;
    }
}
