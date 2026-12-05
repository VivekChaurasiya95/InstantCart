package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import defpackage.e;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhr implements zzhs {
    private final AtomicBoolean zza = new AtomicBoolean();
    private HashMap<String, String> zzb = null;
    private final HashMap<String, Boolean> zzc = new HashMap<>(16, 1.0f);
    private final HashMap<String, Integer> zzd = new HashMap<>(16, 1.0f);
    private final HashMap<String, Long> zze = new HashMap<>(16, 1.0f);
    private final HashMap<String, Float> zzf = new HashMap<>(16, 1.0f);
    private Object zzg = null;
    private boolean zzh = false;
    private String[] zzi = new String[0];
    private final zzhy zzj = new zzhw();

    @Override // com.google.android.gms.internal.measurement.zzhs
    public final String zza(ContentResolver contentResolver, String str, String str2) {
        if (contentResolver == null) {
            e.f("ContentResolver needed with GservicesDelegateSupplier.init()");
            return null;
        }
        synchronized (this) {
            try {
                HashMap<String, String> map = this.zzb;
                AtomicBoolean atomicBoolean = this.zza;
                if (map == null) {
                    atomicBoolean.set(false);
                    this.zzb = new HashMap<>(16, 1.0f);
                    this.zzg = new Object();
                    contentResolver.registerContentObserver(zzhq.zza, true, new zzht(this, null));
                } else if (atomicBoolean.getAndSet(false)) {
                    this.zzb.clear();
                    this.zzc.clear();
                    this.zzd.clear();
                    this.zze.clear();
                    this.zzf.clear();
                    this.zzg = new Object();
                    this.zzh = false;
                }
                Object obj = this.zzg;
                if (this.zzb.containsKey(str)) {
                    String str3 = this.zzb.get(str);
                    return str3 != null ? str3 : null;
                }
                for (String str4 : this.zzi) {
                    if (str.startsWith(str4)) {
                        if (!this.zzh) {
                            try {
                                HashMap<String, String> map2 = (HashMap) this.zzj.zza(contentResolver, this.zzi, new zzhv() { // from class: com.google.android.gms.internal.measurement.zzhu
                                    @Override // com.google.android.gms.internal.measurement.zzhv
                                    public final Map zza(int i2) {
                                        return new HashMap(i2, 1.0f);
                                    }
                                });
                                if (!map2.isEmpty()) {
                                    Set<String> setKeySet = map2.keySet();
                                    setKeySet.removeAll(this.zzc.keySet());
                                    setKeySet.removeAll(this.zzd.keySet());
                                    setKeySet.removeAll(this.zze.keySet());
                                    setKeySet.removeAll(this.zzf.keySet());
                                }
                                if (!map2.isEmpty()) {
                                    if (this.zzb.isEmpty()) {
                                        this.zzb = map2;
                                    } else {
                                        this.zzb.putAll(map2);
                                    }
                                }
                                this.zzh = true;
                            } catch (zzhx unused) {
                            }
                            if (this.zzb.containsKey(str)) {
                                String str5 = this.zzb.get(str);
                                return str5 != null ? str5 : null;
                            }
                        }
                        return null;
                    }
                }
                try {
                    String strZza = this.zzj.zza(contentResolver, str);
                    if (strZza != null && strZza.equals(null)) {
                        strZza = null;
                    }
                    synchronized (this) {
                        try {
                            if (obj == this.zzg) {
                                this.zzb.put(str, strZza);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (strZza != null) {
                        return strZza;
                    }
                    return null;
                } catch (zzhx unused2) {
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
