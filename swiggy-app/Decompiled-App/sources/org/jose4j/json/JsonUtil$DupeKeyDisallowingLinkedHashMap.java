package org.jose4j.json;

import com.google.gson.internal.c;
import defpackage.w;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
class JsonUtil$DupeKeyDisallowingLinkedHashMap extends LinkedHashMap<String, Object> {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        if (!containsKey(str)) {
            return super.put(str, obj2);
        }
        c.t(w.D("An entry for '", str, "' already exists. Names must be unique."));
        return null;
    }
}
