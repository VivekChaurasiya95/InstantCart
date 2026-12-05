package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzrt {

    @NotNull
    public static final zzro zza = new zzro(null);
    private static volatile zzrt zzb;

    @NotNull
    private final zzpb zzc;

    @NotNull
    private final zzpk zzd;

    public /* synthetic */ zzrt(zzpb zzpbVar, int i2, zzpk zzpkVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        zzpk zzpkVar2 = zzpk.zza;
        this.zzc = zzpbVar;
        this.zzd = zzpkVar2;
    }

    public static Object zzb(zzrt zzrtVar, Context context, d dVar) throws Throwable {
        Object objZzj = zzpb.zzj(zzrtVar.zzc, context, dVar);
        return objZzj == CoroutineSingletons.COROUTINE_SUSPENDED ? objZzj : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzd(zzrt zzrtVar, Context context, zzrp zzrpVar, d dVar) throws Throwable {
        zzrr zzrrVar;
        String strZza;
        zzrt zzrtVar2;
        zzrp zzrpVar2;
        Context context2;
        String str;
        ParcelFileDescriptor parcelFileDescriptor;
        zzrp zzrpVar3;
        zzpb zzpbVar;
        if (dVar instanceof zzrr) {
            zzrrVar = (zzrr) dVar;
            int i2 = zzrrVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzrrVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzrrVar = new zzrr(zzrtVar, dVar);
            }
        } else {
            zzrrVar = new zzrr(zzrtVar, dVar);
        }
        Object objZzn = zzrrVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzrrVar.zze;
        if (i3 == 0) {
            l.b(objZzn);
            strZza = zzrpVar.zza();
            zzpb zzpbVar2 = zzrtVar.zzc;
            zzrrVar.zza = zzrtVar;
            zzrrVar.zzb = context;
            zzrrVar.zzf = strZza;
            zzrrVar.zze = 1;
            objZzn = zzpb.zzn(zzpbVar2, context, strZza, zzrrVar);
            if (objZzn != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            String str2 = zzrrVar.zzf;
            context = (Context) zzrrVar.zzb;
            zzrt zzrtVar3 = (zzrt) zzrrVar.zza;
            l.b(objZzn);
            strZza = str2;
            zzrtVar = zzrtVar3;
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) zzrrVar.zza;
                l.b(objZzn);
                return parcelFileDescriptor2;
            }
            zzrpVar2 = zzrrVar.zzg;
            str = zzrrVar.zzf;
            context2 = (Context) zzrrVar.zzb;
            zzrtVar2 = (zzrt) zzrrVar.zza;
            l.b(objZzn);
        }
        parcelFileDescriptor = (ParcelFileDescriptor) objZzn;
        if (parcelFileDescriptor != null) {
            zzpk zzpkVar = zzrtVar2.zzd;
            zzrpVar3 = new zzrp(str, zzrpVar2.zzb(), System.currentTimeMillis());
            zzpbVar = zzrtVar2.zzc;
            zzrrVar.zza = parcelFileDescriptor;
            zzrrVar.zzb = null;
            zzrrVar.zzf = null;
            zzrrVar.zzg = null;
            zzrrVar.zze = 3;
            if (zzpb.zzp(zzpbVar, context2, zzrpVar3, zzrrVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return parcelFileDescriptor;
        zzrp zzrpVar4 = (zzrp) objZzn;
        if (zzrpVar4 == null) {
            return null;
        }
        zzpb zzpbVar3 = zzrtVar.zzc;
        zzrrVar.zza = zzrtVar;
        zzrrVar.zzb = context;
        zzrrVar.zzf = strZza;
        zzrrVar.zzg = zzrpVar4;
        zzrrVar.zze = 2;
        Object objD = n.D(zzpbVar3.zzh.getCoroutineContext(), new zzop(zzrpVar4, zzpbVar3, context, null), zzrrVar);
        if (objD != coroutineSingletons) {
            zzrtVar2 = zzrtVar;
            zzrpVar2 = zzrpVar4;
            objZzn = objD;
            String str3 = strZza;
            context2 = context;
            str = str3;
            parcelFileDescriptor = (ParcelFileDescriptor) objZzn;
            if (parcelFileDescriptor != null) {
                zzpk zzpkVar2 = zzrtVar2.zzd;
                zzrpVar3 = new zzrp(str, zzrpVar2.zzb(), System.currentTimeMillis());
                zzpbVar = zzrtVar2.zzc;
                zzrrVar.zza = parcelFileDescriptor;
                zzrrVar.zzb = null;
                zzrrVar.zzf = null;
                zzrrVar.zzg = null;
                zzrrVar.zze = 3;
                if (zzpb.zzp(zzpbVar, context2, zzrpVar3, zzrrVar) == coroutineSingletons) {
                }
            }
            return parcelFileDescriptor;
        }
        return coroutineSingletons;
    }

    public static /* synthetic */ Object zze(final zzrt zzrtVar, Context context, String str, d dVar) {
        if (str.length() == 0) {
            return null;
        }
        zzrp zzrpVar = new zzrp(str, zzpc.zza(), System.currentTimeMillis());
        zzpb zzpbVar = zzrtVar.zzc;
        return n.D(zzpbVar.zzh.getCoroutineContext(), new zzor(zzrpVar, zzpbVar, context, new Function1() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzrn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zzrt.zzg(this.zza, (Map) obj);
            }
        }, null), dVar);
    }

    public static /* synthetic */ Object zzf(zzrt zzrtVar, Context context, String str, d dVar) {
        if (str.length() == 0) {
            return null;
        }
        return zzpb.zzn(zzrtVar.zzc, context, str, dVar);
    }

    public static final Collection zzg(zzrt zzrtVar, Map map) {
        map.getClass();
        if (map.size() <= 10) {
            return EmptyList.f87280a;
        }
        List listW0 = CollectionsKt.w0(CollectionsKt.s0(new zzrs(), map.values()), map.size() - 10);
        Iterator it = listW0.iterator();
        while (it.hasNext()) {
            LogInstrumentation.i("ImplicitCacheManager", "Cache limit reached. Remove least recent used cache with name ".concat(String.valueOf(((zzrp) it.next()).zza())));
        }
        return listW0;
    }
}
