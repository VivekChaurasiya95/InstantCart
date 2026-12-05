package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class LazyInstanceMap<K, V> {
    private final Map zza = new HashMap();

    @NonNull
    public abstract V create(@NonNull K k2);

    @NonNull
    public V get(@NonNull K k2) {
        synchronized (this.zza) {
            try {
                if (this.zza.containsKey(k2)) {
                    return (V) this.zza.get(k2);
                }
                V vCreate = create(k2);
                this.zza.put(k2, vCreate);
                return vCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
