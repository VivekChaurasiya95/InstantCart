package com.nimbusds.jose.shaded.json;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class JSONObject extends HashMap<String, Object> implements a, b, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f25036a = 0;
    private static final long serialVersionUID = -503443796854799292L;

    public static String e(Map map, e eVar) {
        StringBuilder sb = new StringBuilder();
        try {
            f(map, sb, eVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public static void f(Map map, StringBuilder sb, e eVar) {
        if (map == null) {
            sb.append("null");
            return;
        }
        eVar.getClass();
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null || !eVar.f25038a) {
                if (z) {
                    z = false;
                } else {
                    sb.append(',');
                }
                com.nimbusds.jose.shaded.json.reader.c.c(entry.getKey().toString(), value, sb, eVar);
            }
        }
        sb.append('}');
    }

    @Override // com.nimbusds.jose.shaded.json.a
    public final String a() {
        return e(this, f.f25041a);
    }

    @Override // com.nimbusds.jose.shaded.json.b
    public final String b(e eVar) {
        return e(this, eVar);
    }

    @Override // com.nimbusds.jose.shaded.json.c
    public final void c(StringBuilder sb) {
        f(this, sb, f.f25041a);
    }

    @Override // com.nimbusds.jose.shaded.json.d
    public final void d(StringBuilder sb, e eVar) {
        f(this, sb, eVar);
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return e(this, f.f25041a);
    }
}
