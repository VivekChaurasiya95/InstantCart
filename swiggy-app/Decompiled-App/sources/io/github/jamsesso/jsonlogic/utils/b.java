package io.github.jamsesso.jsonlogic.utils;

import com.google.gson.JsonObject;
import com.google.gson.internal.c;
import in.swiggy.android.feature.egregiouscart.d;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f85782a;

    public b(Object obj) {
        if (obj instanceof Map) {
            this.f85782a = (Map) obj;
        } else if (obj instanceof JsonObject) {
            this.f85782a = (Map) d.y((JsonObject) obj);
        } else {
            c.t("MapLike only works with maps and JsonObject");
            throw null;
        }
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("MapLike is immutable");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f85782a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f85782a.containsKey(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f85782a.entrySet();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f85782a.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f85782a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f85782a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("MapLike is immutable");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("MapLike is immutable");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("MapLike is immutable");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f85782a.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f85782a.values();
    }
}
