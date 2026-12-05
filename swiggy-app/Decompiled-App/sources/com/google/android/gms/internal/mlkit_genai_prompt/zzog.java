package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import defpackage.e;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzog extends zzamc implements AutoCloseable {

    @NotNull
    private final ConcurrentHashMap zza;

    @NotNull
    private final ConcurrentHashMap zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzog(int i2, ExecutorService executorService, @NotNull zzalv zzalvVar) {
        super(executorService, i2, -1, zzalvVar);
        zzalvVar.getClass();
        this.zza = new ConcurrentHashMap();
        this.zzb = new ConcurrentHashMap();
        ExecutorService executorServiceZzw = zzw();
        executorServiceZzw.getClass();
        n.a(new a1(executorServiceZzw));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzc(zzog zzogVar, d dVar) {
        zzob zzobVar;
        if (dVar instanceof zzob) {
            zzobVar = (zzob) dVar;
            int i2 = zzobVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzobVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzobVar = new zzob(zzogVar, dVar);
            }
        } else {
            zzobVar = new zzob(zzogVar, dVar);
        }
        Object obj = zzobVar.zza;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzobVar.zzc;
        try {
            if (i3 == 0) {
                l.b(obj);
                zzobVar.zzc = 1;
                Object objZzb = super.zzb(zzobVar);
                return objZzb == obj2 ? obj2 : objZzb;
            }
            if (i3 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (GenAiException unused) {
            return new Integer(0);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    @NotNull
    public final zzcy zza(@NotNull zzcr zzcrVar, @NotNull zzcz zzczVar) {
        zzcrVar.getClass();
        zzczVar.getClass();
        zzef zzefVarZzd = zzeg.zzd(zzcrVar);
        zzefVarZzd.zzc(zzczVar);
        zzed zzedVarZzf = zzed.zzf(zzefVarZzd.zzd());
        zzedVarZzf.getClass();
        return zzedVarZzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamc
    public final Object zzb(@NotNull d dVar) {
        return zzc(this, dVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    public final /* bridge */ /* synthetic */ Object zzd(Object obj, StreamingCallback streamingCallback) throws GenAiException {
        CreateCachedContextRequest createCachedContextRequest = (CreateCachedContextRequest) obj;
        createCachedContextRequest.getClass();
        zzry zzryVar = (zzry) this.zzb.get(createCachedContextRequest);
        if (zzryVar == null) {
            throw new GenAiException("Prefix parameters not found for request", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
        }
        String strZzc = zzryVar.zzc();
        if (strZzc.length() == 0) {
            throw new GenAiException("Prompt prefix is empty", null, 0);
        }
        if (strZzc.length() > 32000) {
            throw new GenAiException("Prompt prefix length exceeds the limit. Please check the countTokens API.", null, 12);
        }
        ParcelFileDescriptor parcelFileDescriptorZzb = zzryVar.zzb();
        if (parcelFileDescriptorZzb == null) {
            throw new GenAiException("File descriptor to write is null", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
        }
        zzdy zzdyVarZzq = zzea.zzq();
        zzdyVarZzq.zzf(strZzc);
        zzdyVarZzq.zzl(2);
        zzdyVarZzq.zza(parcelFileDescriptorZzb);
        zzdyVarZzq.zzm(new zzoc(this, createCachedContextRequest));
        zzea zzeaVarZzk = zzdyVarZzq.zzk();
        zzeaVarZzk.getClass();
        return zzeaVarZzk;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    public final /* bridge */ /* synthetic */ Object zzf(Object obj) {
        ((zzeb) obj).getClass();
        return Boolean.TRUE;
    }
}
