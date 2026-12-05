package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.StreamingCallback;
import defpackage.e;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.u;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzamc extends zzaly {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzamc(ExecutorService executorService, int i2, int i3, @NotNull zzalv zzalvVar) {
        super(executorService, i2, -1, zzalvVar);
        zzalvVar.getClass();
    }

    public static Object zzB(zzamc zzamcVar, DownloadCallback downloadCallback, d dVar) throws Throwable {
        j jVarZzp = zzamcVar.zzp(downloadCallback);
        jVarZzp.getClass();
        Object objL = u.l(jVarZzp, dVar);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzD(zzamc zzamcVar, d dVar) throws Throwable {
        zzama zzamaVar;
        if (dVar instanceof zzama) {
            zzamaVar = (zzama) dVar;
            int i2 = zzamaVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzamaVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzamaVar = new zzama(zzamcVar, dVar);
            }
        } else {
            zzamaVar = new zzama(zzamcVar, dVar);
        }
        Object objL = zzamaVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzamaVar.zzc;
        if (i3 == 0) {
            l.b(objL);
            j jVarZzr = zzamcVar.zzr();
            jVarZzr.getClass();
            zzamaVar.zzc = 1;
            objL = u.l(jVarZzr, zzamaVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objL);
        }
        objL.getClass();
        return objL;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzF(zzamc zzamcVar, Object obj, d dVar) throws Throwable {
        zzamb zzambVar;
        if (dVar instanceof zzamb) {
            zzambVar = (zzamb) dVar;
            int i2 = zzambVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzambVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzambVar = new zzamb(zzamcVar, dVar);
            }
        } else {
            zzambVar = new zzamb(zzamcVar, dVar);
        }
        Object objL = zzambVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzambVar.zzc;
        if (i3 == 0) {
            l.b(objL);
            j jVarZzs = zzamcVar.zzs(obj);
            jVarZzs.getClass();
            zzambVar.zzc = 1;
            objL = u.l(jVarZzs, zzambVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objL);
        }
        objL.getClass();
        return objL;
    }

    public static Object zzH(zzamc zzamcVar, d dVar) throws Throwable {
        j jVarZzt = zzamcVar.zzt();
        jVarZzt.getClass();
        Object objL = u.l(jVarZzt, dVar);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object zzz(zzamc zzamcVar, d dVar) throws Throwable {
        zzalz zzalzVar;
        if (dVar instanceof zzalz) {
            zzalzVar = (zzalz) dVar;
            int i2 = zzalzVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzalzVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzalzVar = new zzalz(zzamcVar, dVar);
            }
        } else {
            zzalzVar = new zzalz(zzamcVar, dVar);
        }
        Object objL = zzalzVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzalzVar.zzc;
        if (i3 == 0) {
            l.b(objL);
            j jVarZzo = zzamcVar.zzo();
            jVarZzo.getClass();
            zzalzVar.zzc = 1;
            objL = u.l(jVarZzo, zzalzVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objL);
        }
        objL.getClass();
        return objL;
    }

    public final Object zzA(@NotNull DownloadCallback downloadCallback, @NotNull d dVar) {
        return zzB(this, downloadCallback, dVar);
    }

    public final Object zzC(@NotNull d dVar) {
        return zzD(this, dVar);
    }

    public final Object zzE(Object obj, @NotNull d dVar) {
        return zzF(this, obj, dVar);
    }

    public final Object zzG(@NotNull d dVar) {
        return zzH(this, dVar);
    }

    public final Object zzI(Object obj, StreamingCallback streamingCallback, @NotNull d dVar) {
        j jVarZzu = zzu(obj, streamingCallback);
        jVarZzu.getClass();
        return u.l(jVarZzu, dVar);
    }

    public Object zzb(@NotNull d dVar) {
        return zzz(this, dVar);
    }
}
