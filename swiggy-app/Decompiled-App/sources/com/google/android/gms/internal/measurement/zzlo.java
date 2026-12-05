package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzlo<K> implements Map.Entry<K, Object> {
    private Map.Entry<K, zzlp> zza;

    private zzlo(Map.Entry<K, zzlp> entry) {
        this.zza = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.zza.getValue() == null) {
            return null;
        }
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzml) {
            return this.zza.getValue().zza((zzml) obj);
        }
        c.t("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        return null;
    }

    public final zzlp zza() {
        return this.zza.getValue();
    }
}
