package com.bumptech.glide.load.model;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f15358a;
    public volatile Map b;

    public q(Map map) {
        this.f15358a = Collections.unmodifiableMap(map);
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f15358a.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str = ((p) list.get(i2)).f15357a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i2 != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f15358a.equals(((q) obj).f15358a);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.model.n
    public final Map getHeaders() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.b = Collections.unmodifiableMap(a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public final int hashCode() {
        return this.f15358a.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f15358a + '}';
    }
}
