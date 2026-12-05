package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzop extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzpd zzc;
    final /* synthetic */ zzpb zzd;
    final /* synthetic */ Context zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzop(zzpd zzpdVar, zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zzc = zzpdVar;
        this.zzd = zzpbVar;
        this.zze = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzop(this.zzc, this.zzd, this.zze, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzop) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strZza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (this.zzb == 0) {
                l.b(obj);
                zzpd zzpdVar = this.zzc;
                zzpb zzpbVar = this.zzd;
                Context context = this.zze;
                strZza = zzpdVar.zza();
                File file = new File(zzpbVar.zzs(context), zzpdVar.zzb());
                if (file.exists()) {
                    return ParcelFileDescriptor.open(file, 268435456);
                }
                LogInstrumentation.w("CacheFileManager", "Cache file not found for name: " + strZza + ". Cleaning up index.");
                this.zza = strZza;
                this.zzb = 1;
                obj = zzpbVar.zzt(context, strZza, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                strZza = (String) this.zza;
                l.b(obj);
            }
            ((Boolean) obj).getClass();
            throw new FileNotFoundException("Cache file not found for name: " + strZza);
        } catch (IOException e2) {
            LogInstrumentation.e("CacheFileManager", "Failed to open cache for reading", e2);
            return null;
        }
    }
}
