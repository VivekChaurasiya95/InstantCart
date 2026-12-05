package com.google.android.gms.internal.time;

import androidx.camera.camera2.internal.l;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class zzdq {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final long zze;

    private zzdq(String str, Class cls, boolean z, boolean z2) {
        zzhf.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z;
        this.zzd = z2;
        int iIdentityHashCode = System.identityHashCode(this);
        long j2 = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            j2 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.zze = j2;
    }

    public static zzdq zzd(String str, Class cls) {
        return new zzdq(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        return l.w(l.z(name, RemoteSettings.FORWARD_SLASH_STRING), this.zza, "[", cls.getName(), "]");
    }

    public void zza(Iterator it, zzdp zzdpVar) {
        while (it.hasNext()) {
            zzb(it.next(), zzdpVar);
        }
    }

    public void zzb(Object obj, zzdp zzdpVar) {
        zzdpVar.zza(this.zza, obj);
    }

    public final long zzc() {
        return this.zze;
    }

    public final Object zze(Object obj) {
        return this.zzb.cast(obj);
    }

    public final String zzf() {
        return this.zza;
    }

    public final void zzg(Object obj, zzdp zzdpVar) {
        if (!this.zzd || zzfp.zza() <= 20) {
            zzb(obj, zzdpVar);
        } else {
            zzdpVar.zza(this.zza, obj);
        }
    }

    public final void zzh(Iterator it, zzdp zzdpVar) {
        zzhf.zzd(this.zzc, "non repeating key");
        if (!this.zzd || zzfp.zza() <= 20) {
            zza(it, zzdpVar);
        } else {
            while (it.hasNext()) {
                zzdpVar.zza(this.zza, it.next());
            }
        }
    }

    public final boolean zzi() {
        return this.zzc;
    }

    public zzdq(String str, Class cls, boolean z) {
        this(str, cls, z, true);
    }
}
