package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.Candidate;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerateContentResponse;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;
import kotlin.l;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.channels.j;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes4.dex */
final class zzqh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ GenerateContentRequest zzb;
    final /* synthetic */ c zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqh(GenerateContentRequest generateContentRequest, c cVar, d dVar) {
        super(2, dVar);
        this.zzb = generateContentRequest;
        this.zzc = cVar;
    }

    public static final void zza(n nVar, String str) throws GenAiException {
        str.getClass();
        Object objA = j.a(nVar, GenerateContentResponse.Companion.zza(z.c(Candidate.Companion.zza(str, null))));
        if (objA instanceof g) {
            throw new GenAiException("Failed to send response to Flow", h.a(objA), 0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzqh zzqhVar = new zzqh(this.zzb, this.zzc, dVar);
        zzqhVar.zzd = obj;
        return zzqhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqh) create((n) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006c A[Catch: Exception -> 0x000f, TryCatch #1 {Exception -> 0x000f, blocks: (B:5:0x000b, B:15:0x0036, B:17:0x0049, B:19:0x004f, B:20:0x0053, B:22:0x006c, B:23:0x0073, B:24:0x007e), top: B:35:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: Exception -> 0x000f, TryCatch #1 {Exception -> 0x000f, blocks: (B:5:0x000b, B:15:0x0036, B:17:0x0049, B:19:0x004f, B:20:0x0053, B:22:0x006c, B:23:0x0073, B:24:0x007e), top: B:35:0x000b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception e2;
        n nVar;
        Candidate candidate;
        int iIntValue;
        Object objA;
        Integer zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.zza != 0) {
            nVar = (n) this.zzd;
            try {
                l.b(obj);
                candidate = (Candidate) CollectionsKt.W(0, ((GenerateContentResponse) obj).getCandidates());
                iIntValue = -100;
                if (candidate != null && (zzb = candidate.getZzb()) != null) {
                    iIntValue = zzb.intValue();
                }
                objA = j.a(nVar, GenerateContentResponse.Companion.zza(z.c(Candidate.Companion.zza("", new Integer(iIntValue)))));
                if (!(objA instanceof g)) {
                    throw new GenAiException("Failed to send the final result to Flow", h.a(objA), 0);
                }
                ((m) nVar).k0(null);
            } catch (Exception e3) {
                e2 = e3;
                ((m) nVar).k0(e2);
            }
        } else {
            l.b(obj);
            final n nVar2 = (n) this.zzd;
            GenerateContentRequest generateContentRequest = this.zzb;
            if (generateContentRequest.getZzd() > 1) {
                com.google.gson.internal.c.t("generateContentStream currently only supports candidateCount of 1. For streaming with multiple candidates, please use the generateContent method with StreamingCallback.");
                return null;
            }
            StreamingCallback streamingCallback = new StreamingCallback() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqg
                @Override // com.google.mlkit.genai.common.StreamingCallback
                public final void onNewText(String str) throws GenAiException {
                    zzqh.zza(nVar2, str);
                }
            };
            try {
                c cVar = this.zzc;
                this.zzd = nVar2;
                this.zza = 1;
                Object objInvoke = cVar.invoke(generateContentRequest, streamingCallback, this);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objInvoke;
                nVar = nVar2;
                candidate = (Candidate) CollectionsKt.W(0, ((GenerateContentResponse) obj).getCandidates());
                iIntValue = -100;
                if (candidate != null) {
                    iIntValue = zzb.intValue();
                }
                objA = j.a(nVar, GenerateContentResponse.Companion.zza(z.c(Candidate.Companion.zza("", new Integer(iIntValue)))));
                if (!(objA instanceof g)) {
                    throw new GenAiException("Failed to send the final result to Flow", h.a(objA), 0);
                }
                ((m) nVar).k0(null);
            } catch (Exception e4) {
                e2 = e4;
                nVar = nVar2;
                ((m) nVar).k0(e2);
            }
        }
        return Unit.f87273a;
    }
}
