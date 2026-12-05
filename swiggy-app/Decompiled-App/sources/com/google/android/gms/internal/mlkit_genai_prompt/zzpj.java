package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.prompt.CachedContext;
import com.google.mlkit.genai.prompt.Caches;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import defpackage.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpj implements Caches {

    @NotNull
    private final Context zza;

    @NotNull
    private final zzog zzb;

    @NotNull
    private final zzpm zzc;

    public zzpj(@NotNull Context context, @NotNull zzog zzogVar, @NotNull zzpm zzpmVar) {
        context.getClass();
        zzogVar.getClass();
        zzpmVar.getClass();
        this.zza = context;
        this.zzb = zzogVar;
        this.zzc = zzpmVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.mlkit.genai.prompt.Caches
    public final Object create(@NotNull CreateCachedContextRequest createCachedContextRequest, @NotNull d<? super CachedContext> dVar) throws Throwable {
        zzpf zzpfVar;
        String zza;
        String str;
        if (dVar instanceof zzpf) {
            zzpfVar = (zzpf) dVar;
            int i2 = zzpfVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzpfVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzpfVar = new zzpf(this, dVar);
            }
        } else {
            zzpfVar = new zzpf(this, dVar);
        }
        Object obj = zzpfVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzpfVar.zzc;
        if (i3 == 0) {
            l.b(obj);
            zza = createCachedContextRequest.getZza();
            String textString = createCachedContextRequest.getZzb().getTextString();
            zzpm zzpmVar = this.zzc;
            Context context = this.zza;
            zzpfVar.zzd = createCachedContextRequest;
            zzpfVar.zze = zza;
            zzpfVar.zzf = textString;
            zzpfVar.zzc = 1;
            Object objZzd = zzpm.zzd(zzpmVar, context, zza, textString, zzpfVar);
            if (objZzd != coroutineSingletons) {
                str = textString;
                obj = objZzd;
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
        String str2 = zzpfVar.zzf;
        zza = zzpfVar.zze;
        CreateCachedContextRequest createCachedContextRequest2 = zzpfVar.zzd;
        l.b(obj);
        str = str2;
        createCachedContextRequest = createCachedContextRequest2;
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        if (parcelFileDescriptor == null) {
            throw new GenAiException("Failed to open file descriptor to create cache for name: ".concat(String.valueOf(zza)), null, GenAiException.ErrorCode.CACHE_PROCESSING_ERROR);
        }
        zzog zzogVar = this.zzb;
        zzry zzryVar = new zzry(str, parcelFileDescriptor, null, 4, null);
        zzpfVar.zzd = null;
        zzpfVar.zze = null;
        zzpfVar.zzf = null;
        zzpfVar.zzc = 2;
        Object objK = n.k(new zzof(zzryVar, zzogVar, createCachedContextRequest, null), zzpfVar);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.mlkit.genai.prompt.Caches
    public final Object delete(@NotNull String str, @NotNull d<? super Boolean> dVar) throws Throwable {
        zzpg zzpgVar;
        if (dVar instanceof zzpg) {
            zzpgVar = (zzpg) dVar;
            int i2 = zzpgVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzpgVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzpgVar = new zzpg(this, dVar);
            }
        } else {
            zzpgVar = new zzpg(this, dVar);
        }
        Object objZze = zzpgVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzpgVar.zzc;
        if (i3 == 0) {
            l.b(objZze);
            zzpm zzpmVar = this.zzc;
            Context context = this.zza;
            zzpgVar.zzc = 1;
            objZze = zzpm.zze(zzpmVar, context, str, zzpgVar);
            if (objZze != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(objZze);
                return objZze;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(objZze);
        zzpn zzpnVar = (zzpn) objZze;
        if (zzpnVar == null) {
            return Boolean.FALSE;
        }
        zzpm zzpmVar2 = this.zzc;
        Context context2 = this.zza;
        zzpgVar.zzc = 2;
        Object objZzb = zzpm.zzb(zzpmVar2, context2, zzpnVar, zzpgVar);
        return objZzb == coroutineSingletons ? coroutineSingletons : objZzb;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.mlkit.genai.prompt.Caches
    public final Object get(@NotNull String str, @NotNull d<? super CachedContext> dVar) {
        zzph zzphVar;
        if (dVar instanceof zzph) {
            zzphVar = (zzph) dVar;
            int i2 = zzphVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzphVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzphVar = new zzph(this, dVar);
            }
        } else {
            zzphVar = new zzph(this, dVar);
        }
        Object objZze = zzphVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzphVar.zzc;
        if (i3 == 0) {
            l.b(objZze);
            zzpm zzpmVar = this.zzc;
            Context context = this.zza;
            zzphVar.zzc = 1;
            objZze = zzpm.zze(zzpmVar, context, str, zzphVar);
            if (objZze == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objZze);
        }
        zzpn zzpnVar = (zzpn) objZze;
        if (zzpnVar != null) {
            return CachedContext.Companion.zza(zzpnVar.zza());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.mlkit.genai.prompt.Caches
    public final Object list(@NotNull d<? super List<CachedContext>> dVar) {
        zzpi zzpiVar;
        if (dVar instanceof zzpi) {
            zzpiVar = (zzpi) dVar;
            int i2 = zzpiVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzpiVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzpiVar = new zzpi(this, dVar);
            }
        } else {
            zzpiVar = new zzpi(this, dVar);
        }
        Object objZzf = zzpiVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzpiVar.zzc;
        if (i3 == 0) {
            l.b(objZzf);
            zzpm zzpmVar = this.zzc;
            Context context = this.zza;
            zzpiVar.zzc = 1;
            objZzf = zzpm.zzf(zzpmVar, context, zzpiVar);
            if (objZzf == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objZzf);
        }
        Collection collectionValues = ((Map) objZzf).values();
        ArrayList arrayList = new ArrayList(b0.q(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(CachedContext.Companion.zza(((zzpn) it.next()).zza()));
        }
        return arrayList;
    }
}
