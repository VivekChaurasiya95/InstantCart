package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.measurement.zzjh;
import com.google.android.gms.internal.measurement.zzji;
import java.io.IOException;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzjh<MessageType extends zzji<MessageType, BuilderType>, BuilderType extends zzjh<MessageType, BuilderType>> implements zzmk {
    @Override // 
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzb(zzkg zzkgVar, zzkp zzkpVar) throws IOException;

    public BuilderType zza(byte[] bArr, int i2, int i3) throws zzlk {
        try {
            zzkg zzkgVarZza = zzkg.zza(bArr, 0, i3, false);
            zzb(zzkgVarZza, zzkp.zza);
            zzkgVarZza.zzb(0);
            return this;
        } catch (zzlk e2) {
            throw e2;
        } catch (IOException e3) {
            b.c(zza("byte array"), e3);
            return null;
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaf, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    public BuilderType zza(byte[] bArr, int i2, int i3, zzkp zzkpVar) throws zzlk {
        try {
            zzkg zzkgVarZza = zzkg.zza(bArr, 0, i3, false);
            zzb(zzkgVarZza, zzkpVar);
            zzkgVarZza.zzb(0);
            return this;
        } catch (zzlk e2) {
            throw e2;
        } catch (IOException e3) {
            b.c(zza("byte array"), e3);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    public final /* synthetic */ zzmk zza(byte[] bArr) throws zzlk {
        return zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    public final /* synthetic */ zzmk zza(byte[] bArr, zzkp zzkpVar) throws zzlk {
        return zza(bArr, 0, bArr.length, zzkpVar);
    }

    private final String zza(String str) {
        return l.q("Reading ", getClass().getName(), " from a ", str, " threw an IOException (should never happen).");
    }
}
