package com.nimbusds.jose.shaded.json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class JSONArray extends ArrayList<Object> implements List<Object>, b, d {
    private static final long serialVersionUID = 9106884089231309568L;

    public static void f(JSONArray jSONArray, StringBuilder sb, e eVar) {
        eVar.getClass();
        sb.append('[');
        boolean z = true;
        for (Object obj : jSONArray) {
            if (z) {
                z = false;
            } else {
                sb.append(',');
            }
            if (obj == null) {
                sb.append("null");
            } else {
                f.a(obj, sb, eVar);
            }
        }
        sb.append(']');
    }

    @Override // com.nimbusds.jose.shaded.json.a
    public final String a() {
        e eVar = f.f25041a;
        StringBuilder sb = new StringBuilder();
        try {
            f(this, sb, eVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    @Override // com.nimbusds.jose.shaded.json.b
    public final String b(e eVar) {
        StringBuilder sb = new StringBuilder();
        try {
            f(this, sb, eVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    @Override // com.nimbusds.jose.shaded.json.c
    public final void c(StringBuilder sb) {
        f(this, sb, f.f25041a);
    }

    @Override // com.nimbusds.jose.shaded.json.d
    public final void d(StringBuilder sb, e eVar) {
        f(this, sb, eVar);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        e eVar = f.f25041a;
        StringBuilder sb = new StringBuilder();
        try {
            f(this, sb, eVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }
}
