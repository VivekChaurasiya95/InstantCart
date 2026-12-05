package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.sync.d;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzpb {

    @NotNull
    private final ExecutorService zza;

    @NotNull
    private final String zzb;

    @NotNull
    private final zzpe zzc;

    @NotNull
    private final kotlinx.coroutines.sync.a zzd;

    @NotNull
    private final Map zze;

    @NotNull
    private final kotlinx.coroutines.sync.a zzf;
    private g1 zzg;

    @NotNull
    private final d0 zzh;

    public zzpb(@NotNull ExecutorService executorService, @NotNull String str, @NotNull zzpe zzpeVar) {
        executorService.getClass();
        str.getClass();
        zzpeVar.getClass();
        this.zza = executorService;
        this.zzb = str;
        this.zzc = zzpeVar;
        this.zzd = d.a();
        this.zze = new LinkedHashMap();
        this.zzf = d.a();
        this.zzh = n.a(new a1(executorService));
    }

    public static final /* synthetic */ File zzb(zzpb zzpbVar, Context context) {
        return new File(zzpbVar.zzs(context), FirebaseAnalytics.Param.INDEX);
    }

    public static Object zzj(zzpb zzpbVar, Context context, kotlin.coroutines.d dVar) throws Throwable {
        Object objD = n.D(zzpbVar.zzh.getCoroutineContext(), new zzoi(zzpbVar, context, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static /* synthetic */ Object zzn(zzpb zzpbVar, Context context, String str, kotlin.coroutines.d dVar) {
        if (str.length() == 0) {
            return null;
        }
        return zzpbVar.zzw(context, new zzos(str, null), dVar);
    }

    public static Object zzp(zzpb zzpbVar, Context context, zzpd zzpdVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objZzx = zzpbVar.zzx(context, new zzow(zzpdVar.zza(), zzpdVar, zzpbVar, context, null), dVar);
        return objZzx == CoroutineSingletons.COROUTINE_SUSPENDED ? objZzx : Unit.f87273a;
    }

    public static final /* synthetic */ Map zzq(zzpb zzpbVar, JSONArray jSONArray) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            zzpe zzpeVar = zzpbVar.zzc;
            jSONObject.getClass();
            zzpd zzpdVarZza = zzpeVar.zza(jSONObject);
            if (linkedHashMap.containsKey(zzpdVarZza.zza())) {
                androidx.compose.ui.unit.a.v("Duplicate cache name: ", zzpdVarZza.zza(), ". Overwriting.", "CacheFileManager");
            }
            linkedHashMap.put(zzpdVarZza.zza(), zzpdVarZza);
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ boolean zzr(zzpb zzpbVar, Context context, zzpd zzpdVar) {
        File file = new File(zzpbVar.zzs(context), zzpdVar.zzb());
        if (file.exists()) {
            try {
                if (file.delete()) {
                    return true;
                }
                LogInstrumentation.w("CacheFileManager", "Failed to delete cache file: " + zzpdVar.zzb() + CLConstants.DOT_SALT_DELIMETER);
                return false;
            } catch (SecurityException e2) {
                LogInstrumentation.e("CacheFileManager", "Failed to delete cache file: ".concat(String.valueOf(zzpdVar.zzb())), e2);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File zzs(Context context) {
        File file = new File(context.getApplicationContext().getFilesDir(), this.zzb);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzt(Context context, String str, kotlin.coroutines.d dVar) throws Throwable {
        return n.D(this.zzh.getCoroutineContext(), new zzok(this, context, str, null), dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r6.M(r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(Context context, kotlin.coroutines.d dVar) {
        zzol zzolVar;
        kotlinx.coroutines.sync.a aVar;
        if (dVar instanceof zzol) {
            zzolVar = (zzol) dVar;
            int i2 = zzolVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzolVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzolVar = new zzol(this, dVar);
            }
        } else {
            zzolVar = new zzol(this, dVar);
        }
        Object obj = zzolVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzolVar.zze;
        try {
            if (i3 == 0) {
                l.b(obj);
                aVar = this.zzf;
                zzolVar.zza = context;
                zzolVar.zzb = aVar;
                zzolVar.zze = 1;
                if (aVar.a(zzolVar) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) zzolVar.zzb;
                Context context2 = (Context) zzolVar.zza;
                l.b(obj);
                aVar = aVar2;
                context = context2;
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
            if (this.zzg == null) {
                this.zzg = n.w(this.zzh, null, null, new zzom(this, context, null), 3);
            }
            aVar.e(null);
            g1 g1Var = this.zzg;
            if (g1Var == null) {
                return Unit.f87273a;
            }
            zzolVar.zza = null;
            zzolVar.zzb = null;
            zzolVar.zze = 2;
        } catch (Throwable th) {
            aVar.e(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (zzy(r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(Context context, kotlin.coroutines.d dVar) throws Throwable {
        zzon zzonVar;
        if (dVar instanceof zzon) {
            zzonVar = (zzon) dVar;
            int i2 = zzonVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzonVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzonVar = new zzon(this, dVar);
            }
        } else {
            zzonVar = new zzon(this, dVar);
        }
        Object objD = zzonVar.zza;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzonVar.zzc;
        if (i3 == 0) {
            l.b(objD);
            zzonVar.zzc = 1;
            objD = n.D(this.zzh.getCoroutineContext(), new zzou(this, context, null), zzonVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            l.b(objD);
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        return Unit.f87273a;
        Function2 zzooVar = new zzoo((Map) objD, null);
        zzonVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzw(Context context, Function2 function2, kotlin.coroutines.d dVar) {
        zzov zzovVar;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        if (dVar instanceof zzov) {
            zzovVar = (zzov) dVar;
            int i2 = zzovVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzovVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzovVar = new zzov(this, dVar);
            }
        } else {
            zzovVar = new zzov(this, dVar);
        }
        Object objInvoke = zzovVar.zzc;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzovVar.zze;
        if (i3 == 0) {
            l.b(objInvoke);
            zzovVar.zza = function2;
            zzovVar.zze = 1;
            if (zzu(context, zzovVar) != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = (kotlinx.coroutines.sync.a) zzovVar.zza;
                try {
                    l.b(objInvoke);
                    aVar2.e(null);
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            aVar = (kotlinx.coroutines.sync.a) zzovVar.zzb;
            function2 = (Function2) zzovVar.zza;
            l.b(objInvoke);
            try {
                Map map = this.zze;
                zzovVar.zza = aVar;
                zzovVar.zzb = null;
                zzovVar.zze = 3;
                objInvoke = function2.invoke(map, zzovVar);
                if (objInvoke != obj) {
                    aVar2 = aVar;
                    aVar2.e(null);
                    return objInvoke;
                }
                return obj;
            } catch (Throwable th3) {
                kotlinx.coroutines.sync.a aVar3 = aVar;
                th = th3;
                aVar2 = aVar3;
                aVar2.e(null);
                throw th;
            }
        }
        function2 = (Function2) zzovVar.zza;
        l.b(objInvoke);
        aVar = this.zzd;
        zzovVar.zza = function2;
        zzovVar.zzb = aVar;
        zzovVar.zze = 2;
        if (aVar.a(zzovVar) != obj) {
            Map map2 = this.zze;
            zzovVar.zza = aVar;
            zzovVar.zzb = null;
            zzovVar.zze = 3;
            objInvoke = function2.invoke(map2, zzovVar);
            if (objInvoke != obj) {
                aVar2 = aVar;
                aVar2.e(null);
                return objInvoke;
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzx(Context context, Function2 function2, kotlin.coroutines.d dVar) throws Throwable {
        zzox zzoxVar;
        if (dVar instanceof zzox) {
            zzoxVar = (zzox) dVar;
            int i2 = zzoxVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzoxVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzoxVar = new zzox(this, dVar);
            }
        } else {
            zzoxVar = new zzox(this, dVar);
        }
        Object obj = zzoxVar.zzc;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzoxVar.zze;
        if (i3 == 0) {
            l.b(obj);
            zzoxVar.zza = context;
            zzoxVar.zzb = function2;
            zzoxVar.zze = 1;
            if (zzu(context, zzoxVar) != obj2) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function2 = (Function2) zzoxVar.zzb;
        context = (Context) zzoxVar.zza;
        l.b(obj);
        Function2 zzoyVar = new zzoy(function2, this, context, null);
        zzoxVar.zza = null;
        zzoxVar.zzb = null;
        zzoxVar.zze = 2;
        Object objZzy = zzy(zzoyVar, zzoxVar);
        return objZzy == obj2 ? obj2 : objZzy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzy(Function2 function2, kotlin.coroutines.d dVar) throws Throwable {
        zzoz zzozVar;
        Function2 function3;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        if (dVar instanceof zzoz) {
            zzozVar = (zzoz) dVar;
            int i2 = zzozVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzozVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzozVar = new zzoz(this, dVar);
            }
        } else {
            zzozVar = new zzoz(this, dVar);
        }
        Object objInvoke = zzozVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzozVar.zze;
        try {
            if (i3 == 0) {
                l.b(objInvoke);
                kotlinx.coroutines.sync.a aVar3 = this.zzd;
                zzozVar.zza = function2;
                zzozVar.zzb = aVar3;
                zzozVar.zze = 1;
                if (aVar3.a(zzozVar) != coroutineSingletons) {
                    function3 = function2;
                    aVar = aVar3;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = (kotlinx.coroutines.sync.a) zzozVar.zza;
                try {
                    l.b(objInvoke);
                    aVar2.e(null);
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            aVar = (kotlinx.coroutines.sync.a) zzozVar.zzb;
            function3 = (Function2) zzozVar.zza;
            l.b(objInvoke);
            Map map = this.zze;
            zzozVar.zza = aVar;
            zzozVar.zzb = null;
            zzozVar.zze = 2;
            objInvoke = function3.invoke(map, zzozVar);
            if (objInvoke != coroutineSingletons) {
                aVar2 = aVar;
                aVar2.e(null);
                return objInvoke;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar4 = aVar;
            th = th3;
            aVar2 = aVar4;
            aVar2.e(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzz(Context context, Map map, kotlin.coroutines.d dVar) throws Throwable {
        Object objD = n.D(this.zzh.getCoroutineContext(), new zzpa(this, context, map, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
