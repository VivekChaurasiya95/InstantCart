package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.k;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.DownloadStatus;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.Caches;
import com.google.mlkit.genai.prompt.CountTokensResponse;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import com.google.mlkit.genai.prompt.CreateCachedContextRequestKt;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerateContentRequestKt;
import com.google.mlkit.genai.prompt.GenerateContentResponse;
import com.google.mlkit.genai.prompt.GenerationConfig;
import com.google.mlkit.genai.prompt.GenerativeModel;
import com.google.mlkit.genai.prompt.PromptPrefix;
import com.google.mlkit.genai.prompt.TextPart;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.u;
import kotlin.l;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzrm implements GenerativeModel {

    @NotNull
    public static final zzqu zza = new zzqu(null);

    @NotNull
    private static final Lazy zzb;

    @NotNull
    private final GenerationConfig zzc;

    @NotNull
    private final zzru zzd;

    @NotNull
    private final zzog zze;

    @NotNull
    private final zzrx zzf;

    @NotNull
    private final ExecutorService zzg;

    @NotNull
    private final d0 zzh;

    @NotNull
    private final zzpx zzi;

    @NotNull
    private zzpm zzj;

    @NotNull
    private zzrt zzk;

    @NotNull
    private final Lazy zzl;

    static {
        LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                zzqu zzquVar = zzrm.zza;
                Executor executorD = androidx.compose.ui.graphics.b.d(MlKitContext.getInstance().getApplicationContext());
                executorD.getClass();
                return executorD;
            }
        });
        zzb = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                zzqu zzquVar = zzrm.zza;
                return MlKitContext.getInstance().getApplicationContext();
            }
        });
    }

    public zzrm(@NotNull GenerationConfig generationConfig, @NotNull zzru zzruVar, @NotNull zzog zzogVar, @NotNull zzrx zzrxVar) {
        generationConfig.getClass();
        zzruVar.getClass();
        zzogVar.getClass();
        zzrxVar.getClass();
        this.zzc = generationConfig;
        this.zzd = zzruVar;
        this.zze = zzogVar;
        this.zzf = zzrxVar;
        ExecutorService zza2 = generationConfig.getZza();
        zza2 = zza2 == null ? new MlKitThreadPool() : zza2;
        this.zzg = zza2;
        this.zzh = n.a(new a1(zza2));
        this.zzi = new zzpx(zzruVar, a0.j(zzogVar, zzrxVar));
        zzpl zzplVar = zzpm.zza;
        zzpm zzpmVar = zzpm.zzb;
        if (zzpmVar == null) {
            synchronized (zzplVar) {
                zzpmVar = zzpm.zzb;
                if (zzpmVar == null) {
                    zzpmVar = new zzpm(new zzpb(zza2, ".mlkit_genai_prompt_explicit_prefix_cache", zzpo.zza), null);
                    zzpm.zzb = zzpmVar;
                }
            }
        }
        this.zzj = zzpmVar;
        zzro zzroVar = zzrt.zza;
        zzrt zzrtVar = zzrt.zzb;
        if (zzrtVar == null) {
            synchronized (zzroVar) {
                zzrtVar = zzrt.zzb;
                if (zzrtVar == null) {
                    zzrt zzrtVar2 = new zzrt(new zzpb(zza2, ".mlkit_prefix_cache", zzrq.zza), 0, null, 6, null);
                    zzrt.zzb = zzrtVar2;
                    zzrtVar = zzrtVar2;
                }
            }
        }
        this.zzk = zzrtVar;
        this.zzl = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqs
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return zzrm.zzg(this.zza);
            }
        });
    }

    public static final zzpj zzg(zzrm zzrmVar) {
        return new zzpj(zzqu.zza(zza), zzrmVar.zze, zzrmVar.zzj);
    }

    public static final Object zzn(zzrm zzrmVar, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzrmVar.zzh, null, null, new zzqx(zzrmVar, jVar, null), 3);
        jVar.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqt
            @Override // java.lang.Runnable
            public final void run() {
                zzqu zzquVar = zzrm.zza;
                u1VarW.e(null);
            }
        }, zzrmVar.zzg);
        return "clearCaches";
    }

    public static final Object zzo(zzrm zzrmVar, DownloadCallback downloadCallback, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzrmVar.zzh, null, null, new zzrc(zzrmVar, jVar, downloadCallback, null), 3);
        jVar.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzql
            @Override // java.lang.Runnable
            public final void run() {
                zzqu zzquVar = zzrm.zza;
                u1VarW.e(null);
            }
        }, zzrmVar.zzg);
        return "download";
    }

    public static final Object zzp(zzrm zzrmVar, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzrmVar.zzh, null, null, new zzrl(zzrmVar, jVar, null), 3);
        jVar.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqk
            @Override // java.lang.Runnable
            public final void run() {
                zzqu zzquVar = zzrm.zza;
                u1VarW.e(null);
            }
        }, zzrmVar.zzg);
        return "warmup";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzr(d dVar) {
        zzqv zzqvVar;
        if (dVar instanceof zzqv) {
            zzqvVar = (zzqv) dVar;
            int i2 = zzqvVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzqvVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzqvVar = new zzqv(this, dVar);
            }
        } else {
            zzqvVar = new zzqv(this, dVar);
        }
        Object objZzw = zzqvVar.zza;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzqvVar.zzc;
        if (i3 == 0) {
            l.b(objZzw);
            zzqvVar.zzc = 1;
            objZzw = zzw(zzqvVar);
            if (objZzw == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objZzw);
        }
        return Boolean.valueOf(((Number) objZzw).intValue() == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzs(d dVar) {
        zzqw zzqwVar;
        if (dVar instanceof zzqw) {
            zzqwVar = (zzqw) dVar;
            int i2 = zzqwVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzqwVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzqwVar = new zzqw(this, dVar);
            }
        } else {
            zzqwVar = new zzqw(this, dVar);
        }
        Object objZzx = zzqwVar.zza;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzqwVar.zzc;
        if (i3 == 0) {
            l.b(objZzx);
            zzqwVar.zzc = 1;
            objZzx = zzx(zzqwVar);
            if (objZzx == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objZzx);
        }
        return Boolean.valueOf(((Number) objZzx).intValue() == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf A[PHI: r2 r12 r13
  0x00bf: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v8 java.lang.String) binds: [B:34:0x0088, B:39:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r12v1 com.google.mlkit.genai.prompt.GenerateContentRequest) = 
  (r12v0 com.google.mlkit.genai.prompt.GenerateContentRequest)
  (r12v4 com.google.mlkit.genai.prompt.GenerateContentRequest)
 binds: [B:34:0x0088, B:39:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r13v1 com.google.mlkit.genai.common.StreamingCallback) = (r13v0 com.google.mlkit.genai.common.StreamingCallback), (r13v4 com.google.mlkit.genai.common.StreamingCallback) binds: [B:34:0x0088, B:39:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzt(GenerateContentRequest generateContentRequest, StreamingCallback streamingCallback, d dVar) throws Throwable {
        zzrd zzrdVar;
        String textString;
        String str;
        Object objZzs;
        StreamingCallback streamingCallback2;
        GenerateContentRequest generateContentRequest2;
        String str2;
        StreamingCallback streamingCallback3;
        Object objZzs2;
        GenerateContentRequest generateContentRequest3;
        StreamingCallback streamingCallback4;
        Object objZzI;
        GenerateContentResponse generateContentResponse;
        Object objZzu;
        if (dVar instanceof zzrd) {
            zzrdVar = (zzrd) dVar;
            int i2 = zzrdVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrdVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzrdVar = new zzrd(this, dVar);
            }
        } else {
            zzrdVar = new zzrd(this, dVar);
        }
        Object objZzv = zzrdVar.zzb;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrdVar.zzd;
        if (i3 == 0) {
            l.b(objZzv);
            PromptPrefix zzg = generateContentRequest.getZzg();
            if (zzg == null || (textString = zzg.getTextString()) == null) {
                textString = "";
            }
            String zzh = generateContentRequest.getZzh();
            str = zzh != null ? zzh : "";
            if (textString.length() > 0) {
                zzrdVar.zze = generateContentRequest;
                zzrdVar.zza = streamingCallback;
                zzrdVar.zzf = textString;
                zzrdVar.zzg = str;
                zzrdVar.zzd = 1;
                objZzs = zzs(zzrdVar);
                if (objZzs != obj) {
                }
            } else {
                streamingCallback2 = streamingCallback;
                generateContentRequest2 = generateContentRequest;
                str2 = str;
                if (str2.length() > 0) {
                    zzrdVar.zze = generateContentRequest2;
                    zzrdVar.zza = streamingCallback2;
                    zzrdVar.zzf = str2;
                    zzrdVar.zzg = null;
                    zzrdVar.zzd = 3;
                    objZzs2 = zzs(zzrdVar);
                    if (objZzs2 != obj) {
                        generateContentRequest3 = generateContentRequest2;
                        streamingCallback4 = streamingCallback2;
                        objZzv = objZzs2;
                        if (!((Boolean) objZzv).booleanValue()) {
                            throw new GenAiException("Prefix Caching feature is not available.", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
                        }
                        zzrdVar.zze = null;
                        zzrdVar.zza = null;
                        zzrdVar.zzf = null;
                        zzrdVar.zzd = 4;
                        objZzu = zzu(generateContentRequest3, streamingCallback4, str2, zzrdVar);
                        if (objZzu == obj) {
                            return objZzu;
                        }
                    }
                } else {
                    streamingCallback3 = streamingCallback2;
                    zzru zzruVar = this.zzd;
                    zzrdVar.zze = null;
                    zzrdVar.zza = null;
                    zzrdVar.zzf = null;
                    zzrdVar.zzg = null;
                    zzrdVar.zzd = 5;
                    objZzI = zzruVar.zzI(generateContentRequest2, streamingCallback3, zzrdVar);
                    if (objZzI != obj) {
                        return objZzI;
                    }
                }
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                streamingCallback3 = (StreamingCallback) zzrdVar.zza;
                generateContentRequest2 = zzrdVar.zze;
                l.b(objZzv);
                generateContentResponse = (GenerateContentResponse) objZzv;
                if (generateContentResponse != null) {
                    return generateContentResponse;
                }
                zzru zzruVar2 = this.zzd;
                zzrdVar.zze = null;
                zzrdVar.zza = null;
                zzrdVar.zzf = null;
                zzrdVar.zzg = null;
                zzrdVar.zzd = 5;
                objZzI = zzruVar2.zzI(generateContentRequest2, streamingCallback3, zzrdVar);
                if (objZzI != obj) {
                    return obj;
                }
                return objZzI;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    l.b(objZzv);
                    return objZzv;
                }
                if (i3 == 5) {
                    l.b(objZzv);
                    return objZzv;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = zzrdVar.zzf;
            streamingCallback4 = (StreamingCallback) zzrdVar.zza;
            generateContentRequest3 = zzrdVar.zze;
            l.b(objZzv);
            if (!((Boolean) objZzv).booleanValue()) {
                throw new GenAiException("Prefix Caching feature is not available.", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
            }
            zzrdVar.zze = null;
            zzrdVar.zza = null;
            zzrdVar.zzf = null;
            zzrdVar.zzd = 4;
            objZzu = zzu(generateContentRequest3, streamingCallback4, str2, zzrdVar);
            if (objZzu == obj) {
                return obj;
            }
            return objZzu;
        }
        String str3 = zzrdVar.zzg;
        String str4 = zzrdVar.zzf;
        StreamingCallback streamingCallback5 = (StreamingCallback) zzrdVar.zza;
        GenerateContentRequest generateContentRequest4 = zzrdVar.zze;
        l.b(objZzv);
        str = str3;
        generateContentRequest = generateContentRequest4;
        objZzs = objZzv;
        textString = str4;
        streamingCallback = streamingCallback5;
        if (((Boolean) objZzs).booleanValue()) {
            zzrdVar.zze = generateContentRequest;
            zzrdVar.zza = streamingCallback;
            zzrdVar.zzf = null;
            zzrdVar.zzg = null;
            zzrdVar.zzd = 2;
            objZzv = zzv(generateContentRequest, streamingCallback, textString, zzrdVar);
            if (objZzv != obj) {
                StreamingCallback streamingCallback6 = streamingCallback;
                generateContentRequest2 = generateContentRequest;
                streamingCallback3 = streamingCallback6;
                generateContentResponse = (GenerateContentResponse) objZzv;
                if (generateContentResponse != null) {
                    return generateContentResponse;
                }
                zzru zzruVar3 = this.zzd;
                zzrdVar.zze = null;
                zzrdVar.zza = null;
                zzrdVar.zzf = null;
                zzrdVar.zzg = null;
                zzrdVar.zzd = 5;
                objZzI = zzruVar3.zzI(generateContentRequest2, streamingCallback3, zzrdVar);
                if (objZzI != obj) {
                    return objZzI;
                }
            }
        } else {
            streamingCallback2 = streamingCallback;
            generateContentRequest2 = generateContentRequest;
            str2 = str;
            if (str2.length() > 0) {
                zzrdVar.zze = generateContentRequest2;
                zzrdVar.zza = streamingCallback2;
                zzrdVar.zzf = str2;
                zzrdVar.zzg = null;
                zzrdVar.zzd = 3;
                objZzs2 = zzs(zzrdVar);
                if (objZzs2 != obj) {
                    generateContentRequest3 = generateContentRequest2;
                    streamingCallback4 = streamingCallback2;
                    objZzv = objZzs2;
                    if (!((Boolean) objZzv).booleanValue()) {
                        throw new GenAiException("Prefix Caching feature is not available.", null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
                    }
                    zzrdVar.zze = null;
                    zzrdVar.zza = null;
                    zzrdVar.zzf = null;
                    zzrdVar.zzd = 4;
                    objZzu = zzu(generateContentRequest3, streamingCallback4, str2, zzrdVar);
                    if (objZzu == obj) {
                        return objZzu;
                    }
                }
            } else {
                streamingCallback3 = streamingCallback2;
                zzru zzruVar4 = this.zzd;
                zzrdVar.zze = null;
                zzrdVar.zza = null;
                zzrdVar.zzf = null;
                zzrdVar.zzg = null;
                zzrdVar.zzd = 5;
                objZzI = zzruVar4.zzI(generateContentRequest2, streamingCallback3, zzrdVar);
                if (objZzI != obj) {
                    return objZzI;
                }
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object zzu(GenerateContentRequest generateContentRequest, StreamingCallback streamingCallback, String str, d dVar) throws GenAiException {
        zzrf zzrfVar;
        GenerateContentRequest generateContentRequest2;
        StreamingCallback streamingCallback2;
        String str2;
        zzpn zzpnVar;
        GenerateContentRequest generateContentRequest3;
        StreamingCallback streamingCallback3;
        ParcelFileDescriptor parcelFileDescriptor;
        Object objZze;
        String str3 = str;
        if (dVar instanceof zzrf) {
            zzrfVar = (zzrf) dVar;
            int i2 = zzrfVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrfVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzrfVar = new zzrf(this, dVar);
            }
        } else {
            zzrfVar = new zzrf(this, dVar);
        }
        Object objZze2 = zzrfVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrfVar.zzd;
        if (i3 == 0) {
            l.b(objZze2);
            zzpm zzpmVar = this.zzj;
            Context contextZza = zzqu.zza(zza);
            generateContentRequest2 = generateContentRequest;
            zzrfVar.zze = generateContentRequest2;
            streamingCallback2 = streamingCallback;
            zzrfVar.zza = streamingCallback2;
            zzrfVar.zzf = str3;
            zzrfVar.zzd = 1;
            objZze2 = zzpm.zze(zzpmVar, contextZza, str3, zzrfVar);
            if (objZze2 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            str3 = zzrfVar.zzf;
            StreamingCallback streamingCallback4 = (StreamingCallback) zzrfVar.zza;
            GenerateContentRequest generateContentRequest4 = zzrfVar.zze;
            l.b(objZze2);
            streamingCallback2 = streamingCallback4;
            generateContentRequest2 = generateContentRequest4;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    l.b(objZze2);
                    return objZze2;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzpnVar = zzrfVar.zzg;
            str2 = zzrfVar.zzf;
            streamingCallback3 = (StreamingCallback) zzrfVar.zza;
            generateContentRequest3 = zzrfVar.zze;
            l.b(objZze2);
        }
        parcelFileDescriptor = (ParcelFileDescriptor) objZze2;
        if (parcelFileDescriptor != null) {
            throw new GenAiException("Failed to open cached context for name: ".concat(String.valueOf(str2)), null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
        }
        zzrx zzrxVar = this.zzf;
        zzry zzryVar = new zzry(zzpnVar.zzd(), null, parcelFileDescriptor, 2, null);
        zzrfVar.zze = null;
        zzrfVar.zza = null;
        zzrfVar.zzf = null;
        zzrfVar.zzg = null;
        zzrfVar.zzd = 3;
        objZze = zzrx.zze(zzrxVar, generateContentRequest3, zzryVar, streamingCallback3, zzrfVar);
        if (objZze != coroutineSingletons) {
            return coroutineSingletons;
        }
        return objZze;
        zzpn zzpnVar2 = (zzpn) objZze2;
        if (zzpnVar2 == null) {
            throw new GenAiException("Cached context not found for name: ".concat(String.valueOf(str3)), null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
        }
        zzpm zzpmVar2 = this.zzj;
        Context contextZza2 = zzqu.zza(zza);
        zzrfVar.zze = generateContentRequest2;
        zzrfVar.zza = streamingCallback2;
        zzrfVar.zzf = str3;
        zzrfVar.zzg = zzpnVar2;
        zzrfVar.zzd = 2;
        Object objZzc = zzpm.zzc(zzpmVar2, contextZza2, zzpnVar2, zzrfVar);
        if (objZzc != coroutineSingletons) {
            str2 = str3;
            zzpnVar = zzpnVar2;
            objZze2 = objZzc;
            generateContentRequest3 = generateContentRequest2;
            streamingCallback3 = streamingCallback2;
            parcelFileDescriptor = (ParcelFileDescriptor) objZze2;
            if (parcelFileDescriptor != null) {
                throw new GenAiException("Failed to open cached context for name: ".concat(String.valueOf(str2)), null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
            }
            zzrx zzrxVar2 = this.zzf;
            zzry zzryVar2 = new zzry(zzpnVar.zzd(), null, parcelFileDescriptor, 2, null);
            zzrfVar.zze = null;
            zzrfVar.zza = null;
            zzrfVar.zzf = null;
            zzrfVar.zzg = null;
            zzrfVar.zzd = 3;
            objZze = zzrx.zze(zzrxVar2, generateContentRequest3, zzryVar2, streamingCallback3, zzrfVar);
            if (objZze != coroutineSingletons) {
                return objZze;
            }
        }
        return coroutineSingletons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x026e  */
    /* JADX WARN: Code duplicated, block: B:105:0x026f A[PHI: r0 r7
  0x026f: PHI (r0v9 ??) = (r0v7 ??), (r0v11 ??) binds: [B:82:0x01f3, B:104:0x026e] A[DONT_GENERATE, DONT_INLINE]
  0x026f: PHI (r7v7 int) = (r7v6 int), (r7v8 int) binds: [B:82:0x01f3, B:104:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x0272  */
    /* JADX WARN: Code duplicated, block: B:109:0x028d A[PHI: r2
  0x028d: PHI (r2v16 java.lang.Object) = (r2v14 java.lang.Object), (r2v1 java.lang.Object) binds: [B:108:0x028b, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0291  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1 A[PHI: r0 r2 r7 r11 r12 r13
  0x00b1: PHI (r0v29 int) = (r0v26 int), (r0v38 int) binds: [B:50:0x013e, B:34:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r2v31 java.lang.Object) = (r2v30 java.lang.Object), (r2v1 java.lang.Object) binds: [B:50:0x013e, B:34:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r7v22 ??) = (r7v41 ??), (r7v42 ??) binds: [B:50:0x013e, B:34:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r11v16 java.lang.String) = (r11v40 java.lang.String), (r11v41 java.lang.String) binds: [B:50:0x013e, B:34:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r12v14 com.google.mlkit.genai.common.StreamingCallback) = (r12v37 com.google.mlkit.genai.common.StreamingCallback), (r12v38 com.google.mlkit.genai.common.StreamingCallback) binds: [B:50:0x013e, B:34:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r13v8 com.google.mlkit.genai.prompt.GenerateContentRequest) = 
  (r13v13 com.google.mlkit.genai.prompt.GenerateContentRequest)
  (r13v14 com.google.mlkit.genai.prompt.GenerateContentRequest)
 binds: [B:50:0x013e, B:34:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125 A[Catch: GenAiException -> 0x00b8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {GenAiException -> 0x00b8, blocks: (B:34:0x00ae, B:49:0x0125), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0146 A[Catch: GenAiException -> 0x01b3, TryCatch #3 {GenAiException -> 0x01b3, blocks: (B:52:0x0142, B:54:0x0146, B:56:0x0151), top: B:122:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0151 A[Catch: GenAiException -> 0x01b3, TRY_LEAVE, TryCatch #3 {GenAiException -> 0x01b3, blocks: (B:52:0x0142, B:54:0x0146, B:56:0x0151), top: B:122:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0183  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa A[PHI: r0 r2 r7 r11 r12
  0x01aa: PHI (r0v41 ??) = (r0v55 ??), (r0v43 ??) binds: [B:43:0x0100, B:66:0x01a4] A[DONT_GENERATE, DONT_INLINE]
  0x01aa: PHI (r2v41 com.google.android.gms.internal.mlkit_genai_prompt.zzrp) = 
  (r2v24 com.google.android.gms.internal.mlkit_genai_prompt.zzrp)
  (r2v43 com.google.android.gms.internal.mlkit_genai_prompt.zzrp)
 binds: [B:43:0x0100, B:66:0x01a4] A[DONT_GENERATE, DONT_INLINE]
  0x01aa: PHI (r7v29 int) = (r7v15 int), (r7v31 int) binds: [B:43:0x0100, B:66:0x01a4] A[DONT_GENERATE, DONT_INLINE]
  0x01aa: PHI (r11v26 ??) = (r11v37 ??), (r11v28 ??) binds: [B:43:0x0100, B:66:0x01a4] A[DONT_GENERATE, DONT_INLINE]
  0x01aa: PHI (r12v24 ??) = (r12v33 ??), (r12v26 ??) binds: [B:43:0x0100, B:66:0x01a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1 A[Catch: GenAiException -> 0x01ad, TRY_LEAVE, TryCatch #7 {GenAiException -> 0x01ad, blocks: (B:60:0x016d, B:75:0x01b9, B:76:0x01c0, B:77:0x01c1), top: B:128:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x0208  */
    /* JADX WARN: Code duplicated, block: B:88:0x0213 A[Catch: GenAiException -> 0x005b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {GenAiException -> 0x005b, blocks: (B:20:0x0055, B:88:0x0213), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:90:0x022d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0235 A[Catch: GenAiException -> 0x0252, TryCatch #5 {GenAiException -> 0x0252, blocks: (B:91:0x0230, B:93:0x0235, B:99:0x0254), top: B:126:0x0230 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0250  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x0254 A[Catch: GenAiException -> 0x0252, TRY_LEAVE, TryCatch #5 {GenAiException -> 0x0252, blocks: (B:91:0x0230, B:93:0x0235, B:99:0x0254), top: B:126:0x0230 }] */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a1, code lost:
    
        if (r2 != r6) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a0, code lost:
    
        if (r2 != r6) goto L65;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x0254, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.google.mlkit.genai.common.StreamingCallback] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.google.android.gms.internal.mlkit_genai_prompt.zzrm] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [com.google.android.gms.internal.mlkit_genai_prompt.zzrp] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.mlkit_genai_prompt.zzrp] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [com.google.mlkit.genai.prompt.GenerateContentRequest] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22, types: [com.google.android.gms.internal.mlkit_genai_prompt.zzrp] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.google.android.gms.internal.mlkit_genai_prompt.zzrp] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(GenerateContentRequest generateContentRequest, StreamingCallback streamingCallback, String str, d dVar) throws Throwable {
        zzrg zzrgVar;
        ?? r3;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r0;
        int i2;
        ?? r4;
        ?? r9;
        ?? r5;
        ?? r1;
        int i3;
        ?? r15;
        ?? r7;
        ?? r2;
        ?? r10;
        ParcelFileDescriptor parcelFileDescriptor;
        ?? r6;
        Object objZze;
        ?? r8;
        zzrp zzrpVar;
        StreamingCallback streamingCallback2;
        GenerateContentRequest generateContentRequest2;
        String str2;
        zzrp zzrpVar2;
        Object objZzr;
        String str3;
        int i4;
        zzrp zzrpVar3;
        GenerateContentRequest generateContentRequest3;
        StreamingCallback streamingCallback3;
        GenerateContentRequest generateContentRequest4;
        StreamingCallback streamingCallback4;
        String str4;
        StreamingCallback streamingCallback5;
        String str5;
        ?? r16;
        zzog zzogVar;
        PromptPrefix zzg;
        CreateCachedContextRequest createCachedContextRequest;
        zzry zzryVar;
        GenerateContentRequest generateContentRequest5;
        ?? r17;
        StreamingCallback streamingCallback6;
        String str6;
        GenerateContentRequest generateContentRequest6;
        ?? r18;
        ?? r19;
        ?? r20;
        String str7 = str;
        ?? r21 = "Failed to open file descriptor to create cache for prefix: ";
        if (dVar instanceof zzrg) {
            zzrgVar = (zzrg) dVar;
            int i5 = zzrgVar.zzf;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzrgVar.zzf = i5 - Integer.MIN_VALUE;
            } else {
                zzrgVar = new zzrg(this, dVar);
            }
        } else {
            zzrgVar = new zzrg(this, dVar);
        }
        Object objZzs = zzrgVar.zzd;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r22 = zzrgVar.zzf;
        ?? r23 = 1;
        try {
            try {
                try {
                    switch (r22) {
                        case 0:
                            l.b(objZzs);
                            zzrt zzrtVar = this.zzk;
                            Context contextZza = zzqu.zza(zza);
                            GenerateContentRequest generateContentRequest7 = generateContentRequest;
                            zzrgVar.zza = generateContentRequest7;
                            StreamingCallback streamingCallback7 = streamingCallback;
                            zzrgVar.zzb = streamingCallback7;
                            zzrgVar.zzg = str7;
                            zzrgVar.zzf = 1;
                            objZzs = zzrt.zzf(zzrtVar, contextZza, str7, zzrgVar);
                            str2 = str7;
                            generateContentRequest2 = generateContentRequest7;
                            streamingCallback2 = streamingCallback7;
                            if (objZzs != coroutineSingletons) {
                                zzrpVar2 = (zzrp) objZzs;
                                i2 = 0;
                                r20 = str2;
                                r19 = generateContentRequest2;
                                r18 = streamingCallback2;
                                if (zzrpVar2 != null) {
                                    zzrgVar.zza = generateContentRequest2;
                                    zzrgVar.zzb = streamingCallback2;
                                    zzrgVar.zzg = str2;
                                    zzrgVar.zzh = null;
                                    zzrgVar.zzc = 0;
                                    zzrgVar.zzf = 2;
                                    objZzr = zzr(zzrgVar);
                                    if (objZzr != coroutineSingletons) {
                                        GenerateContentRequest generateContentRequest8 = generateContentRequest2;
                                        str3 = str2;
                                        i4 = 0;
                                        zzrpVar3 = zzrpVar2;
                                        objZzs = objZzr;
                                        generateContentRequest3 = generateContentRequest8;
                                        streamingCallback3 = streamingCallback2;
                                        if (!((Boolean) objZzs).booleanValue()) {
                                            zzrt zzrtVar2 = this.zzk;
                                            Context contextZza2 = zzqu.zza(zza);
                                            zzrgVar.zza = generateContentRequest3;
                                            zzrgVar.zzb = streamingCallback3;
                                            zzrgVar.zzg = str3;
                                            zzrgVar.zzh = zzrpVar3;
                                            zzrgVar.zzc = i4;
                                            zzrgVar.zzf = 3;
                                            objZzs = zzrt.zze(zzrtVar2, contextZza2, str3, zzrgVar);
                                            r22 = zzrpVar3;
                                            str4 = str3;
                                            streamingCallback4 = streamingCallback3;
                                            generateContentRequest4 = generateContentRequest3;
                                            if (objZzs != coroutineSingletons) {
                                                streamingCallback5 = streamingCallback4;
                                                str5 = str4;
                                                try {
                                                    r16 = (ParcelFileDescriptor) objZzs;
                                                    try {
                                                        if (r16 == 0) {
                                                            zzogVar = this.zze;
                                                            generateContentRequest4.getClass();
                                                            zzg = generateContentRequest4.getZzg();
                                                            if (zzg != null) {
                                                                throw new IllegalArgumentException("Prompt prefix is not set.");
                                                            }
                                                            createCachedContextRequest = CreateCachedContextRequestKt.createCachedContextRequest(zzg.getTextString(), zzg);
                                                            try {
                                                                generateContentRequest5 = generateContentRequest4;
                                                                zzryVar = new zzry(str5, r16, null, 4, null);
                                                                zzrgVar.zza = generateContentRequest5;
                                                                zzrgVar.zzb = streamingCallback5;
                                                                zzrgVar.zzg = str5;
                                                                zzrgVar.zzh = r22;
                                                                zzrgVar.zzc = i4;
                                                                zzrgVar.zzf = 4;
                                                                if (n.k(new zzof(zzryVar, zzogVar, createCachedContextRequest, null), zzrgVar) != coroutineSingletons) {
                                                                    r17 = r22;
                                                                    streamingCallback6 = streamingCallback5;
                                                                    str6 = str5;
                                                                    generateContentRequest6 = generateContentRequest5;
                                                                    zzrt zzrtVar3 = this.zzk;
                                                                    Context contextZza3 = zzqu.zza(zza);
                                                                    zzrgVar.zza = generateContentRequest6;
                                                                    zzrgVar.zzb = streamingCallback6;
                                                                    zzrgVar.zzg = str6;
                                                                    zzrgVar.zzh = r17;
                                                                    zzrgVar.zzc = i4;
                                                                    zzrgVar.zzf = 5;
                                                                    objZzs = zzrt.zzf(zzrtVar3, contextZza3, str6, zzrgVar);
                                                                    r21 = r17;
                                                                    r22 = str6;
                                                                    r11 = streamingCallback6;
                                                                    r12 = generateContentRequest6;
                                                                }
                                                            } catch (GenAiException e2) {
                                                                e = e2;
                                                                r16 = generateContentRequest4;
                                                                r23 = streamingCallback5;
                                                                r21 = r22;
                                                                r11 = r23;
                                                                r22 = str5;
                                                                r12 = r16;
                                                                LogInstrumentation.w("GenerativeModel", "Failed to create cache for prefix: ".concat(String.valueOf((Object) r22)), e);
                                                                ?? r24 = r12;
                                                                r13 = r11;
                                                                r14 = r24;
                                                                r0 = r22;
                                                                i2 = 1;
                                                                r4 = r21;
                                                            }
                                                            break;
                                                            r21 = r22;
                                                            r11 = r23;
                                                            r22 = str5;
                                                            r12 = r16;
                                                            LogInstrumentation.w("GenerativeModel", "Failed to create cache for prefix: ".concat(String.valueOf((Object) r22)), e);
                                                            ?? r25 = r12;
                                                            r13 = r11;
                                                            r14 = r25;
                                                            r0 = r22;
                                                            i2 = 1;
                                                            r4 = r21;
                                                            if (r4 == 0) {
                                                                zzrgVar.zza = r14;
                                                                zzrgVar.zzb = r13;
                                                                zzrgVar.zzg = r0;
                                                                zzrgVar.zzh = r4;
                                                                zzrgVar.zzc = i2;
                                                                zzrgVar.zzf = 6;
                                                                objZzs = zzs(zzrgVar);
                                                                if (objZzs != coroutineSingletons) {
                                                                    r9 = r4;
                                                                    r5 = r0;
                                                                    r1 = r13;
                                                                    r15 = r14;
                                                                    if (!((Boolean) objZzs).booleanValue()) {
                                                                        zzrt zzrtVar4 = this.zzk;
                                                                        Context contextZza4 = zzqu.zza(zza);
                                                                        zzrgVar.zza = r15;
                                                                        zzrgVar.zzb = r1;
                                                                        zzrgVar.zzg = r5;
                                                                        zzrgVar.zzh = null;
                                                                        zzrgVar.zzf = 7;
                                                                        objZzs = zzrt.zzd(zzrtVar4, contextZza4, r9, zzrgVar);
                                                                        if (objZzs != coroutineSingletons) {
                                                                            r7 = r15;
                                                                            r2 = r1;
                                                                            r21 = r5;
                                                                            r10 = r21;
                                                                            try {
                                                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                                                if (parcelFileDescriptor == null) {
                                                                                    zzrx zzrxVar = this.zzf;
                                                                                    zzry zzryVar2 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                                                    zzrgVar.zza = r10;
                                                                                    zzrgVar.zzb = null;
                                                                                    zzrgVar.zzg = null;
                                                                                    zzrgVar.zzf = 8;
                                                                                    objZze = zzrx.zze(zzrxVar, r7, zzryVar2, r2, zzrgVar);
                                                                                    if (objZze == coroutineSingletons) {
                                                                                        return objZze;
                                                                                    }
                                                                                } else {
                                                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                                                    r6 = r10;
                                                                                    i3 = 1;
                                                                                    r8 = r6;
                                                                                    if (i3 != 0) {
                                                                                        return null;
                                                                                    }
                                                                                    zzrt zzrtVar5 = this.zzk;
                                                                                    Context contextZza5 = zzqu.zza(zza);
                                                                                    zzrgVar.zza = null;
                                                                                    zzrgVar.zzb = null;
                                                                                    zzrgVar.zzg = null;
                                                                                    zzrgVar.zzh = null;
                                                                                    zzrgVar.zzf = 9;
                                                                                    objZzs = zzrt.zzf(zzrtVar5, contextZza5, r8, zzrgVar);
                                                                                    if (objZzs != coroutineSingletons) {
                                                                                        zzrpVar = (zzrp) objZzs;
                                                                                        if (zzrpVar == null) {
                                                                                            return null;
                                                                                        }
                                                                                        zzrt zzrtVar6 = this.zzk;
                                                                                        Context contextZza6 = zzqu.zza(zza);
                                                                                        zzrgVar.zzf = 10;
                                                                                        objZzs = zzrtVar6.zzc.zzt(contextZza6, zzrpVar.zza(), zzrgVar);
                                                                                    }
                                                                                }
                                                                            } catch (GenAiException e3) {
                                                                                e = e3;
                                                                                r3 = r10;
                                                                                LogInstrumentation.w("GenerativeModel", "Inference failed with prefix cache, retry without cache.", e);
                                                                                r6 = r3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        r0 = r5;
                                                                        i3 = i2;
                                                                        r8 = r0;
                                                                        if (i3 != 0) {
                                                                            return null;
                                                                        }
                                                                        zzrt zzrtVar7 = this.zzk;
                                                                        Context contextZza7 = zzqu.zza(zza);
                                                                        zzrgVar.zza = null;
                                                                        zzrgVar.zzb = null;
                                                                        zzrgVar.zzg = null;
                                                                        zzrgVar.zzh = null;
                                                                        zzrgVar.zzf = 9;
                                                                        objZzs = zzrt.zzf(zzrtVar7, contextZza7, r8, zzrgVar);
                                                                        if (objZzs != coroutineSingletons) {
                                                                            zzrpVar = (zzrp) objZzs;
                                                                            if (zzrpVar == null) {
                                                                                return null;
                                                                            }
                                                                            zzrt zzrtVar8 = this.zzk;
                                                                            Context contextZza8 = zzqu.zza(zza);
                                                                            zzrgVar.zzf = 10;
                                                                            objZzs = zzrtVar8.zzc.zzt(contextZza8, zzrpVar.zza(), zzrgVar);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                i3 = i2;
                                                                r8 = r0;
                                                                if (i3 != 0) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar9 = this.zzk;
                                                                Context contextZza9 = zzqu.zza(zza);
                                                                zzrgVar.zza = null;
                                                                zzrgVar.zzb = null;
                                                                zzrgVar.zzg = null;
                                                                zzrgVar.zzh = null;
                                                                zzrgVar.zzf = 9;
                                                                objZzs = zzrt.zzf(zzrtVar9, contextZza9, r8, zzrgVar);
                                                                if (objZzs != coroutineSingletons) {
                                                                    zzrpVar = (zzrp) objZzs;
                                                                    if (zzrpVar == null) {
                                                                        return null;
                                                                    }
                                                                    zzrt zzrtVar10 = this.zzk;
                                                                    Context contextZza10 = zzqu.zza(zza);
                                                                    zzrgVar.zzf = 10;
                                                                    objZzs = zzrtVar10.zzc.zzt(contextZza10, zzrpVar.zza(), zzrgVar);
                                                                }
                                                            }
                                                        } else {
                                                            GenerateContentRequest generateContentRequest9 = generateContentRequest4;
                                                            LogInstrumentation.w("GenerativeModel", "Failed to open file descriptor to create cache for prefix: " + str5);
                                                            r14 = generateContentRequest9;
                                                            r4 = r22;
                                                            r0 = str5;
                                                            i2 = 1;
                                                            r13 = streamingCallback5;
                                                            if (r4 == 0) {
                                                                zzrgVar.zza = r14;
                                                                zzrgVar.zzb = r13;
                                                                zzrgVar.zzg = r0;
                                                                zzrgVar.zzh = r4;
                                                                zzrgVar.zzc = i2;
                                                                zzrgVar.zzf = 6;
                                                                objZzs = zzs(zzrgVar);
                                                                if (objZzs != coroutineSingletons) {
                                                                    r9 = r4;
                                                                    r5 = r0;
                                                                    r1 = r13;
                                                                    r15 = r14;
                                                                    if (!((Boolean) objZzs).booleanValue()) {
                                                                        zzrt zzrtVar11 = this.zzk;
                                                                        Context contextZza11 = zzqu.zza(zza);
                                                                        zzrgVar.zza = r15;
                                                                        zzrgVar.zzb = r1;
                                                                        zzrgVar.zzg = r5;
                                                                        zzrgVar.zzh = null;
                                                                        zzrgVar.zzf = 7;
                                                                        objZzs = zzrt.zzd(zzrtVar11, contextZza11, r9, zzrgVar);
                                                                        if (objZzs != coroutineSingletons) {
                                                                            r7 = r15;
                                                                            r2 = r1;
                                                                            r21 = r5;
                                                                            r10 = r21;
                                                                            parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                                            if (parcelFileDescriptor == null) {
                                                                                zzrx zzrxVar2 = this.zzf;
                                                                                zzry zzryVar3 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                                                zzrgVar.zza = r10;
                                                                                zzrgVar.zzb = null;
                                                                                zzrgVar.zzg = null;
                                                                                zzrgVar.zzf = 8;
                                                                                objZze = zzrx.zze(zzrxVar2, r7, zzryVar3, r2, zzrgVar);
                                                                                if (objZze == coroutineSingletons) {
                                                                                    return objZze;
                                                                                }
                                                                            } else {
                                                                                LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                                                r6 = r10;
                                                                                i3 = 1;
                                                                                r8 = r6;
                                                                                if (i3 != 0) {
                                                                                    return null;
                                                                                }
                                                                                zzrt zzrtVar12 = this.zzk;
                                                                                Context contextZza12 = zzqu.zza(zza);
                                                                                zzrgVar.zza = null;
                                                                                zzrgVar.zzb = null;
                                                                                zzrgVar.zzg = null;
                                                                                zzrgVar.zzh = null;
                                                                                zzrgVar.zzf = 9;
                                                                                objZzs = zzrt.zzf(zzrtVar12, contextZza12, r8, zzrgVar);
                                                                                if (objZzs != coroutineSingletons) {
                                                                                    zzrpVar = (zzrp) objZzs;
                                                                                    if (zzrpVar == null) {
                                                                                        return null;
                                                                                    }
                                                                                    zzrt zzrtVar13 = this.zzk;
                                                                                    Context contextZza13 = zzqu.zza(zza);
                                                                                    zzrgVar.zzf = 10;
                                                                                    objZzs = zzrtVar13.zzc.zzt(contextZza13, zzrpVar.zza(), zzrgVar);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        r0 = r5;
                                                                        i3 = i2;
                                                                        r8 = r0;
                                                                        if (i3 != 0) {
                                                                            return null;
                                                                        }
                                                                        zzrt zzrtVar14 = this.zzk;
                                                                        Context contextZza14 = zzqu.zza(zza);
                                                                        zzrgVar.zza = null;
                                                                        zzrgVar.zzb = null;
                                                                        zzrgVar.zzg = null;
                                                                        zzrgVar.zzh = null;
                                                                        zzrgVar.zzf = 9;
                                                                        objZzs = zzrt.zzf(zzrtVar14, contextZza14, r8, zzrgVar);
                                                                        if (objZzs != coroutineSingletons) {
                                                                            zzrpVar = (zzrp) objZzs;
                                                                            if (zzrpVar == null) {
                                                                                return null;
                                                                            }
                                                                            zzrt zzrtVar15 = this.zzk;
                                                                            Context contextZza15 = zzqu.zza(zza);
                                                                            zzrgVar.zzf = 10;
                                                                            objZzs = zzrtVar15.zzc.zzt(contextZza15, zzrpVar.zza(), zzrgVar);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                i3 = i2;
                                                                r8 = r0;
                                                                if (i3 != 0) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar16 = this.zzk;
                                                                Context contextZza16 = zzqu.zza(zza);
                                                                zzrgVar.zza = null;
                                                                zzrgVar.zzb = null;
                                                                zzrgVar.zzg = null;
                                                                zzrgVar.zzh = null;
                                                                zzrgVar.zzf = 9;
                                                                objZzs = zzrt.zzf(zzrtVar16, contextZza16, r8, zzrgVar);
                                                                if (objZzs != coroutineSingletons) {
                                                                    zzrpVar = (zzrp) objZzs;
                                                                    if (zzrpVar == null) {
                                                                        return null;
                                                                    }
                                                                    zzrt zzrtVar17 = this.zzk;
                                                                    Context contextZza17 = zzqu.zza(zza);
                                                                    zzrgVar.zzf = 10;
                                                                    objZzs = zzrtVar17.zzc.zzt(contextZza17, zzrpVar.zza(), zzrgVar);
                                                                }
                                                            }
                                                        }
                                                    } catch (GenAiException e4) {
                                                        e = e4;
                                                    }
                                                } catch (GenAiException e5) {
                                                    e = e5;
                                                    r23 = streamingCallback5;
                                                    r16 = generateContentRequest4;
                                                }
                                            }
                                        } else {
                                            r4 = zzrpVar3;
                                            i2 = i4;
                                            r0 = str3;
                                            r14 = generateContentRequest3;
                                            r13 = streamingCallback3;
                                            if (r4 == 0) {
                                                zzrgVar.zza = r14;
                                                zzrgVar.zzb = r13;
                                                zzrgVar.zzg = r0;
                                                zzrgVar.zzh = r4;
                                                zzrgVar.zzc = i2;
                                                zzrgVar.zzf = 6;
                                                objZzs = zzs(zzrgVar);
                                                if (objZzs != coroutineSingletons) {
                                                    r9 = r4;
                                                    r5 = r0;
                                                    r1 = r13;
                                                    r15 = r14;
                                                    if (!((Boolean) objZzs).booleanValue()) {
                                                        zzrt zzrtVar18 = this.zzk;
                                                        Context contextZza18 = zzqu.zza(zza);
                                                        zzrgVar.zza = r15;
                                                        zzrgVar.zzb = r1;
                                                        zzrgVar.zzg = r5;
                                                        zzrgVar.zzh = null;
                                                        zzrgVar.zzf = 7;
                                                        objZzs = zzrt.zzd(zzrtVar18, contextZza18, r9, zzrgVar);
                                                        if (objZzs != coroutineSingletons) {
                                                            r7 = r15;
                                                            r2 = r1;
                                                            r21 = r5;
                                                            r10 = r21;
                                                            parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                            if (parcelFileDescriptor == null) {
                                                                zzrx zzrxVar3 = this.zzf;
                                                                zzry zzryVar4 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                                zzrgVar.zza = r10;
                                                                zzrgVar.zzb = null;
                                                                zzrgVar.zzg = null;
                                                                zzrgVar.zzf = 8;
                                                                objZze = zzrx.zze(zzrxVar3, r7, zzryVar4, r2, zzrgVar);
                                                                if (objZze == coroutineSingletons) {
                                                                    return objZze;
                                                                }
                                                            } else {
                                                                LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                                r6 = r10;
                                                                i3 = 1;
                                                                r8 = r6;
                                                                if (i3 != 0) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar19 = this.zzk;
                                                                Context contextZza19 = zzqu.zza(zza);
                                                                zzrgVar.zza = null;
                                                                zzrgVar.zzb = null;
                                                                zzrgVar.zzg = null;
                                                                zzrgVar.zzh = null;
                                                                zzrgVar.zzf = 9;
                                                                objZzs = zzrt.zzf(zzrtVar19, contextZza19, r8, zzrgVar);
                                                                if (objZzs != coroutineSingletons) {
                                                                    zzrpVar = (zzrp) objZzs;
                                                                    if (zzrpVar == null) {
                                                                        return null;
                                                                    }
                                                                    zzrt zzrtVar110 = this.zzk;
                                                                    Context contextZza110 = zzqu.zza(zza);
                                                                    zzrgVar.zzf = 10;
                                                                    objZzs = zzrtVar110.zzc.zzt(contextZza110, zzrpVar.zza(), zzrgVar);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        r0 = r5;
                                                        i3 = i2;
                                                        r8 = r0;
                                                        if (i3 != 0) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar111 = this.zzk;
                                                        Context contextZza111 = zzqu.zza(zza);
                                                        zzrgVar.zza = null;
                                                        zzrgVar.zzb = null;
                                                        zzrgVar.zzg = null;
                                                        zzrgVar.zzh = null;
                                                        zzrgVar.zzf = 9;
                                                        objZzs = zzrt.zzf(zzrtVar111, contextZza111, r8, zzrgVar);
                                                        if (objZzs != coroutineSingletons) {
                                                            zzrpVar = (zzrp) objZzs;
                                                            if (zzrpVar == null) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar112 = this.zzk;
                                                            Context contextZza112 = zzqu.zza(zza);
                                                            zzrgVar.zzf = 10;
                                                            objZzs = zzrtVar112.zzc.zzt(contextZza112, zzrpVar.zza(), zzrgVar);
                                                        }
                                                    }
                                                }
                                            } else {
                                                i3 = i2;
                                                r8 = r0;
                                                if (i3 != 0) {
                                                    return null;
                                                }
                                                zzrt zzrtVar113 = this.zzk;
                                                Context contextZza113 = zzqu.zza(zza);
                                                zzrgVar.zza = null;
                                                zzrgVar.zzb = null;
                                                zzrgVar.zzg = null;
                                                zzrgVar.zzh = null;
                                                zzrgVar.zzf = 9;
                                                objZzs = zzrt.zzf(zzrtVar113, contextZza113, r8, zzrgVar);
                                                if (objZzs != coroutineSingletons) {
                                                    zzrpVar = (zzrp) objZzs;
                                                    if (zzrpVar == null) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar114 = this.zzk;
                                                    Context contextZza114 = zzqu.zza(zza);
                                                    zzrgVar.zzf = 10;
                                                    objZzs = zzrtVar114.zzc.zzt(contextZza114, zzrpVar.zza(), zzrgVar);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    r4 = zzrpVar2;
                                    r0 = r20;
                                    r14 = r19;
                                    r13 = r18;
                                    if (r4 == 0) {
                                        zzrgVar.zza = r14;
                                        zzrgVar.zzb = r13;
                                        zzrgVar.zzg = r0;
                                        zzrgVar.zzh = r4;
                                        zzrgVar.zzc = i2;
                                        zzrgVar.zzf = 6;
                                        objZzs = zzs(zzrgVar);
                                        if (objZzs != coroutineSingletons) {
                                            r9 = r4;
                                            r5 = r0;
                                            r1 = r13;
                                            r15 = r14;
                                            if (!((Boolean) objZzs).booleanValue()) {
                                                zzrt zzrtVar115 = this.zzk;
                                                Context contextZza115 = zzqu.zza(zza);
                                                zzrgVar.zza = r15;
                                                zzrgVar.zzb = r1;
                                                zzrgVar.zzg = r5;
                                                zzrgVar.zzh = null;
                                                zzrgVar.zzf = 7;
                                                objZzs = zzrt.zzd(zzrtVar115, contextZza115, r9, zzrgVar);
                                                if (objZzs != coroutineSingletons) {
                                                    r7 = r15;
                                                    r2 = r1;
                                                    r21 = r5;
                                                    r10 = r21;
                                                    parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                    if (parcelFileDescriptor == null) {
                                                        zzrx zzrxVar4 = this.zzf;
                                                        zzry zzryVar5 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                        zzrgVar.zza = r10;
                                                        zzrgVar.zzb = null;
                                                        zzrgVar.zzg = null;
                                                        zzrgVar.zzf = 8;
                                                        objZze = zzrx.zze(zzrxVar4, r7, zzryVar5, r2, zzrgVar);
                                                        if (objZze == coroutineSingletons) {
                                                            return objZze;
                                                        }
                                                    } else {
                                                        LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                        r6 = r10;
                                                        i3 = 1;
                                                        r8 = r6;
                                                        if (i3 != 0) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar116 = this.zzk;
                                                        Context contextZza116 = zzqu.zza(zza);
                                                        zzrgVar.zza = null;
                                                        zzrgVar.zzb = null;
                                                        zzrgVar.zzg = null;
                                                        zzrgVar.zzh = null;
                                                        zzrgVar.zzf = 9;
                                                        objZzs = zzrt.zzf(zzrtVar116, contextZza116, r8, zzrgVar);
                                                        if (objZzs != coroutineSingletons) {
                                                            zzrpVar = (zzrp) objZzs;
                                                            if (zzrpVar == null) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar117 = this.zzk;
                                                            Context contextZza117 = zzqu.zza(zza);
                                                            zzrgVar.zzf = 10;
                                                            objZzs = zzrtVar117.zzc.zzt(contextZza117, zzrpVar.zza(), zzrgVar);
                                                        }
                                                    }
                                                }
                                            } else {
                                                r0 = r5;
                                                i3 = i2;
                                                r8 = r0;
                                                if (i3 != 0) {
                                                    return null;
                                                }
                                                zzrt zzrtVar118 = this.zzk;
                                                Context contextZza118 = zzqu.zza(zza);
                                                zzrgVar.zza = null;
                                                zzrgVar.zzb = null;
                                                zzrgVar.zzg = null;
                                                zzrgVar.zzh = null;
                                                zzrgVar.zzf = 9;
                                                objZzs = zzrt.zzf(zzrtVar118, contextZza118, r8, zzrgVar);
                                                if (objZzs != coroutineSingletons) {
                                                    zzrpVar = (zzrp) objZzs;
                                                    if (zzrpVar == null) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar119 = this.zzk;
                                                    Context contextZza119 = zzqu.zza(zza);
                                                    zzrgVar.zzf = 10;
                                                    objZzs = zzrtVar119.zzc.zzt(contextZza119, zzrpVar.zza(), zzrgVar);
                                                }
                                            }
                                        }
                                    } else {
                                        i3 = i2;
                                        r8 = r0;
                                        if (i3 != 0) {
                                            return null;
                                        }
                                        zzrt zzrtVar1110 = this.zzk;
                                        Context contextZza1110 = zzqu.zza(zza);
                                        zzrgVar.zza = null;
                                        zzrgVar.zzb = null;
                                        zzrgVar.zzg = null;
                                        zzrgVar.zzh = null;
                                        zzrgVar.zzf = 9;
                                        objZzs = zzrt.zzf(zzrtVar1110, contextZza1110, r8, zzrgVar);
                                        if (objZzs != coroutineSingletons) {
                                            zzrpVar = (zzrp) objZzs;
                                            if (zzrpVar == null) {
                                                return null;
                                            }
                                            zzrt zzrtVar1111 = this.zzk;
                                            Context contextZza1111 = zzqu.zza(zza);
                                            zzrgVar.zzf = 10;
                                            objZzs = zzrtVar1111.zzc.zzt(contextZza1111, zzrpVar.zza(), zzrgVar);
                                        }
                                    }
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 1:
                            String str8 = zzrgVar.zzg;
                            StreamingCallback streamingCallback8 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest10 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            streamingCallback2 = streamingCallback8;
                            str2 = str8;
                            generateContentRequest2 = generateContentRequest10;
                            zzrpVar2 = (zzrp) objZzs;
                            i2 = 0;
                            r20 = str2;
                            r19 = generateContentRequest2;
                            r18 = streamingCallback2;
                            if (zzrpVar2 != null) {
                                r4 = zzrpVar2;
                                r0 = r20;
                                r14 = r19;
                                r13 = r18;
                                if (r4 == 0) {
                                    zzrgVar.zza = r14;
                                    zzrgVar.zzb = r13;
                                    zzrgVar.zzg = r0;
                                    zzrgVar.zzh = r4;
                                    zzrgVar.zzc = i2;
                                    zzrgVar.zzf = 6;
                                    objZzs = zzs(zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        r9 = r4;
                                        r5 = r0;
                                        r1 = r13;
                                        r15 = r14;
                                        if (!((Boolean) objZzs).booleanValue()) {
                                            zzrt zzrtVar1112 = this.zzk;
                                            Context contextZza1112 = zzqu.zza(zza);
                                            zzrgVar.zza = r15;
                                            zzrgVar.zzb = r1;
                                            zzrgVar.zzg = r5;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 7;
                                            objZzs = zzrt.zzd(zzrtVar1112, contextZza1112, r9, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r7 = r15;
                                                r2 = r1;
                                                r21 = r5;
                                                r10 = r21;
                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                if (parcelFileDescriptor == null) {
                                                    zzrx zzrxVar5 = this.zzf;
                                                    zzry zzryVar6 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                    zzrgVar.zza = r10;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzf = 8;
                                                    objZze = zzrx.zze(zzrxVar5, r7, zzryVar6, r2, zzrgVar);
                                                    if (objZze == coroutineSingletons) {
                                                        return objZze;
                                                    }
                                                } else {
                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                    r6 = r10;
                                                    i3 = 1;
                                                    r8 = r6;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar1113 = this.zzk;
                                                    Context contextZza1113 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar1113, contextZza1113, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar1114 = this.zzk;
                                                        Context contextZza1114 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar1114.zzc.zzt(contextZza1114, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            r0 = r5;
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar1115 = this.zzk;
                                            Context contextZza1115 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar1115, contextZza1115, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar1116 = this.zzk;
                                                Context contextZza1116 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar1116.zzc.zzt(contextZza1116, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i2;
                                    r8 = r0;
                                    if (i3 != 0) {
                                        return null;
                                    }
                                    zzrt zzrtVar1117 = this.zzk;
                                    Context contextZza1117 = zzqu.zza(zza);
                                    zzrgVar.zza = null;
                                    zzrgVar.zzb = null;
                                    zzrgVar.zzg = null;
                                    zzrgVar.zzh = null;
                                    zzrgVar.zzf = 9;
                                    objZzs = zzrt.zzf(zzrtVar1117, contextZza1117, r8, zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        zzrpVar = (zzrp) objZzs;
                                        if (zzrpVar == null) {
                                            return null;
                                        }
                                        zzrt zzrtVar1118 = this.zzk;
                                        Context contextZza1118 = zzqu.zza(zza);
                                        zzrgVar.zzf = 10;
                                        objZzs = zzrtVar1118.zzc.zzt(contextZza1118, zzrpVar.zza(), zzrgVar);
                                    }
                                }
                                break;
                            } else {
                                zzrgVar.zza = generateContentRequest2;
                                zzrgVar.zzb = streamingCallback2;
                                zzrgVar.zzg = str2;
                                zzrgVar.zzh = null;
                                zzrgVar.zzc = 0;
                                zzrgVar.zzf = 2;
                                objZzr = zzr(zzrgVar);
                                if (objZzr != coroutineSingletons) {
                                    GenerateContentRequest generateContentRequest11 = generateContentRequest2;
                                    str3 = str2;
                                    i4 = 0;
                                    zzrpVar3 = zzrpVar2;
                                    objZzs = objZzr;
                                    generateContentRequest3 = generateContentRequest11;
                                    streamingCallback3 = streamingCallback2;
                                    if (!((Boolean) objZzs).booleanValue()) {
                                        zzrt zzrtVar20 = this.zzk;
                                        Context contextZza20 = zzqu.zza(zza);
                                        zzrgVar.zza = generateContentRequest3;
                                        zzrgVar.zzb = streamingCallback3;
                                        zzrgVar.zzg = str3;
                                        zzrgVar.zzh = zzrpVar3;
                                        zzrgVar.zzc = i4;
                                        zzrgVar.zzf = 3;
                                        objZzs = zzrt.zze(zzrtVar20, contextZza20, str3, zzrgVar);
                                        r22 = zzrpVar3;
                                        str4 = str3;
                                        streamingCallback4 = streamingCallback3;
                                        generateContentRequest4 = generateContentRequest3;
                                        if (objZzs != coroutineSingletons) {
                                            streamingCallback5 = streamingCallback4;
                                            str5 = str4;
                                            r16 = (ParcelFileDescriptor) objZzs;
                                            if (r16 == 0) {
                                                zzogVar = this.zze;
                                                generateContentRequest4.getClass();
                                                zzg = generateContentRequest4.getZzg();
                                                if (zzg != null) {
                                                    throw new IllegalArgumentException("Prompt prefix is not set.");
                                                }
                                                createCachedContextRequest = CreateCachedContextRequestKt.createCachedContextRequest(zzg.getTextString(), zzg);
                                                generateContentRequest5 = generateContentRequest4;
                                                zzryVar = new zzry(str5, r16, null, 4, null);
                                                zzrgVar.zza = generateContentRequest5;
                                                zzrgVar.zzb = streamingCallback5;
                                                zzrgVar.zzg = str5;
                                                zzrgVar.zzh = r22;
                                                zzrgVar.zzc = i4;
                                                zzrgVar.zzf = 4;
                                                if (n.k(new zzof(zzryVar, zzogVar, createCachedContextRequest, null), zzrgVar) != coroutineSingletons) {
                                                    r17 = r22;
                                                    streamingCallback6 = streamingCallback5;
                                                    str6 = str5;
                                                    generateContentRequest6 = generateContentRequest5;
                                                    zzrt zzrtVar21 = this.zzk;
                                                    Context contextZza21 = zzqu.zza(zza);
                                                    zzrgVar.zza = generateContentRequest6;
                                                    zzrgVar.zzb = streamingCallback6;
                                                    zzrgVar.zzg = str6;
                                                    zzrgVar.zzh = r17;
                                                    zzrgVar.zzc = i4;
                                                    zzrgVar.zzf = 5;
                                                    objZzs = zzrt.zzf(zzrtVar21, contextZza21, str6, zzrgVar);
                                                    r21 = r17;
                                                    r22 = str6;
                                                    r11 = streamingCallback6;
                                                    r12 = generateContentRequest6;
                                                }
                                                break;
                                                r21 = r22;
                                                r11 = r23;
                                                r22 = str5;
                                                r12 = r16;
                                                LogInstrumentation.w("GenerativeModel", "Failed to create cache for prefix: ".concat(String.valueOf((Object) r22)), e);
                                                ?? r26 = r12;
                                                r13 = r11;
                                                r14 = r26;
                                                r0 = r22;
                                                i2 = 1;
                                                r4 = r21;
                                                if (r4 == 0) {
                                                    zzrgVar.zza = r14;
                                                    zzrgVar.zzb = r13;
                                                    zzrgVar.zzg = r0;
                                                    zzrgVar.zzh = r4;
                                                    zzrgVar.zzc = i2;
                                                    zzrgVar.zzf = 6;
                                                    objZzs = zzs(zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        r9 = r4;
                                                        r5 = r0;
                                                        r1 = r13;
                                                        r15 = r14;
                                                        if (!((Boolean) objZzs).booleanValue()) {
                                                            zzrt zzrtVar1119 = this.zzk;
                                                            Context contextZza1119 = zzqu.zza(zza);
                                                            zzrgVar.zza = r15;
                                                            zzrgVar.zzb = r1;
                                                            zzrgVar.zzg = r5;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 7;
                                                            objZzs = zzrt.zzd(zzrtVar1119, contextZza1119, r9, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                r7 = r15;
                                                                r2 = r1;
                                                                r21 = r5;
                                                                r10 = r21;
                                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                                if (parcelFileDescriptor == null) {
                                                                    zzrx zzrxVar6 = this.zzf;
                                                                    zzry zzryVar7 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                                    zzrgVar.zza = r10;
                                                                    zzrgVar.zzb = null;
                                                                    zzrgVar.zzg = null;
                                                                    zzrgVar.zzf = 8;
                                                                    objZze = zzrx.zze(zzrxVar6, r7, zzryVar7, r2, zzrgVar);
                                                                    if (objZze == coroutineSingletons) {
                                                                        return objZze;
                                                                    }
                                                                } else {
                                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                                    r6 = r10;
                                                                    i3 = 1;
                                                                    r8 = r6;
                                                                    if (i3 != 0) {
                                                                        return null;
                                                                    }
                                                                    zzrt zzrtVar11110 = this.zzk;
                                                                    Context contextZza11110 = zzqu.zza(zza);
                                                                    zzrgVar.zza = null;
                                                                    zzrgVar.zzb = null;
                                                                    zzrgVar.zzg = null;
                                                                    zzrgVar.zzh = null;
                                                                    zzrgVar.zzf = 9;
                                                                    objZzs = zzrt.zzf(zzrtVar11110, contextZza11110, r8, zzrgVar);
                                                                    if (objZzs != coroutineSingletons) {
                                                                        zzrpVar = (zzrp) objZzs;
                                                                        if (zzrpVar == null) {
                                                                            return null;
                                                                        }
                                                                        zzrt zzrtVar11111 = this.zzk;
                                                                        Context contextZza11111 = zzqu.zza(zza);
                                                                        zzrgVar.zzf = 10;
                                                                        objZzs = zzrtVar11111.zzc.zzt(contextZza11111, zzrpVar.zza(), zzrgVar);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            r0 = r5;
                                                            i3 = i2;
                                                            r8 = r0;
                                                            if (i3 != 0) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar11112 = this.zzk;
                                                            Context contextZza11112 = zzqu.zza(zza);
                                                            zzrgVar.zza = null;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 9;
                                                            objZzs = zzrt.zzf(zzrtVar11112, contextZza11112, r8, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                zzrpVar = (zzrp) objZzs;
                                                                if (zzrpVar == null) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar11113 = this.zzk;
                                                                Context contextZza11113 = zzqu.zza(zza);
                                                                zzrgVar.zzf = 10;
                                                                objZzs = zzrtVar11113.zzc.zzt(contextZza11113, zzrpVar.zza(), zzrgVar);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    i3 = i2;
                                                    r8 = r0;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar11114 = this.zzk;
                                                    Context contextZza11114 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar11114, contextZza11114, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar11115 = this.zzk;
                                                        Context contextZza11115 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar11115.zzc.zzt(contextZza11115, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            } else {
                                                GenerateContentRequest generateContentRequest12 = generateContentRequest4;
                                                LogInstrumentation.w("GenerativeModel", "Failed to open file descriptor to create cache for prefix: " + str5);
                                                r14 = generateContentRequest12;
                                                r4 = r22;
                                                r0 = str5;
                                                i2 = 1;
                                                r13 = streamingCallback5;
                                                if (r4 == 0) {
                                                    zzrgVar.zza = r14;
                                                    zzrgVar.zzb = r13;
                                                    zzrgVar.zzg = r0;
                                                    zzrgVar.zzh = r4;
                                                    zzrgVar.zzc = i2;
                                                    zzrgVar.zzf = 6;
                                                    objZzs = zzs(zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        r9 = r4;
                                                        r5 = r0;
                                                        r1 = r13;
                                                        r15 = r14;
                                                        if (!((Boolean) objZzs).booleanValue()) {
                                                            zzrt zzrtVar11116 = this.zzk;
                                                            Context contextZza11116 = zzqu.zza(zza);
                                                            zzrgVar.zza = r15;
                                                            zzrgVar.zzb = r1;
                                                            zzrgVar.zzg = r5;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 7;
                                                            objZzs = zzrt.zzd(zzrtVar11116, contextZza11116, r9, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                r7 = r15;
                                                                r2 = r1;
                                                                r21 = r5;
                                                                r10 = r21;
                                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                                if (parcelFileDescriptor == null) {
                                                                    zzrx zzrxVar7 = this.zzf;
                                                                    zzry zzryVar8 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                                    zzrgVar.zza = r10;
                                                                    zzrgVar.zzb = null;
                                                                    zzrgVar.zzg = null;
                                                                    zzrgVar.zzf = 8;
                                                                    objZze = zzrx.zze(zzrxVar7, r7, zzryVar8, r2, zzrgVar);
                                                                    if (objZze == coroutineSingletons) {
                                                                        return objZze;
                                                                    }
                                                                } else {
                                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                                    r6 = r10;
                                                                    i3 = 1;
                                                                    r8 = r6;
                                                                    if (i3 != 0) {
                                                                        return null;
                                                                    }
                                                                    zzrt zzrtVar11117 = this.zzk;
                                                                    Context contextZza11117 = zzqu.zza(zza);
                                                                    zzrgVar.zza = null;
                                                                    zzrgVar.zzb = null;
                                                                    zzrgVar.zzg = null;
                                                                    zzrgVar.zzh = null;
                                                                    zzrgVar.zzf = 9;
                                                                    objZzs = zzrt.zzf(zzrtVar11117, contextZza11117, r8, zzrgVar);
                                                                    if (objZzs != coroutineSingletons) {
                                                                        zzrpVar = (zzrp) objZzs;
                                                                        if (zzrpVar == null) {
                                                                            return null;
                                                                        }
                                                                        zzrt zzrtVar11118 = this.zzk;
                                                                        Context contextZza11118 = zzqu.zza(zza);
                                                                        zzrgVar.zzf = 10;
                                                                        objZzs = zzrtVar11118.zzc.zzt(contextZza11118, zzrpVar.zza(), zzrgVar);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            r0 = r5;
                                                            i3 = i2;
                                                            r8 = r0;
                                                            if (i3 != 0) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar11119 = this.zzk;
                                                            Context contextZza11119 = zzqu.zza(zza);
                                                            zzrgVar.zza = null;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 9;
                                                            objZzs = zzrt.zzf(zzrtVar11119, contextZza11119, r8, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                zzrpVar = (zzrp) objZzs;
                                                                if (zzrpVar == null) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar111110 = this.zzk;
                                                                Context contextZza111110 = zzqu.zza(zza);
                                                                zzrgVar.zzf = 10;
                                                                objZzs = zzrtVar111110.zzc.zzt(contextZza111110, zzrpVar.zza(), zzrgVar);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    i3 = i2;
                                                    r8 = r0;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar111111 = this.zzk;
                                                    Context contextZza111111 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar111111, contextZza111111, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar111112 = this.zzk;
                                                        Context contextZza111112 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar111112.zzc.zzt(contextZza111112, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        r4 = zzrpVar3;
                                        i2 = i4;
                                        r0 = str3;
                                        r14 = generateContentRequest3;
                                        r13 = streamingCallback3;
                                        if (r4 == 0) {
                                            zzrgVar.zza = r14;
                                            zzrgVar.zzb = r13;
                                            zzrgVar.zzg = r0;
                                            zzrgVar.zzh = r4;
                                            zzrgVar.zzc = i2;
                                            zzrgVar.zzf = 6;
                                            objZzs = zzs(zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r9 = r4;
                                                r5 = r0;
                                                r1 = r13;
                                                r15 = r14;
                                                if (!((Boolean) objZzs).booleanValue()) {
                                                    zzrt zzrtVar111113 = this.zzk;
                                                    Context contextZza111113 = zzqu.zza(zza);
                                                    zzrgVar.zza = r15;
                                                    zzrgVar.zzb = r1;
                                                    zzrgVar.zzg = r5;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 7;
                                                    objZzs = zzrt.zzd(zzrtVar111113, contextZza111113, r9, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        r7 = r15;
                                                        r2 = r1;
                                                        r21 = r5;
                                                        r10 = r21;
                                                        parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                        if (parcelFileDescriptor == null) {
                                                            zzrx zzrxVar8 = this.zzf;
                                                            zzry zzryVar9 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                            zzrgVar.zza = r10;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzf = 8;
                                                            objZze = zzrx.zze(zzrxVar8, r7, zzryVar9, r2, zzrgVar);
                                                            if (objZze == coroutineSingletons) {
                                                                return objZze;
                                                            }
                                                        } else {
                                                            LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                            r6 = r10;
                                                            i3 = 1;
                                                            r8 = r6;
                                                            if (i3 != 0) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar111114 = this.zzk;
                                                            Context contextZza111114 = zzqu.zza(zza);
                                                            zzrgVar.zza = null;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 9;
                                                            objZzs = zzrt.zzf(zzrtVar111114, contextZza111114, r8, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                zzrpVar = (zzrp) objZzs;
                                                                if (zzrpVar == null) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar111115 = this.zzk;
                                                                Context contextZza111115 = zzqu.zza(zza);
                                                                zzrgVar.zzf = 10;
                                                                objZzs = zzrtVar111115.zzc.zzt(contextZza111115, zzrpVar.zza(), zzrgVar);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    r0 = r5;
                                                    i3 = i2;
                                                    r8 = r0;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar111116 = this.zzk;
                                                    Context contextZza111116 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar111116, contextZza111116, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar111117 = this.zzk;
                                                        Context contextZza111117 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar111117.zzc.zzt(contextZza111117, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar111118 = this.zzk;
                                            Context contextZza111118 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar111118, contextZza111118, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar111119 = this.zzk;
                                                Context contextZza111119 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar111119.zzc.zzt(contextZza111119, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 2:
                            i4 = zzrgVar.zzc;
                            zzrp zzrpVar4 = zzrgVar.zzh;
                            String str9 = zzrgVar.zzg;
                            StreamingCallback streamingCallback9 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest13 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            zzrpVar3 = zzrpVar4;
                            str3 = str9;
                            streamingCallback3 = streamingCallback9;
                            generateContentRequest3 = generateContentRequest13;
                            if (!((Boolean) objZzs).booleanValue()) {
                                r4 = zzrpVar3;
                                i2 = i4;
                                r0 = str3;
                                r14 = generateContentRequest3;
                                r13 = streamingCallback3;
                                if (r4 == 0) {
                                    zzrgVar.zza = r14;
                                    zzrgVar.zzb = r13;
                                    zzrgVar.zzg = r0;
                                    zzrgVar.zzh = r4;
                                    zzrgVar.zzc = i2;
                                    zzrgVar.zzf = 6;
                                    objZzs = zzs(zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        r9 = r4;
                                        r5 = r0;
                                        r1 = r13;
                                        r15 = r14;
                                        if (!((Boolean) objZzs).booleanValue()) {
                                            zzrt zzrtVar1111110 = this.zzk;
                                            Context contextZza1111110 = zzqu.zza(zza);
                                            zzrgVar.zza = r15;
                                            zzrgVar.zzb = r1;
                                            zzrgVar.zzg = r5;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 7;
                                            objZzs = zzrt.zzd(zzrtVar1111110, contextZza1111110, r9, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r7 = r15;
                                                r2 = r1;
                                                r21 = r5;
                                                r10 = r21;
                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                if (parcelFileDescriptor == null) {
                                                    zzrx zzrxVar9 = this.zzf;
                                                    zzry zzryVar10 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                    zzrgVar.zza = r10;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzf = 8;
                                                    objZze = zzrx.zze(zzrxVar9, r7, zzryVar10, r2, zzrgVar);
                                                    if (objZze == coroutineSingletons) {
                                                        return objZze;
                                                    }
                                                } else {
                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                    r6 = r10;
                                                    i3 = 1;
                                                    r8 = r6;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar1111111 = this.zzk;
                                                    Context contextZza1111111 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar1111111, contextZza1111111, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar1111112 = this.zzk;
                                                        Context contextZza1111112 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar1111112.zzc.zzt(contextZza1111112, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            r0 = r5;
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar1111113 = this.zzk;
                                            Context contextZza1111113 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar1111113, contextZza1111113, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar1111114 = this.zzk;
                                                Context contextZza1111114 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar1111114.zzc.zzt(contextZza1111114, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i2;
                                    r8 = r0;
                                    if (i3 != 0) {
                                        return null;
                                    }
                                    zzrt zzrtVar1111115 = this.zzk;
                                    Context contextZza1111115 = zzqu.zza(zza);
                                    zzrgVar.zza = null;
                                    zzrgVar.zzb = null;
                                    zzrgVar.zzg = null;
                                    zzrgVar.zzh = null;
                                    zzrgVar.zzf = 9;
                                    objZzs = zzrt.zzf(zzrtVar1111115, contextZza1111115, r8, zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        zzrpVar = (zzrp) objZzs;
                                        if (zzrpVar == null) {
                                            return null;
                                        }
                                        zzrt zzrtVar1111116 = this.zzk;
                                        Context contextZza1111116 = zzqu.zza(zza);
                                        zzrgVar.zzf = 10;
                                        objZzs = zzrtVar1111116.zzc.zzt(contextZza1111116, zzrpVar.zza(), zzrgVar);
                                    }
                                }
                                break;
                            } else {
                                zzrt zzrtVar22 = this.zzk;
                                Context contextZza22 = zzqu.zza(zza);
                                zzrgVar.zza = generateContentRequest3;
                                zzrgVar.zzb = streamingCallback3;
                                zzrgVar.zzg = str3;
                                zzrgVar.zzh = zzrpVar3;
                                zzrgVar.zzc = i4;
                                zzrgVar.zzf = 3;
                                objZzs = zzrt.zze(zzrtVar22, contextZza22, str3, zzrgVar);
                                r22 = zzrpVar3;
                                str4 = str3;
                                streamingCallback4 = streamingCallback3;
                                generateContentRequest4 = generateContentRequest3;
                                if (objZzs != coroutineSingletons) {
                                    streamingCallback5 = streamingCallback4;
                                    str5 = str4;
                                    r16 = (ParcelFileDescriptor) objZzs;
                                    if (r16 == 0) {
                                        zzogVar = this.zze;
                                        generateContentRequest4.getClass();
                                        zzg = generateContentRequest4.getZzg();
                                        if (zzg != null) {
                                            throw new IllegalArgumentException("Prompt prefix is not set.");
                                        }
                                        createCachedContextRequest = CreateCachedContextRequestKt.createCachedContextRequest(zzg.getTextString(), zzg);
                                        generateContentRequest5 = generateContentRequest4;
                                        zzryVar = new zzry(str5, r16, null, 4, null);
                                        zzrgVar.zza = generateContentRequest5;
                                        zzrgVar.zzb = streamingCallback5;
                                        zzrgVar.zzg = str5;
                                        zzrgVar.zzh = r22;
                                        zzrgVar.zzc = i4;
                                        zzrgVar.zzf = 4;
                                        if (n.k(new zzof(zzryVar, zzogVar, createCachedContextRequest, null), zzrgVar) != coroutineSingletons) {
                                            r17 = r22;
                                            streamingCallback6 = streamingCallback5;
                                            str6 = str5;
                                            generateContentRequest6 = generateContentRequest5;
                                            zzrt zzrtVar23 = this.zzk;
                                            Context contextZza23 = zzqu.zza(zza);
                                            zzrgVar.zza = generateContentRequest6;
                                            zzrgVar.zzb = streamingCallback6;
                                            zzrgVar.zzg = str6;
                                            zzrgVar.zzh = r17;
                                            zzrgVar.zzc = i4;
                                            zzrgVar.zzf = 5;
                                            objZzs = zzrt.zzf(zzrtVar23, contextZza23, str6, zzrgVar);
                                            r21 = r17;
                                            r22 = str6;
                                            r11 = streamingCallback6;
                                            r12 = generateContentRequest6;
                                        }
                                        break;
                                        r21 = r22;
                                        r11 = r23;
                                        r22 = str5;
                                        r12 = r16;
                                        LogInstrumentation.w("GenerativeModel", "Failed to create cache for prefix: ".concat(String.valueOf((Object) r22)), e);
                                        ?? r27 = r12;
                                        r13 = r11;
                                        r14 = r27;
                                        r0 = r22;
                                        i2 = 1;
                                        r4 = r21;
                                        if (r4 == 0) {
                                            zzrgVar.zza = r14;
                                            zzrgVar.zzb = r13;
                                            zzrgVar.zzg = r0;
                                            zzrgVar.zzh = r4;
                                            zzrgVar.zzc = i2;
                                            zzrgVar.zzf = 6;
                                            objZzs = zzs(zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r9 = r4;
                                                r5 = r0;
                                                r1 = r13;
                                                r15 = r14;
                                                if (!((Boolean) objZzs).booleanValue()) {
                                                    zzrt zzrtVar1111117 = this.zzk;
                                                    Context contextZza1111117 = zzqu.zza(zza);
                                                    zzrgVar.zza = r15;
                                                    zzrgVar.zzb = r1;
                                                    zzrgVar.zzg = r5;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 7;
                                                    objZzs = zzrt.zzd(zzrtVar1111117, contextZza1111117, r9, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        r7 = r15;
                                                        r2 = r1;
                                                        r21 = r5;
                                                        r10 = r21;
                                                        parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                        if (parcelFileDescriptor == null) {
                                                            zzrx zzrxVar10 = this.zzf;
                                                            zzry zzryVar11 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                            zzrgVar.zza = r10;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzf = 8;
                                                            objZze = zzrx.zze(zzrxVar10, r7, zzryVar11, r2, zzrgVar);
                                                            if (objZze == coroutineSingletons) {
                                                                return objZze;
                                                            }
                                                        } else {
                                                            LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                            r6 = r10;
                                                            i3 = 1;
                                                            r8 = r6;
                                                            if (i3 != 0) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar1111118 = this.zzk;
                                                            Context contextZza1111118 = zzqu.zza(zza);
                                                            zzrgVar.zza = null;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 9;
                                                            objZzs = zzrt.zzf(zzrtVar1111118, contextZza1111118, r8, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                zzrpVar = (zzrp) objZzs;
                                                                if (zzrpVar == null) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar1111119 = this.zzk;
                                                                Context contextZza1111119 = zzqu.zza(zza);
                                                                zzrgVar.zzf = 10;
                                                                objZzs = zzrtVar1111119.zzc.zzt(contextZza1111119, zzrpVar.zza(), zzrgVar);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    r0 = r5;
                                                    i3 = i2;
                                                    r8 = r0;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar11111110 = this.zzk;
                                                    Context contextZza11111110 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar11111110, contextZza11111110, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar11111111 = this.zzk;
                                                        Context contextZza11111111 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar11111111.zzc.zzt(contextZza11111111, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar11111112 = this.zzk;
                                            Context contextZza11111112 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar11111112, contextZza11111112, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar11111113 = this.zzk;
                                                Context contextZza11111113 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar11111113.zzc.zzt(contextZza11111113, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    } else {
                                        GenerateContentRequest generateContentRequest14 = generateContentRequest4;
                                        LogInstrumentation.w("GenerativeModel", "Failed to open file descriptor to create cache for prefix: " + str5);
                                        r14 = generateContentRequest14;
                                        r4 = r22;
                                        r0 = str5;
                                        i2 = 1;
                                        r13 = streamingCallback5;
                                        if (r4 == 0) {
                                            zzrgVar.zza = r14;
                                            zzrgVar.zzb = r13;
                                            zzrgVar.zzg = r0;
                                            zzrgVar.zzh = r4;
                                            zzrgVar.zzc = i2;
                                            zzrgVar.zzf = 6;
                                            objZzs = zzs(zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r9 = r4;
                                                r5 = r0;
                                                r1 = r13;
                                                r15 = r14;
                                                if (!((Boolean) objZzs).booleanValue()) {
                                                    zzrt zzrtVar11111114 = this.zzk;
                                                    Context contextZza11111114 = zzqu.zza(zza);
                                                    zzrgVar.zza = r15;
                                                    zzrgVar.zzb = r1;
                                                    zzrgVar.zzg = r5;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 7;
                                                    objZzs = zzrt.zzd(zzrtVar11111114, contextZza11111114, r9, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        r7 = r15;
                                                        r2 = r1;
                                                        r21 = r5;
                                                        r10 = r21;
                                                        parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                        if (parcelFileDescriptor == null) {
                                                            zzrx zzrxVar11 = this.zzf;
                                                            zzry zzryVar12 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                            zzrgVar.zza = r10;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzf = 8;
                                                            objZze = zzrx.zze(zzrxVar11, r7, zzryVar12, r2, zzrgVar);
                                                            if (objZze == coroutineSingletons) {
                                                                return objZze;
                                                            }
                                                        } else {
                                                            LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                            r6 = r10;
                                                            i3 = 1;
                                                            r8 = r6;
                                                            if (i3 != 0) {
                                                                return null;
                                                            }
                                                            zzrt zzrtVar11111115 = this.zzk;
                                                            Context contextZza11111115 = zzqu.zza(zza);
                                                            zzrgVar.zza = null;
                                                            zzrgVar.zzb = null;
                                                            zzrgVar.zzg = null;
                                                            zzrgVar.zzh = null;
                                                            zzrgVar.zzf = 9;
                                                            objZzs = zzrt.zzf(zzrtVar11111115, contextZza11111115, r8, zzrgVar);
                                                            if (objZzs != coroutineSingletons) {
                                                                zzrpVar = (zzrp) objZzs;
                                                                if (zzrpVar == null) {
                                                                    return null;
                                                                }
                                                                zzrt zzrtVar11111116 = this.zzk;
                                                                Context contextZza11111116 = zzqu.zza(zza);
                                                                zzrgVar.zzf = 10;
                                                                objZzs = zzrtVar11111116.zzc.zzt(contextZza11111116, zzrpVar.zza(), zzrgVar);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    r0 = r5;
                                                    i3 = i2;
                                                    r8 = r0;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar11111117 = this.zzk;
                                                    Context contextZza11111117 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar11111117, contextZza11111117, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar11111118 = this.zzk;
                                                        Context contextZza11111118 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar11111118.zzc.zzt(contextZza11111118, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar11111119 = this.zzk;
                                            Context contextZza11111119 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar11111119, contextZza11111119, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar111111110 = this.zzk;
                                                Context contextZza111111110 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar111111110.zzc.zzt(contextZza111111110, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 3:
                            i4 = zzrgVar.zzc;
                            zzrp zzrpVar5 = zzrgVar.zzh;
                            String str10 = zzrgVar.zzg;
                            StreamingCallback streamingCallback10 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest15 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            r22 = zzrpVar5;
                            str4 = str10;
                            streamingCallback4 = streamingCallback10;
                            generateContentRequest4 = generateContentRequest15;
                            streamingCallback5 = streamingCallback4;
                            str5 = str4;
                            r16 = (ParcelFileDescriptor) objZzs;
                            if (r16 == 0) {
                                GenerateContentRequest generateContentRequest16 = generateContentRequest4;
                                LogInstrumentation.w("GenerativeModel", "Failed to open file descriptor to create cache for prefix: " + str5);
                                r14 = generateContentRequest16;
                                r4 = r22;
                                r0 = str5;
                                i2 = 1;
                                r13 = streamingCallback5;
                                if (r4 == 0) {
                                    zzrgVar.zza = r14;
                                    zzrgVar.zzb = r13;
                                    zzrgVar.zzg = r0;
                                    zzrgVar.zzh = r4;
                                    zzrgVar.zzc = i2;
                                    zzrgVar.zzf = 6;
                                    objZzs = zzs(zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        r9 = r4;
                                        r5 = r0;
                                        r1 = r13;
                                        r15 = r14;
                                        if (!((Boolean) objZzs).booleanValue()) {
                                            zzrt zzrtVar111111111 = this.zzk;
                                            Context contextZza111111111 = zzqu.zza(zza);
                                            zzrgVar.zza = r15;
                                            zzrgVar.zzb = r1;
                                            zzrgVar.zzg = r5;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 7;
                                            objZzs = zzrt.zzd(zzrtVar111111111, contextZza111111111, r9, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r7 = r15;
                                                r2 = r1;
                                                r21 = r5;
                                                r10 = r21;
                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                if (parcelFileDescriptor == null) {
                                                    zzrx zzrxVar12 = this.zzf;
                                                    zzry zzryVar13 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                    zzrgVar.zza = r10;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzf = 8;
                                                    objZze = zzrx.zze(zzrxVar12, r7, zzryVar13, r2, zzrgVar);
                                                    if (objZze == coroutineSingletons) {
                                                        return objZze;
                                                    }
                                                } else {
                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                    r6 = r10;
                                                    i3 = 1;
                                                    r8 = r6;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar111111112 = this.zzk;
                                                    Context contextZza111111112 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar111111112, contextZza111111112, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar111111113 = this.zzk;
                                                        Context contextZza111111113 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar111111113.zzc.zzt(contextZza111111113, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            r0 = r5;
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar111111114 = this.zzk;
                                            Context contextZza111111114 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar111111114, contextZza111111114, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar111111115 = this.zzk;
                                                Context contextZza111111115 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar111111115.zzc.zzt(contextZza111111115, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i2;
                                    r8 = r0;
                                    if (i3 != 0) {
                                        return null;
                                    }
                                    zzrt zzrtVar111111116 = this.zzk;
                                    Context contextZza111111116 = zzqu.zza(zza);
                                    zzrgVar.zza = null;
                                    zzrgVar.zzb = null;
                                    zzrgVar.zzg = null;
                                    zzrgVar.zzh = null;
                                    zzrgVar.zzf = 9;
                                    objZzs = zzrt.zzf(zzrtVar111111116, contextZza111111116, r8, zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        zzrpVar = (zzrp) objZzs;
                                        if (zzrpVar == null) {
                                            return null;
                                        }
                                        zzrt zzrtVar111111117 = this.zzk;
                                        Context contextZza111111117 = zzqu.zza(zza);
                                        zzrgVar.zzf = 10;
                                        objZzs = zzrtVar111111117.zzc.zzt(contextZza111111117, zzrpVar.zza(), zzrgVar);
                                    }
                                }
                                break;
                            } else {
                                zzogVar = this.zze;
                                generateContentRequest4.getClass();
                                zzg = generateContentRequest4.getZzg();
                                if (zzg != null) {
                                    throw new IllegalArgumentException("Prompt prefix is not set.");
                                }
                                createCachedContextRequest = CreateCachedContextRequestKt.createCachedContextRequest(zzg.getTextString(), zzg);
                                generateContentRequest5 = generateContentRequest4;
                                zzryVar = new zzry(str5, r16, null, 4, null);
                                zzrgVar.zza = generateContentRequest5;
                                zzrgVar.zzb = streamingCallback5;
                                zzrgVar.zzg = str5;
                                zzrgVar.zzh = r22;
                                zzrgVar.zzc = i4;
                                zzrgVar.zzf = 4;
                                if (n.k(new zzof(zzryVar, zzogVar, createCachedContextRequest, null), zzrgVar) != coroutineSingletons) {
                                    r17 = r22;
                                    streamingCallback6 = streamingCallback5;
                                    str6 = str5;
                                    generateContentRequest6 = generateContentRequest5;
                                    zzrt zzrtVar24 = this.zzk;
                                    Context contextZza24 = zzqu.zza(zza);
                                    zzrgVar.zza = generateContentRequest6;
                                    zzrgVar.zzb = streamingCallback6;
                                    zzrgVar.zzg = str6;
                                    zzrgVar.zzh = r17;
                                    zzrgVar.zzc = i4;
                                    zzrgVar.zzf = 5;
                                    objZzs = zzrt.zzf(zzrtVar24, contextZza24, str6, zzrgVar);
                                    r21 = r17;
                                    r22 = str6;
                                    r11 = streamingCallback6;
                                    r12 = generateContentRequest6;
                                }
                                break;
                                r21 = r22;
                                r11 = r23;
                                r22 = str5;
                                r12 = r16;
                                LogInstrumentation.w("GenerativeModel", "Failed to create cache for prefix: ".concat(String.valueOf((Object) r22)), e);
                                ?? r28 = r12;
                                r13 = r11;
                                r14 = r28;
                                r0 = r22;
                                i2 = 1;
                                r4 = r21;
                                if (r4 == 0) {
                                    zzrgVar.zza = r14;
                                    zzrgVar.zzb = r13;
                                    zzrgVar.zzg = r0;
                                    zzrgVar.zzh = r4;
                                    zzrgVar.zzc = i2;
                                    zzrgVar.zzf = 6;
                                    objZzs = zzs(zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        r9 = r4;
                                        r5 = r0;
                                        r1 = r13;
                                        r15 = r14;
                                        if (!((Boolean) objZzs).booleanValue()) {
                                            zzrt zzrtVar111111118 = this.zzk;
                                            Context contextZza111111118 = zzqu.zza(zza);
                                            zzrgVar.zza = r15;
                                            zzrgVar.zzb = r1;
                                            zzrgVar.zzg = r5;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 7;
                                            objZzs = zzrt.zzd(zzrtVar111111118, contextZza111111118, r9, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                r7 = r15;
                                                r2 = r1;
                                                r21 = r5;
                                                r10 = r21;
                                                parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                                if (parcelFileDescriptor == null) {
                                                    zzrx zzrxVar13 = this.zzf;
                                                    zzry zzryVar14 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                    zzrgVar.zza = r10;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzf = 8;
                                                    objZze = zzrx.zze(zzrxVar13, r7, zzryVar14, r2, zzrgVar);
                                                    if (objZze == coroutineSingletons) {
                                                        return objZze;
                                                    }
                                                } else {
                                                    LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                    r6 = r10;
                                                    i3 = 1;
                                                    r8 = r6;
                                                    if (i3 != 0) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar111111119 = this.zzk;
                                                    Context contextZza111111119 = zzqu.zza(zza);
                                                    zzrgVar.zza = null;
                                                    zzrgVar.zzb = null;
                                                    zzrgVar.zzg = null;
                                                    zzrgVar.zzh = null;
                                                    zzrgVar.zzf = 9;
                                                    objZzs = zzrt.zzf(zzrtVar111111119, contextZza111111119, r8, zzrgVar);
                                                    if (objZzs != coroutineSingletons) {
                                                        zzrpVar = (zzrp) objZzs;
                                                        if (zzrpVar == null) {
                                                            return null;
                                                        }
                                                        zzrt zzrtVar1111111110 = this.zzk;
                                                        Context contextZza1111111110 = zzqu.zza(zza);
                                                        zzrgVar.zzf = 10;
                                                        objZzs = zzrtVar1111111110.zzc.zzt(contextZza1111111110, zzrpVar.zza(), zzrgVar);
                                                    }
                                                }
                                            }
                                        } else {
                                            r0 = r5;
                                            i3 = i2;
                                            r8 = r0;
                                            if (i3 != 0) {
                                                return null;
                                            }
                                            zzrt zzrtVar1111111111 = this.zzk;
                                            Context contextZza1111111111 = zzqu.zza(zza);
                                            zzrgVar.zza = null;
                                            zzrgVar.zzb = null;
                                            zzrgVar.zzg = null;
                                            zzrgVar.zzh = null;
                                            zzrgVar.zzf = 9;
                                            objZzs = zzrt.zzf(zzrtVar1111111111, contextZza1111111111, r8, zzrgVar);
                                            if (objZzs != coroutineSingletons) {
                                                zzrpVar = (zzrp) objZzs;
                                                if (zzrpVar == null) {
                                                    return null;
                                                }
                                                zzrt zzrtVar1111111112 = this.zzk;
                                                Context contextZza1111111112 = zzqu.zza(zza);
                                                zzrgVar.zzf = 10;
                                                objZzs = zzrtVar1111111112.zzc.zzt(contextZza1111111112, zzrpVar.zza(), zzrgVar);
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i2;
                                    r8 = r0;
                                    if (i3 != 0) {
                                        return null;
                                    }
                                    zzrt zzrtVar1111111113 = this.zzk;
                                    Context contextZza1111111113 = zzqu.zza(zza);
                                    zzrgVar.zza = null;
                                    zzrgVar.zzb = null;
                                    zzrgVar.zzg = null;
                                    zzrgVar.zzh = null;
                                    zzrgVar.zzf = 9;
                                    objZzs = zzrt.zzf(zzrtVar1111111113, contextZza1111111113, r8, zzrgVar);
                                    if (objZzs != coroutineSingletons) {
                                        zzrpVar = (zzrp) objZzs;
                                        if (zzrpVar == null) {
                                            return null;
                                        }
                                        zzrt zzrtVar1111111114 = this.zzk;
                                        Context contextZza1111111114 = zzqu.zza(zza);
                                        zzrgVar.zzf = 10;
                                        objZzs = zzrtVar1111111114.zzc.zzt(contextZza1111111114, zzrpVar.zza(), zzrgVar);
                                    }
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 4:
                            i4 = zzrgVar.zzc;
                            zzrp zzrpVar6 = zzrgVar.zzh;
                            String str11 = zzrgVar.zzg;
                            StreamingCallback streamingCallback11 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest17 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            r17 = zzrpVar6;
                            str6 = str11;
                            streamingCallback6 = streamingCallback11;
                            generateContentRequest6 = generateContentRequest17;
                            zzrt zzrtVar25 = this.zzk;
                            Context contextZza25 = zzqu.zza(zza);
                            zzrgVar.zza = generateContentRequest6;
                            zzrgVar.zzb = streamingCallback6;
                            zzrgVar.zzg = str6;
                            zzrgVar.zzh = r17;
                            zzrgVar.zzc = i4;
                            zzrgVar.zzf = 5;
                            objZzs = zzrt.zzf(zzrtVar25, contextZza25, str6, zzrgVar);
                            r21 = r17;
                            r22 = str6;
                            r11 = streamingCallback6;
                            r12 = generateContentRequest6;
                            break;
                        case 5:
                            i4 = zzrgVar.zzc;
                            zzrp zzrpVar7 = zzrgVar.zzh;
                            String str12 = zzrgVar.zzg;
                            StreamingCallback streamingCallback12 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest18 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            r21 = zzrpVar7;
                            r22 = str12;
                            r11 = streamingCallback12;
                            r12 = generateContentRequest18;
                            zzrpVar2 = (zzrp) objZzs;
                            ?? r29 = r22;
                            i2 = i4;
                            r20 = r29;
                            ?? r30 = r12;
                            r18 = r11;
                            r19 = r30;
                            r4 = zzrpVar2;
                            r0 = r20;
                            r14 = r19;
                            r13 = r18;
                            if (r4 == 0) {
                                i3 = i2;
                                r8 = r0;
                                if (i3 != 0) {
                                    return null;
                                }
                                zzrt zzrtVar1111111115 = this.zzk;
                                Context contextZza1111111115 = zzqu.zza(zza);
                                zzrgVar.zza = null;
                                zzrgVar.zzb = null;
                                zzrgVar.zzg = null;
                                zzrgVar.zzh = null;
                                zzrgVar.zzf = 9;
                                objZzs = zzrt.zzf(zzrtVar1111111115, contextZza1111111115, r8, zzrgVar);
                                if (objZzs != coroutineSingletons) {
                                    zzrpVar = (zzrp) objZzs;
                                    if (zzrpVar == null) {
                                        return null;
                                    }
                                    zzrt zzrtVar1111111116 = this.zzk;
                                    Context contextZza1111111116 = zzqu.zza(zza);
                                    zzrgVar.zzf = 10;
                                    objZzs = zzrtVar1111111116.zzc.zzt(contextZza1111111116, zzrpVar.zza(), zzrgVar);
                                }
                                break;
                            } else {
                                zzrgVar.zza = r14;
                                zzrgVar.zzb = r13;
                                zzrgVar.zzg = r0;
                                zzrgVar.zzh = r4;
                                zzrgVar.zzc = i2;
                                zzrgVar.zzf = 6;
                                objZzs = zzs(zzrgVar);
                                if (objZzs != coroutineSingletons) {
                                    r9 = r4;
                                    r5 = r0;
                                    r1 = r13;
                                    r15 = r14;
                                    if (!((Boolean) objZzs).booleanValue()) {
                                        zzrt zzrtVar1111111117 = this.zzk;
                                        Context contextZza1111111117 = zzqu.zza(zza);
                                        zzrgVar.zza = r15;
                                        zzrgVar.zzb = r1;
                                        zzrgVar.zzg = r5;
                                        zzrgVar.zzh = null;
                                        zzrgVar.zzf = 7;
                                        objZzs = zzrt.zzd(zzrtVar1111111117, contextZza1111111117, r9, zzrgVar);
                                        if (objZzs != coroutineSingletons) {
                                            r7 = r15;
                                            r2 = r1;
                                            r21 = r5;
                                            r10 = r21;
                                            parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                            if (parcelFileDescriptor == null) {
                                                zzrx zzrxVar14 = this.zzf;
                                                zzry zzryVar15 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                                zzrgVar.zza = r10;
                                                zzrgVar.zzb = null;
                                                zzrgVar.zzg = null;
                                                zzrgVar.zzf = 8;
                                                objZze = zzrx.zze(zzrxVar14, r7, zzryVar15, r2, zzrgVar);
                                                if (objZze == coroutineSingletons) {
                                                    return objZze;
                                                }
                                            } else {
                                                LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                                r6 = r10;
                                                i3 = 1;
                                                r8 = r6;
                                                if (i3 != 0) {
                                                    return null;
                                                }
                                                zzrt zzrtVar1111111118 = this.zzk;
                                                Context contextZza1111111118 = zzqu.zza(zza);
                                                zzrgVar.zza = null;
                                                zzrgVar.zzb = null;
                                                zzrgVar.zzg = null;
                                                zzrgVar.zzh = null;
                                                zzrgVar.zzf = 9;
                                                objZzs = zzrt.zzf(zzrtVar1111111118, contextZza1111111118, r8, zzrgVar);
                                                if (objZzs != coroutineSingletons) {
                                                    zzrpVar = (zzrp) objZzs;
                                                    if (zzrpVar == null) {
                                                        return null;
                                                    }
                                                    zzrt zzrtVar1111111119 = this.zzk;
                                                    Context contextZza1111111119 = zzqu.zza(zza);
                                                    zzrgVar.zzf = 10;
                                                    objZzs = zzrtVar1111111119.zzc.zzt(contextZza1111111119, zzrpVar.zza(), zzrgVar);
                                                }
                                            }
                                        }
                                    } else {
                                        r0 = r5;
                                        i3 = i2;
                                        r8 = r0;
                                        if (i3 != 0) {
                                            return null;
                                        }
                                        zzrt zzrtVar11111111110 = this.zzk;
                                        Context contextZza11111111110 = zzqu.zza(zza);
                                        zzrgVar.zza = null;
                                        zzrgVar.zzb = null;
                                        zzrgVar.zzg = null;
                                        zzrgVar.zzh = null;
                                        zzrgVar.zzf = 9;
                                        objZzs = zzrt.zzf(zzrtVar11111111110, contextZza11111111110, r8, zzrgVar);
                                        if (objZzs != coroutineSingletons) {
                                            zzrpVar = (zzrp) objZzs;
                                            if (zzrpVar == null) {
                                                return null;
                                            }
                                            zzrt zzrtVar11111111111 = this.zzk;
                                            Context contextZza11111111111 = zzqu.zza(zza);
                                            zzrgVar.zzf = 10;
                                            objZzs = zzrtVar11111111111.zzc.zzt(contextZza11111111111, zzrpVar.zza(), zzrgVar);
                                        }
                                    }
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 6:
                            int i6 = zzrgVar.zzc;
                            zzrp zzrpVar8 = zzrgVar.zzh;
                            String str13 = zzrgVar.zzg;
                            StreamingCallback streamingCallback13 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest19 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            r9 = zzrpVar8;
                            r5 = str13;
                            i2 = i6;
                            r1 = streamingCallback13;
                            r15 = generateContentRequest19;
                            if (!((Boolean) objZzs).booleanValue()) {
                                r0 = r5;
                                i3 = i2;
                                r8 = r0;
                                if (i3 != 0) {
                                    return null;
                                }
                                zzrt zzrtVar11111111112 = this.zzk;
                                Context contextZza11111111112 = zzqu.zza(zza);
                                zzrgVar.zza = null;
                                zzrgVar.zzb = null;
                                zzrgVar.zzg = null;
                                zzrgVar.zzh = null;
                                zzrgVar.zzf = 9;
                                objZzs = zzrt.zzf(zzrtVar11111111112, contextZza11111111112, r8, zzrgVar);
                                if (objZzs != coroutineSingletons) {
                                    zzrpVar = (zzrp) objZzs;
                                    if (zzrpVar == null) {
                                        return null;
                                    }
                                    zzrt zzrtVar11111111113 = this.zzk;
                                    Context contextZza11111111113 = zzqu.zza(zza);
                                    zzrgVar.zzf = 10;
                                    objZzs = zzrtVar11111111113.zzc.zzt(contextZza11111111113, zzrpVar.zza(), zzrgVar);
                                }
                                break;
                            } else {
                                zzrt zzrtVar11111111114 = this.zzk;
                                Context contextZza11111111114 = zzqu.zza(zza);
                                zzrgVar.zza = r15;
                                zzrgVar.zzb = r1;
                                zzrgVar.zzg = r5;
                                zzrgVar.zzh = null;
                                zzrgVar.zzf = 7;
                                objZzs = zzrt.zzd(zzrtVar11111111114, contextZza11111111114, r9, zzrgVar);
                                if (objZzs != coroutineSingletons) {
                                    r7 = r15;
                                    r2 = r1;
                                    r21 = r5;
                                    r10 = r21;
                                    parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                                    if (parcelFileDescriptor == null) {
                                        zzrx zzrxVar15 = this.zzf;
                                        zzry zzryVar16 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                        zzrgVar.zza = r10;
                                        zzrgVar.zzb = null;
                                        zzrgVar.zzg = null;
                                        zzrgVar.zzf = 8;
                                        objZze = zzrx.zze(zzrxVar15, r7, zzryVar16, r2, zzrgVar);
                                        if (objZze == coroutineSingletons) {
                                            return objZze;
                                        }
                                    } else {
                                        LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                        r6 = r10;
                                        i3 = 1;
                                        r8 = r6;
                                        if (i3 != 0) {
                                            return null;
                                        }
                                        zzrt zzrtVar11111111115 = this.zzk;
                                        Context contextZza11111111115 = zzqu.zza(zza);
                                        zzrgVar.zza = null;
                                        zzrgVar.zzb = null;
                                        zzrgVar.zzg = null;
                                        zzrgVar.zzh = null;
                                        zzrgVar.zzf = 9;
                                        objZzs = zzrt.zzf(zzrtVar11111111115, contextZza11111111115, r8, zzrgVar);
                                        if (objZzs != coroutineSingletons) {
                                            zzrpVar = (zzrp) objZzs;
                                            if (zzrpVar == null) {
                                                return null;
                                            }
                                            zzrt zzrtVar11111111116 = this.zzk;
                                            Context contextZza11111111116 = zzqu.zza(zza);
                                            zzrgVar.zzf = 10;
                                            objZzs = zzrtVar11111111116.zzc.zzt(contextZza11111111116, zzrpVar.zza(), zzrgVar);
                                        }
                                    }
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 7:
                            String str14 = zzrgVar.zzg;
                            StreamingCallback streamingCallback14 = (StreamingCallback) zzrgVar.zzb;
                            GenerateContentRequest generateContentRequest20 = (GenerateContentRequest) zzrgVar.zza;
                            l.b(objZzs);
                            r2 = streamingCallback14;
                            r21 = str14;
                            r7 = generateContentRequest20;
                            r10 = r21;
                            parcelFileDescriptor = (ParcelFileDescriptor) objZzs;
                            if (parcelFileDescriptor == null) {
                                LogInstrumentation.w("GenerativeModel", "Failed to open cache for prefix: " + r10);
                                r6 = r10;
                                i3 = 1;
                                r8 = r6;
                                if (i3 != 0) {
                                    return null;
                                }
                                zzrt zzrtVar11111111117 = this.zzk;
                                Context contextZza11111111117 = zzqu.zza(zza);
                                zzrgVar.zza = null;
                                zzrgVar.zzb = null;
                                zzrgVar.zzg = null;
                                zzrgVar.zzh = null;
                                zzrgVar.zzf = 9;
                                objZzs = zzrt.zzf(zzrtVar11111111117, contextZza11111111117, r8, zzrgVar);
                                if (objZzs != coroutineSingletons) {
                                    zzrpVar = (zzrp) objZzs;
                                    if (zzrpVar == null) {
                                        return null;
                                    }
                                    zzrt zzrtVar11111111118 = this.zzk;
                                    Context contextZza11111111118 = zzqu.zza(zza);
                                    zzrgVar.zzf = 10;
                                    objZzs = zzrtVar11111111118.zzc.zzt(contextZza11111111118, zzrpVar.zza(), zzrgVar);
                                }
                                break;
                            } else {
                                zzrx zzrxVar16 = this.zzf;
                                zzry zzryVar17 = new zzry(r10, null, parcelFileDescriptor, 2, null);
                                zzrgVar.zza = r10;
                                zzrgVar.zzb = null;
                                zzrgVar.zzg = null;
                                zzrgVar.zzf = 8;
                                objZze = zzrx.zze(zzrxVar16, r7, zzryVar17, r2, zzrgVar);
                                if (objZze == coroutineSingletons) {
                                    return objZze;
                                }
                            }
                            return coroutineSingletons;
                        case 8:
                            r3 = (String) zzrgVar.zza;
                            try {
                                l.b(objZzs);
                                return objZzs;
                            } catch (GenAiException e6) {
                                e = e6;
                                LogInstrumentation.w("GenerativeModel", "Inference failed with prefix cache, retry without cache.", e);
                                r6 = r3;
                                i3 = 1;
                                r8 = r6;
                                if (i3 != 0) {
                                    return null;
                                }
                                zzrt zzrtVar11111111119 = this.zzk;
                                Context contextZza11111111119 = zzqu.zza(zza);
                                zzrgVar.zza = null;
                                zzrgVar.zzb = null;
                                zzrgVar.zzg = null;
                                zzrgVar.zzh = null;
                                zzrgVar.zzf = 9;
                                objZzs = zzrt.zzf(zzrtVar11111111119, contextZza11111111119, r8, zzrgVar);
                                if (objZzs != coroutineSingletons) {
                                    zzrpVar = (zzrp) objZzs;
                                    if (zzrpVar == null) {
                                        return null;
                                    }
                                    zzrt zzrtVar111111111110 = this.zzk;
                                    Context contextZza111111111110 = zzqu.zza(zza);
                                    zzrgVar.zzf = 10;
                                    objZzs = zzrtVar111111111110.zzc.zzt(contextZza111111111110, zzrpVar.zza(), zzrgVar);
                                    break;
                                }
                                return coroutineSingletons;
                            }
                        case 9:
                            l.b(objZzs);
                            zzrpVar = (zzrp) objZzs;
                            if (zzrpVar == null) {
                                return null;
                            }
                            zzrt zzrtVar111111111111 = this.zzk;
                            Context contextZza111111111111 = zzqu.zza(zza);
                            zzrgVar.zzf = 10;
                            objZzs = zzrtVar111111111111.zzc.zzt(contextZza111111111111, zzrpVar.zza(), zzrgVar);
                            break;
                            break;
                        case 10:
                            l.b(objZzs);
                            ((Boolean) objZzs).getClass();
                            return null;
                        default:
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (GenAiException e7) {
                    e = e7;
                    r21 = r22;
                    r22 = streamingCallback5;
                    r11 = str5;
                    r12 = generateContentRequest4;
                }
            } catch (GenAiException e8) {
                e = e8;
            }
        } catch (GenAiException e9) {
            e = e9;
            r3 = r21;
        }
    }

    private final Object zzw(d dVar) {
        zzog zzogVar = this.zze;
        return this.zzi.zzi(zzogVar) ? new Integer(0) : zzog.zzc(zzogVar, dVar);
    }

    private final Object zzx(d dVar) {
        zzrx zzrxVar = this.zzf;
        return this.zzi.zzi(zzrxVar) ? new Integer(0) : zzrx.zzc(zzrxVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[Catch: GenAiException -> 0x007d, TryCatch #0 {GenAiException -> 0x007d, blocks: (B:14:0x002c, B:18:0x0037, B:32:0x0069, B:34:0x0071, B:19:0x003b, B:30:0x0061, B:20:0x003f, B:25:0x004e, B:27:0x0056, B:23:0x0046), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0069 A[Catch: GenAiException -> 0x007d, PHI: r8
  0x0069: PHI (r8v10 java.lang.Object) = (r8v9 java.lang.Object), (r8v1 java.lang.Object) binds: [B:31:0x0067, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {GenAiException -> 0x007d, blocks: (B:14:0x002c, B:18:0x0037, B:32:0x0069, B:34:0x0071, B:19:0x003b, B:30:0x0061, B:20:0x003f, B:25:0x004e, B:27:0x0056, B:23:0x0046), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: GenAiException -> 0x007d, TRY_LEAVE, TryCatch #0 {GenAiException -> 0x007d, blocks: (B:14:0x002c, B:18:0x0037, B:32:0x0069, B:34:0x0071, B:19:0x003b, B:30:0x0061, B:20:0x003f, B:25:0x004e, B:27:0x0056, B:23:0x0046), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        if (r7.zzG(r0) != r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(d dVar) {
        zzrj zzrjVar;
        if (dVar instanceof zzrj) {
            zzrjVar = (zzrj) dVar;
            int i2 = zzrjVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrjVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzrjVar = new zzrj(this, dVar);
            }
        } else {
            zzrjVar = new zzrj(this, dVar);
        }
        Object objZzw = zzrjVar.zza;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrjVar.zzc;
        try {
            if (i3 == 0) {
                l.b(objZzw);
                zzrjVar.zzc = 1;
                objZzw = zzw(zzrjVar);
                if (objZzw != obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                l.b(objZzw);
            } else {
                if (i3 == 2) {
                    l.b(objZzw);
                    zzrjVar.zzc = 3;
                    objZzw = zzx(zzrjVar);
                    if (objZzw != obj) {
                        if (((Number) objZzw).intValue() != 0) {
                            zzrx zzrxVar = this.zzf;
                            zzrjVar.zzc = 4;
                        }
                    }
                    return obj;
                }
                if (i3 == 3) {
                    l.b(objZzw);
                    if (((Number) objZzw).intValue() != 0) {
                        zzrx zzrxVar2 = this.zzf;
                        zzrjVar.zzc = 4;
                    }
                } else {
                    if (i3 != 4) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(objZzw);
                }
            }
            return Unit.f87273a;
            if (((Number) objZzw).intValue() != 0) {
                zzog zzogVar = this.zze;
                zzrjVar.zzc = 2;
                if (zzogVar.zzG(zzrjVar) != obj) {
                    zzrjVar.zzc = 3;
                    objZzw = zzx(zzrjVar);
                    if (objZzw != obj) {
                        if (((Number) objZzw).intValue() != 0) {
                            zzrx zzrxVar3 = this.zzf;
                            zzrjVar.zzc = 4;
                        }
                        return Unit.f87273a;
                    }
                }
            } else {
                zzrjVar.zzc = 3;
                objZzw = zzx(zzrjVar);
                if (objZzw != obj) {
                    if (((Number) objZzw).intValue() != 0) {
                        zzrx zzrxVar4 = this.zzf;
                        zzrjVar.zzc = 4;
                    }
                    return Unit.f87273a;
                }
            }
            return obj;
        } catch (GenAiException e2) {
            LogInstrumentation.w("GenerativeModel", "Failed to prepare inference engine for prefix caching", e2);
        }
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object checkStatus(@NotNull d<? super Integer> dVar) {
        return zzpx.zzc(this.zzi, dVar);
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object clearImplicitCaches(@NotNull d<? super Unit> dVar) throws Throwable {
        Object objZzb = zzrt.zzb(this.zzk, zzqu.zza(zza), dVar);
        return objZzb == CoroutineSingletons.COROUTINE_SUSPENDED ? objZzb : Unit.f87273a;
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final void close() {
        this.zze.close();
        this.zzf.close();
        this.zzd.close();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object countTokens(@NotNull GenerateContentRequest generateContentRequest, @NotNull d<? super CountTokensResponse> dVar) {
        zzqy zzqyVar;
        GenerateContentRequest generateContentRequest2;
        String str;
        zzqj zzqjVar;
        Object objZzE;
        zzqj zzqjVar2;
        zzqj zzqjVar3;
        if (dVar instanceof zzqy) {
            zzqyVar = (zzqy) dVar;
            int i2 = zzqyVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzqyVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzqyVar = new zzqy(this, dVar);
            }
        } else {
            zzqyVar = new zzqy(this, dVar);
        }
        Object objZzE2 = zzqyVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzqyVar.zzd;
        if (i3 == 0) {
            l.b(objZzE2);
            String zzh = generateContentRequest.getZzh();
            if (zzh == null) {
                zzh = "";
            }
            if (zzh.length() > 0) {
                zzpm zzpmVar = this.zzj;
                Context contextZza = zzqu.zza(zza);
                zzqyVar.zza = generateContentRequest;
                zzqyVar.zze = zzh;
                zzqyVar.zzd = 1;
                Object objZze = zzpm.zze(zzpmVar, contextZza, zzh, zzqyVar);
                if (objZze != coroutineSingletons) {
                    generateContentRequest2 = generateContentRequest;
                    str = zzh;
                    objZzE2 = objZze;
                }
            } else {
                zzru zzruVar = this.zzd;
                zzqjVar = zzqj.zza;
                zzqyVar.zza = zzqjVar;
                zzqyVar.zze = null;
                zzqyVar.zzd = 3;
                objZzE = zzruVar.zzE(generateContentRequest, zzqyVar);
                if (objZzE != coroutineSingletons) {
                    objZzE2 = objZzE;
                    zzqjVar2 = zzqjVar;
                    return zzqjVar2.zza((zzdk) objZzE2);
                }
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                zzqjVar3 = (zzqj) zzqyVar.zza;
                l.b(objZzE2);
                return zzqjVar3.zza((zzdk) objZzE2);
            }
            if (i3 != 3) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zzqjVar2 = (zzqj) zzqyVar.zza;
            l.b(objZzE2);
            return zzqjVar2.zza((zzdk) objZzE2);
        }
        str = zzqyVar.zze;
        generateContentRequest2 = (GenerateContentRequest) zzqyVar.zza;
        l.b(objZzE2);
        final zzpn zzpnVar = (zzpn) objZzE2;
        if (zzpnVar != null) {
            zzru zzruVar2 = this.zzd;
            zzqj zzqjVar4 = zzqj.zza;
            GenerateContentRequest generateContentRequest3 = GenerateContentRequestKt.generateContentRequest(generateContentRequest2.getZzi(), new Function1() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    GenerateContentRequest.Builder builder = (GenerateContentRequest.Builder) obj;
                    zzqu zzquVar = zzrm.zza;
                    builder.getClass();
                    builder.setPromptPrefix(new PromptPrefix(zzpnVar.zzd()));
                    return Unit.f87273a;
                }
            });
            zzqyVar.zza = zzqjVar4;
            zzqyVar.zze = null;
            zzqyVar.zzd = 2;
            objZzE2 = zzruVar2.zzE(generateContentRequest3, zzqyVar);
            if (objZzE2 != coroutineSingletons) {
                zzqjVar3 = zzqjVar4;
                return zzqjVar3.zza((zzdk) objZzE2);
            }
        } else {
            LogInstrumentation.w("GenerativeModel", "Cached context not found for name: ".concat(String.valueOf(str)));
            generateContentRequest = generateContentRequest2;
            zzru zzruVar3 = this.zzd;
            zzqjVar = zzqj.zza;
            zzqyVar.zza = zzqjVar;
            zzqyVar.zze = null;
            zzqyVar.zzd = 3;
            objZzE = zzruVar3.zzE(generateContentRequest, zzqyVar);
            if (objZzE != coroutineSingletons) {
                objZzE2 = objZzE;
                zzqjVar2 = zzqjVar;
                return zzqjVar2.zza((zzdk) objZzE2);
            }
        }
        return coroutineSingletons;
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final g<DownloadStatus> download() {
        zzra zzraVar = new zzra(this.zzi);
        d0 d0Var = this.zzh;
        d0Var.getClass();
        return i.f(new zzqf(d0Var, zzraVar, null));
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final /* synthetic */ Object generateContent(String str, d dVar) {
        return zzt(GenerateContentRequestKt.generateContentRequest(new TextPart(str), new Function1() { // from class: com.google.mlkit.genai.prompt.zzb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((GenerateContentRequest.Builder) obj).getClass();
                return Unit.f87273a;
            }
        }), null, dVar);
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final /* synthetic */ g generateContentStream(String str) {
        str.getClass();
        GenerateContentRequest generateContentRequest = GenerateContentRequestKt.generateContentRequest(new TextPart(str), new Function1() { // from class: com.google.mlkit.genai.prompt.zzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((GenerateContentRequest.Builder) obj).getClass();
                return Unit.f87273a;
            }
        });
        generateContentRequest.getClass();
        return i.f(new zzqh(generateContentRequest, new zzre(this), null));
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object getBaseModelName(@NotNull d<? super String> dVar) {
        return this.zzd.zzC(dVar);
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final Caches getCaches() {
        return (Caches) this.zzl.getF87262a();
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object getTokenLimit(@NotNull d<? super Integer> dVar) {
        return new Integer(4352);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r8 != r1) goto L22;
     */
    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isCachingFeatureAvailable(@NotNull d<? super Boolean> dVar) {
        zzri zzriVar;
        if (dVar instanceof zzri) {
            zzriVar = (zzri) dVar;
            int i2 = zzriVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzriVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzriVar = new zzri(this, dVar);
            }
        } else {
            zzriVar = new zzri(this, dVar);
        }
        Object objZzc = zzriVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzriVar.zzc;
        boolean z = false;
        if (i3 == 0) {
            l.b(objZzc);
            zzrx zzrxVar = this.zzf;
            zzriVar.zzc = 1;
            objZzc = zzrx.zzc(zzrxVar, zzriVar);
            if (objZzc != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            l.b(objZzc);
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objZzc);
        }
        if (((Number) objZzc).intValue() == 3) {
            z = true;
        }
        return Boolean.valueOf(z);
        if (((Number) objZzc).intValue() == 3) {
            zzog zzogVar = this.zze;
            zzriVar.zzc = 2;
            objZzc = zzog.zzc(zzogVar, zzriVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r5.zzG(r0) != r1) goto L21;
     */
    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object warmup(@NotNull d<? super Unit> dVar) {
        zzrk zzrkVar;
        if (dVar instanceof zzrk) {
            zzrkVar = (zzrk) dVar;
            int i2 = zzrkVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrkVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzrkVar = new zzrk(this, dVar);
            }
        } else {
            zzrkVar = new zzrk(this, dVar);
        }
        Object obj = zzrkVar.zza;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrkVar.zzc;
        if (i3 == 0) {
            l.b(obj);
            zzrkVar.zzc = 1;
            if (zzy(zzrkVar) != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            l.b(obj);
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        zzru zzruVar = this.zzd;
        zzrkVar.zzc = 2;
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final com.google.common.util.concurrent.j zza() {
        return v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqr
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzrm.zzn(this.zza, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final com.google.common.util.concurrent.j zzb(@NotNull GenerateContentRequest generateContentRequest) {
        generateContentRequest.getClass();
        return u.x(this.zzh, new zzqz(this, generateContentRequest, null));
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final com.google.common.util.concurrent.j zzc(@NotNull final DownloadCallback downloadCallback) {
        downloadCallback.getClass();
        return v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqm
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzrm.zzo(this.zza, downloadCallback, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final com.google.common.util.concurrent.j zzd() {
        return u.x(this.zzh, new zzrh(this, null));
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final com.google.common.util.concurrent.j zze() {
        return v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqq
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzrm.zzp(this.zza, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final ExecutorService zzf() {
        return this.zzg;
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object generateContent(@NotNull GenerateContentRequest generateContentRequest, @NotNull d<? super GenerateContentResponse> dVar) {
        return zzt(generateContentRequest, null, dVar);
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final /* synthetic */ Object generateContent(String str, StreamingCallback streamingCallback, d dVar) {
        return zzt(GenerateContentRequestKt.generateContentRequest(new TextPart(str), new Function1() { // from class: com.google.mlkit.genai.prompt.zzd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((GenerateContentRequest.Builder) obj).getClass();
                return Unit.f87273a;
            }
        }), streamingCallback, dVar);
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    public final Object generateContent(@NotNull GenerateContentRequest generateContentRequest, @NotNull StreamingCallback streamingCallback, @NotNull d<? super GenerateContentResponse> dVar) {
        return zzt(generateContentRequest, streamingCallback, dVar);
    }

    @Override // com.google.mlkit.genai.prompt.GenerativeModel
    @NotNull
    public final g<GenerateContentResponse> generateContentStream(@NotNull GenerateContentRequest generateContentRequest) {
        generateContentRequest.getClass();
        return i.f(new zzqh(generateContentRequest, new zzre(this), null));
    }
}
