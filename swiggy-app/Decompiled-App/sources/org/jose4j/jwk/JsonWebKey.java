package org.jose4j.jwk;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import java.security.Key;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class JsonWebKey implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90224a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f90225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f90226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f90227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Key f90228f;

    public enum OutputControlLevel {
        INCLUDE_PRIVATE,
        INCLUDE_SYMMETRIC,
        PUBLIC_ONLY
    }

    public JsonWebKey(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f90227e = linkedHashMap;
        linkedHashMap.putAll(map);
        f("kty", "use", "kid", "alg", "key_ops");
        this.f90224a = c("use", map);
        this.b = c("kid", map);
        this.f90225c = c("alg", map);
        if (map.containsKey("key_ops")) {
            this.f90226d = (List) map.get("key_ops");
        }
    }

    public static String c(String str, Map map) throws JoseException {
        String str2;
        Object obj = map.get(str);
        try {
            return (String) obj;
        } catch (ClassCastException unused) {
            StringBuilder sbV = w.v("'", str, "' parameter was ");
            if (obj instanceof Number) {
                str2 = "Number";
            } else if (obj instanceof Boolean) {
                str2 = "Boolean";
            } else if (obj instanceof List) {
                str2 = "Array";
            } else if (obj instanceof Map) {
                str2 = "Object";
            } else {
                str2 = obj instanceof String ? "String" : "unknown";
            }
            throw new JoseException(l.v(sbV, str2, " type but is required to be a String."));
        }
    }

    public static String d(String str, Map map, boolean z) {
        String strC = c(str, map);
        if (strC == null && z) {
            throw new JoseException(w.D("Missing required '", str, "' parameter."));
        }
        return strC;
    }

    public static void e(Object obj, String str, LinkedHashMap linkedHashMap) {
        if (obj != null) {
            linkedHashMap.put(str, obj);
        }
    }

    public abstract void a(LinkedHashMap linkedHashMap, OutputControlLevel outputControlLevel);

    public abstract String b();

    public final void f(String... strArr) {
        for (String str : strArr) {
            this.f90227e.remove(str);
        }
    }

    public final LinkedHashMap g(OutputControlLevel outputControlLevel) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("kty", b());
        e(this.b, "kid", linkedHashMap);
        e(this.f90224a, "use", linkedHashMap);
        e(this.f90226d, "key_ops", linkedHashMap);
        e(this.f90225c, "alg", linkedHashMap);
        a(linkedHashMap, outputControlLevel);
        linkedHashMap.putAll(this.f90227e);
        return linkedHashMap;
    }

    public final String toString() {
        return getClass().getName() + g(OutputControlLevel.PUBLIC_ONLY);
    }

    public JsonWebKey(Key key) {
        this.f90227e = new LinkedHashMap();
        this.f90228f = key;
    }
}
