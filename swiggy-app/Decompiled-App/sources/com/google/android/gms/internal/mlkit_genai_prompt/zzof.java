package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.prompt.CachedContext;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzof extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzry zzd;
    final /* synthetic */ zzog zze;
    final /* synthetic */ CreateCachedContextRequest zzf;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzof(zzry zzryVar, zzog zzogVar, CreateCachedContextRequest createCachedContextRequest, d dVar) {
        super(2, dVar);
        this.zzd = zzryVar;
        this.zze = zzogVar;
        this.zzf = createCachedContextRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzof zzofVar = new zzof(this.zzd, this.zze, this.zzf, dVar);
        zzofVar.zzg = obj;
        return zzofVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzof) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 A[Catch: all -> 0x001f, GenAiException -> 0x0022, TRY_LEAVE, TryCatch #3 {GenAiException -> 0x0022, blocks: (B:6:0x001a, B:30:0x00a5, B:32:0x00b0, B:37:0x00db, B:38:0x00ec), top: B:58:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00db A[Catch: all -> 0x001f, GenAiException -> 0x0022, TRY_ENTER, TryCatch #3 {GenAiException -> 0x0022, blocks: (B:6:0x001a, B:30:0x00a5, B:32:0x00b0, B:37:0x00db, B:38:0x00ec), top: B:58:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00db, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        zzog zzogVar;
        CreateCachedContextRequest createCachedContextRequest;
        zznh zznhVarZza;
        zznh zznhVar;
        i0 i0Var;
        String str;
        String str2;
        CreateCachedContextRequest createCachedContextRequest2;
        zzog zzogVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj2 = this.zzc;
        try {
            if (obj2 != 0) {
                if (obj2 == 1) {
                    i0 i0Var2 = (i0) this.zzb;
                    zznh zznhVar2 = (zznh) this.zza;
                    str = (String) this.zzg;
                    try {
                        try {
                            l.b(obj);
                            i0Var = i0Var2;
                            zznhVarZza = zznhVar2;
                            try {
                                ((Boolean) obj).getClass();
                                this.zzg = str;
                                this.zza = zznhVarZza;
                                this.zzb = null;
                                this.zzc = 2;
                                obj = i0Var.s(this);
                                if (obj != coroutineSingletons) {
                                    str2 = str;
                                }
                                return coroutineSingletons;
                            } catch (GenAiException e2) {
                                e = e2;
                                zznhVar = zznhVarZza;
                                zznhVar.zzl(e);
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            obj2 = str;
                            zzogVar = this.zze;
                            createCachedContextRequest = this.zzf;
                            zzogVar.zzb.remove(createCachedContextRequest);
                            if (((zznh) zzogVar.zza.remove(createCachedContextRequest)) == null) {
                                LogInstrumentation.w("CacheCreationProcessor", "Future not found in map for request with prefix: ".concat(String.valueOf(obj2)));
                            }
                            throw th;
                        }
                    } catch (GenAiException e3) {
                        e = e3;
                        zznhVar = zznhVar2;
                        zznhVar.zzl(e);
                        throw e;
                    }
                }
                zznhVar = (zznh) this.zza;
                str2 = (String) this.zzg;
                try {
                    l.b(obj);
                } catch (GenAiException e4) {
                    e = e4;
                }
                obj.getClass();
                if (((Boolean) obj).booleanValue()) {
                    throw new GenAiException("Cache creation failed for prefix: " + str2, null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
                }
                createCachedContextRequest2 = this.zzf;
                CachedContext cachedContextZza = CachedContext.Companion.zza(createCachedContextRequest2.getZza());
                zzogVar2 = this.zze;
                zzogVar2.zzb.remove(createCachedContextRequest2);
                if (((zznh) zzogVar2.zza.remove(createCachedContextRequest2)) == null) {
                    LogInstrumentation.w("CacheCreationProcessor", "Future not found in map for request with prefix: ".concat(String.valueOf(str2)));
                }
                return cachedContextZza;
            }
            l.b(obj);
            d0 d0Var = (d0) this.zzg;
            zzry zzryVar = this.zzd;
            zzog zzogVar3 = this.zze;
            String strZzc = zzryVar.zzc();
            ConcurrentHashMap concurrentHashMap = zzogVar3.zzb;
            CreateCachedContextRequest createCachedContextRequest3 = this.zzf;
            concurrentHashMap.put(createCachedContextRequest3, zzryVar);
            zznhVarZza = zznh.zza();
            zznhVarZza.getClass();
            if (zzogVar3.zza.putIfAbsent(createCachedContextRequest3, zznhVarZza) != null) {
                throw new GenAiException("Cache creation already in progress for prefix: ".concat(String.valueOf(strZzc)), null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
            }
            j0 j0VarE = n.e(d0Var, null, null, new zzod(zznhVarZza, null), 3);
            j0VarE.E(new zzoe(zznhVarZza));
            try {
                this.zzg = strZzc;
                this.zza = zznhVarZza;
                this.zzb = j0VarE;
                this.zzc = 1;
                Object objZzI = zzogVar3.zzI(createCachedContextRequest3, null, this);
                if (objZzI != coroutineSingletons) {
                    i0Var = j0VarE;
                    obj = objZzI;
                    str = strZzc;
                    ((Boolean) obj).getClass();
                    this.zzg = str;
                    this.zza = zznhVarZza;
                    this.zzb = null;
                    this.zzc = 2;
                    obj = i0Var.s(this);
                    if (obj != coroutineSingletons) {
                        str2 = str;
                        obj.getClass();
                        if (((Boolean) obj).booleanValue()) {
                            throw new GenAiException("Cache creation failed for prefix: " + str2, null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
                        }
                        createCachedContextRequest2 = this.zzf;
                        CachedContext cachedContextZza2 = CachedContext.Companion.zza(createCachedContextRequest2.getZza());
                        zzogVar2 = this.zze;
                        zzogVar2.zzb.remove(createCachedContextRequest2);
                        if (((zznh) zzogVar2.zza.remove(createCachedContextRequest2)) == null) {
                            LogInstrumentation.w("CacheCreationProcessor", "Future not found in map for request with prefix: ".concat(String.valueOf(str2)));
                        }
                        return cachedContextZza2;
                    }
                }
                return coroutineSingletons;
            } catch (GenAiException e5) {
                e = e5;
                zznhVar = zznhVarZza;
            } catch (Throwable th2) {
                th = th2;
                obj2 = strZzc;
                zzogVar = this.zze;
                createCachedContextRequest = this.zzf;
                zzogVar.zzb.remove(createCachedContextRequest);
                if (((zznh) zzogVar.zza.remove(createCachedContextRequest)) == null) {
                    LogInstrumentation.w("CacheCreationProcessor", "Future not found in map for request with prefix: ".concat(String.valueOf(obj2)));
                }
                throw th;
            }
            zznhVar.zzl(e);
            throw e;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
