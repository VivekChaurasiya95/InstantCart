package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzo;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 implements zzo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f21730a;
    public final /* synthetic */ v0 b;

    public z0(v0 v0Var, String str) {
        this.f21730a = str;
        this.b = v0Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String str) {
        Map map = (Map) this.b.f21672e.get(this.f21730a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
