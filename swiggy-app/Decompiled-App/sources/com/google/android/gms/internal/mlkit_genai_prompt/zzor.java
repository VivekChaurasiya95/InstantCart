package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzor extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzpd zzd;
    final /* synthetic */ zzpb zze;
    final /* synthetic */ Context zzf;
    final /* synthetic */ Function1 zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzor(zzpd zzpdVar, zzpb zzpbVar, Context context, Function1 function1, d dVar) {
        super(2, dVar);
        this.zzd = zzpdVar;
        this.zze = zzpbVar;
        this.zzf = context;
        this.zzg = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzor(this.zzd, this.zze, this.zzf, this.zzg, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzor) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (r12 == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        File file;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                l.b(obj);
            } else {
                file = (File) this.zzb;
                str = (String) this.zza;
                l.b(obj);
            }
            ((Boolean) obj).getClass();
            return null;
        }
        l.b(obj);
        zzpd zzpdVar = this.zzd;
        zzpb zzpbVar = this.zze;
        Context context = this.zzf;
        String strZza = zzpdVar.zza();
        file = new File(zzpbVar.zzs(context), zzpdVar.zzb());
        zzoq zzoqVar = new zzoq(strZza, zzpbVar, context, zzpdVar, this.zzg, null);
        this.zza = strZza;
        this.zzb = file;
        this.zzc = 1;
        if (zzpbVar.zzx(context, zzoqVar, this) != coroutineSingletons) {
            str = strZza;
        }
        return coroutineSingletons;
        try {
            return ParcelFileDescriptor.open(file, 671088640);
        } catch (IOException e2) {
            LogInstrumentation.e("CacheFileManager", "Failed to open cache for writing", e2);
            zzpb zzpbVar2 = this.zze;
            Context context2 = this.zzf;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            obj = zzpbVar2.zzt(context2, str, this);
        }
    }
}
