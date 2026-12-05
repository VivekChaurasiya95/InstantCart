package com.google.mlkit.genai.prompt.java;

import androidx.concurrent.futures.j;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.GenerativeModel;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzad extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ j zzc;
    final /* synthetic */ zzaf zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ StreamingCallback zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzad(j jVar, zzaf zzafVar, String str, StreamingCallback streamingCallback, d dVar) {
        super(2, dVar);
        this.zzc = jVar;
        this.zzd = zzafVar;
        this.zze = str;
        this.zzf = streamingCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzad(this.zzc, this.zzd, this.zze, this.zzf, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzad) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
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
                GenerativeModel generativeModel = this.zzd.zza;
                String str = this.zze;
                StreamingCallback streamingCallback = this.zzf;
                this.zza = jVar2;
                this.zzb = 1;
                Object objGenerateContent = generativeModel.generateContent(str, streamingCallback, this);
                if (objGenerateContent == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar = jVar2;
                obj = objGenerateContent;
            }
            jVar.b(obj);
        } catch (Exception e2) {
            this.zzc.d(e2);
        }
        return Unit.f87273a;
    }
}
