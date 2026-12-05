package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.android.gms.internal.mlkit_genai_prompt.zzaok;
import com.google.android.gms.internal.mlkit_genai_prompt.zzaoo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzaoo<MessageType extends zzaoo<MessageType, BuilderType>, BuilderType extends zzaok<MessageType, BuilderType>> extends zzanb<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzaqj zzc = zzaqj.zza();

    private static zzaoo zza(zzaoo zzaooVar, byte[] bArr, int i2, int i3, zzaob zzaobVar) throws zzaou {
        if (i3 == 0) {
            return zzaooVar;
        }
        zzaoo zzaooVarZzl = zzaooVar.zzl();
        try {
            zzapx zzapxVarZzb = zzapu.zza().zzb(zzaooVarZzl.getClass());
            zzapxVarZzb.zzg(zzaooVarZzl, bArr, 0, i3, new zzane(zzaobVar));
            zzapxVarZzb.zze(zzaooVarZzl);
            return zzaooVarZzl;
        } catch (zzaou e2) {
            throw e2;
        } catch (zzaqh e3) {
            throw e3.zza();
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzaou) {
                throw ((zzaou) e4.getCause());
            }
            throw new zzaou(e4);
        } catch (IndexOutOfBoundsException unused) {
            d.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzc(zzaoo zzaooVar, boolean z) {
        byte bByteValue = ((Byte) zzaooVar.zzb(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzi = zzapu.zza().zzb(zzaooVar.getClass()).zzi(zzaooVar);
        if (z) {
            zzaooVar.zzb(2, true != zZzi ? null : zzaooVar, null);
        }
        return zZzi;
    }

    public static zzaoo zzk(Class cls) {
        Map map = zzb;
        zzaoo zzaooVar = (zzaoo) map.get(cls);
        if (zzaooVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzaooVar = (zzaoo) map.get(cls);
            } catch (ClassNotFoundException e2) {
                kotlinx.io.a.l("Class initialization cannot fail.", e2);
                return null;
            }
        }
        if (zzaooVar != null) {
            return zzaooVar;
        }
        zzaoo zzaooVar2 = (zzaoo) ((zzaoo) zzaqp.zze(cls)).zzb(6, null, null);
        if (zzaooVar2 != null) {
            map.put(cls, zzaooVar2);
            return zzaooVar2;
        }
        kotlinx.io.a.z();
        return null;
    }

    public static zzaoo zzm(zzaoo zzaooVar, byte[] bArr, zzaob zzaobVar) throws zzaou {
        zzaoo zzaooVarZza = zza(zzaooVar, bArr, 0, bArr.length, zzaobVar);
        if (zzaooVarZza == null || zzc(zzaooVarZza, true)) {
            return zzaooVarZza;
        }
        throw new zzaqh(zzaooVarZza).zza();
    }

    public static zzaos zzn() {
        return zzapv.zze();
    }

    public static Object zzp(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            retrofit2.b.c("Couldn't use Java reflection to implement protocol message reflection.", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            retrofit2.b.c("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static Object zzq(zzapn zzapnVar, String str, Object[] objArr) {
        return new zzapw(zzapnVar, str, objArr);
    }

    public static void zzt(Class cls, zzaoo zzaooVar) {
        zzaooVar.zzs();
        zzb.put(cls, zzaooVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzapu.zza().zzb(getClass()).zzh(this, (zzaoo) obj);
    }

    public final int hashCode() {
        if (zzw()) {
            return zzj();
        }
        int i2 = this.zza;
        if (i2 != 0) {
            return i2;
        }
        int iZzj = zzj();
        this.zza = iZzj;
        return iZzj;
    }

    public final String toString() {
        return zzapp.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapo
    public final /* synthetic */ zzapn zzJ() {
        return (zzaoo) zzb(6, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapo
    public final boolean zzK() {
        return zzc(this, true);
    }

    public abstract Object zzb(int i2, Object obj, Object obj2);

    public final int zzj() {
        return zzapu.zza().zzb(getClass()).zza(this);
    }

    public final zzaoo zzl() {
        return (zzaoo) zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapn
    public final /* synthetic */ zzapm zzo() {
        return (zzaok) zzb(5, null, null);
    }

    public final void zzr() {
        zzapu.zza().zzb(getClass()).zze(this);
        zzs();
    }

    public final void zzs() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void zzu(int i2) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean zzw() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }
}
