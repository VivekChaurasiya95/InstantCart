package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import defpackage.e;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.collections.z;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzrx extends zzamc implements AutoCloseable {

    @NotNull
    private final ConcurrentHashMap zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzrx(int i2, ExecutorService executorService, @NotNull zzalv zzalvVar) {
        super(executorService, i2, -1, zzalvVar);
        zzalvVar.getClass();
        ExecutorService executorServiceZzw = zzw();
        executorServiceZzw.getClass();
        n.a(new a1(executorServiceZzw));
        this.zza = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzc(zzrx zzrxVar, d dVar) {
        zzrv zzrvVar;
        if (dVar instanceof zzrv) {
            zzrvVar = (zzrv) dVar;
            int i2 = zzrvVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrvVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzrvVar = new zzrv(zzrxVar, dVar);
            }
        } else {
            zzrvVar = new zzrv(zzrxVar, dVar);
        }
        Object obj = zzrvVar.zza;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrvVar.zzc;
        try {
            if (i3 == 0) {
                l.b(obj);
                zzrvVar.zzc = 1;
                Object objZzb = super.zzb(zzrvVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.concurrent.ConcurrentHashMap] */
    public static Object zze(zzrx zzrxVar, GenerateContentRequest generateContentRequest, zzry zzryVar, StreamingCallback streamingCallback, d dVar) {
        zzrw zzrwVar;
        zzrx zzrxVar2;
        if (dVar instanceof zzrw) {
            zzrwVar = (zzrw) dVar;
            int i2 = zzrwVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrwVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzrwVar = new zzrw(zzrxVar, dVar);
            }
        } else {
            zzrwVar = new zzrw(zzrxVar, dVar);
        }
        Object objZzI = zzrwVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrwVar.zzc;
        try {
            if (i3 == 0) {
                l.b(objZzI);
                zzrxVar.zza.put(generateContentRequest, zzryVar);
                zzrwVar.zzd = zzrxVar;
                zzrwVar.zze = generateContentRequest;
                zzrwVar.zzc = 1;
                objZzI = zzrxVar.zzI(generateContentRequest, streamingCallback, zzrwVar);
                zzrxVar2 = zzrxVar;
                if (objZzI == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                generateContentRequest = zzrwVar.zze;
                zzrx zzrxVar3 = zzrwVar.zzd;
                l.b(objZzI);
                zzrxVar2 = zzrxVar3;
            }
            zzrxVar = zzrxVar2.zza;
            zzrxVar.remove(generateContentRequest);
            return objZzI;
        } catch (Throwable th) {
            zzrxVar.zza.remove(generateContentRequest);
            throw th;
        }
    }

    private static final zzhn zzg(zzry zzryVar) throws GenAiException {
        String strZzc = zzryVar.zzc();
        if (strZzc.length() == 0) {
            throw new GenAiException("Prompt prefix is empty", null, 0);
        }
        if (strZzc.length() > 32000) {
            throw new GenAiException("Prompt prefix length exceeds the limit. Please check the countTokens API.", null, 12);
        }
        ParcelFileDescriptor parcelFileDescriptorZza = zzryVar.zza();
        if (zzryVar.zza() == null) {
            throw new GenAiException("File descriptor to read is null", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
        }
        zzhl zzhlVarZzi = zzhl.zzi(0, strZzc);
        zzhm zzhmVarZzc = zzhn.zzc();
        zzhmVarZzc.zzb(z.c(zzhlVarZzi));
        zzhmVarZzc.zza(parcelFileDescriptorZza);
        zzhn zzhnVarZzc = zzhmVarZzc.zzc();
        zzhnVarZzc.getClass();
        return zzhnVarZzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    @NotNull
    public final zzcy zza(@NotNull zzcr zzcrVar, @NotNull zzcz zzczVar) {
        zzcrVar.getClass();
        zzczVar.getClass();
        zzhy zzhyVarZzd = zzhz.zzd(zzcrVar);
        zzhyVarZzd.zzc(zzczVar);
        zzhw zzhwVarZzf = zzhw.zzf(zzhyVarZzd.zzd());
        zzhwVarZzf.getClass();
        return zzhwVarZzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamc
    public final Object zzb(@NotNull d dVar) {
        return zzc(this, dVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    public final /* bridge */ /* synthetic */ Object zzd(Object obj, StreamingCallback streamingCallback) throws GenAiException {
        GenerateContentRequest generateContentRequest = (GenerateContentRequest) obj;
        generateContentRequest.getClass();
        zzry zzryVar = (zzry) this.zza.get(generateContentRequest);
        if (zzryVar != null) {
            return zzqj.zzb(generateContentRequest, streamingCallback, zzg(zzryVar));
        }
        throw new GenAiException("Prefix parameters not found for request", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaly
    public final /* bridge */ /* synthetic */ Object zzf(Object obj) {
        zzhs zzhsVar = (zzhs) obj;
        zzhsVar.getClass();
        return zzqj.zzc(zzhsVar);
    }
}
